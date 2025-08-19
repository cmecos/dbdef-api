package com.cmecos.dbdef_api.configurations;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.keycloak.adapters.authorization.TokenPrincipal;
import org.keycloak.adapters.authorization.integration.jakarta.ServletPolicyEnforcerFilter;
import org.keycloak.adapters.authorization.spi.ConfigurationResolver;
import org.keycloak.adapters.authorization.spi.HttpRequest;
import org.keycloak.representations.adapters.config.PolicyEnforcerConfig;
import org.keycloak.util.JsonSerialization;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity(debug = false)
@RequiredArgsConstructor
public class SecurityConfig {

  @Data
  @EqualsAndHashCode(callSuper = false)
  public class User implements UserDetails {
    private String username;
    private String name;
    private String lastname;
    private String email;
    private Set<SimpleGrantedAuthority> roles;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
      return roles;
    }

    @Override
    public String getPassword() {
      return null;
    }
  }


  @Bean
  SecurityFilterChain resourceServerSecurityFilterChain( HttpSecurity httpSecurity) throws Exception {
    return httpSecurity
        // Delegate authentication and authorization to the policy enforcer filter (Keycloak)
        .addFilterAfter(createPolicyEnforcerFilter(), BearerTokenAuthenticationFilter.class)
        // Set session management to stateless
        .sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        // Disable CSRF
        .csrf(config -> config.disable())
        // Enable CORS
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .build();
  }

  private ServletPolicyEnforcerFilter createPolicyEnforcerFilter() {
    return new ServletPolicyEnforcerFilter(new ConfigurationResolver() {
      @Override
      public PolicyEnforcerConfig resolve(HttpRequest request) {
        
        try {
          TokenPrincipal tokenPrincipal = request.getPrincipal();
          User userdb = new User();
          userdb.setUsername(tokenPrincipal.getToken().getPreferredUsername());
          userdb.setName(tokenPrincipal.getToken().getGivenName());
          userdb.setLastname(tokenPrincipal.getToken().getFamilyName());
          userdb.setEmail(tokenPrincipal.getToken().getEmail());
          userdb.setRoles(tokenPrincipal.getToken().getRealmAccess().getRoles()
              .stream().map(SimpleGrantedAuthority::new).collect(Collectors.toSet()));
          UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userdb, null, null);
          SecurityContextHolder.getContext().setAuthentication(authToken);
        } catch (Exception e) {
          SecurityContextHolder.getContext().setAuthentication(null);
        }

        try {
          return JsonSerialization
            .readValue(getClass().getResourceAsStream("/policy-enforcer.json"), PolicyEnforcerConfig.class);
        } catch (IOException e) {
          return null;
        }
      }
    });
  }

  @Bean
  CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOriginPatterns(List.of("*"));
    config.setAllowedOrigins(List.of("*"));
    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
    config.setAllowedHeaders(List.of("Authorization", "Content-Type"));
    config.setAllowCredentials(false);
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config); 
    return source;
  }

  @Bean
  FilterRegistrationBean<CorsFilter> corsFilter() {
    FilterRegistrationBean<CorsFilter> corsBean = new FilterRegistrationBean<>(new CorsFilter(corsConfigurationSource()));
    corsBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
    return corsBean;
  }
}
