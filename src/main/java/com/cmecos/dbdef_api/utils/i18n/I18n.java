package com.cmecos.dbdef_api.utils.i18n;

import java.util.Locale;
import java.util.Locale.Builder;

import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.cmecos.dbdef_api.constants.AppConst;
import com.cmecos.dbdef_api.constants.ErrConst;

import lombok.Getter;


/**
 * Application I18n
 *
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
@Getter
public class I18n {

  private Environment environment;

  private Locale locale;
  private ResourceBundleMessageSource source;

  /**
   * Constructor.
   * 
   * @param environment the application environment.
   * @throws I18nException if there is an error in the i18n configuration.
   */
  public I18n(Environment environment) throws I18nException {

    this.environment = environment;

    try {
      // i18n application messages.
      locale = new Builder()
          .setLanguage(environment.getProperty(AppConst.LANGUAGE))
          .setRegion(environment.getProperty(AppConst.COUNTRY))
          .build();
      source = new ResourceBundleMessageSource();
      source.setBasenames(environment.getProperty(AppConst.I18N_FILE));
      source.setDefaultEncoding(environment.getProperty(AppConst.CHARSET_NAME));
      source.setUseCodeAsDefaultMessage(true);

    } catch (Exception e) {
      throw new I18nException(ErrConst.I18N, this.getClass().getSimpleName(), e.getMessage());
    }
  }
}
