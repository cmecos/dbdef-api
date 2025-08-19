package com.cmecos.dbdef_api.configurations;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenAPIConfig {

  @Value("${environment.name}")
  private String environmentName;

  @Value("${dbdef.url}")
  private String serverUrl;

  @Value("${keycloak.openid-connect-url}")
  private String openIdConnectUrl;
  

  @Bean
  public OpenAPI defineOpenApi() {
    String schemeName = "Keycloak";
    String bearerFormat = "JWT";
    String scheme = "bearer";

    var server = new Server()
      .url(this.serverUrl)
      .description(this.environmentName);

    var myContact = new Contact()
      .name("CMS")
      .email("cmecos@gmail.com");

    var information = new Info()
      .title("Database definition System API")
      .version("1.0")
      .description("This API exposes endpoints to manage database definition.")
      .contact(myContact);

    var securityScheme = new SecurityScheme()
      .type(SecurityScheme.Type.OPENIDCONNECT)
      .name(schemeName)
      .scheme(scheme)
      .bearerFormat(bearerFormat)
      .in(SecurityScheme.In.HEADER)
      .openIdConnectUrl(openIdConnectUrl);

    var securityComponent = new Components()
      .addSecuritySchemes(schemeName, securityScheme);

    var securityItem = new SecurityRequirement()
      .addList(schemeName);

    return new OpenAPI()
      .info(information)
      .servers(List.of(server))
      .components(securityComponent)
      .addSecurityItem(securityItem);
  }
}