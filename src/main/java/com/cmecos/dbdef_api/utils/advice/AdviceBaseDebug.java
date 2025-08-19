package com.cmecos.dbdef_api.utils.advice;

import org.springframework.core.env.Environment;

import com.cmecos.dbdef_api.utils.i18n.I18n;

import lombok.Getter;

/**
 * Composes an AdviceBaseDebug.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Getter
public class AdviceBaseDebug extends AdviceBase{

  /**
   * Constructor.
   * 
   * @param environment the application environment.
   * @param i18n I18n
   * @param message message
   */
  public AdviceBaseDebug(Environment environment, I18n i18n, String message) {
    super(environment, i18n);
    this.setup("DEBUG", "100", message);
  }
  
  /**
   * Constructor.
   * 
   * @param environment the application environment.
   * @param i18n I18n
   * @param code code
   * @param message message
   */
  public AdviceBaseDebug(Environment environment, I18n i18n, String code, String message) {
    super(environment, i18n);
    this.setup("DEBUG", code, message);
  }
}
