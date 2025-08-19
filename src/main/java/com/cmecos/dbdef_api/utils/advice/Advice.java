package com.cmecos.dbdef_api.utils.advice;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.cmecos.dbdef_api.utils.i18n.I18n;

import lombok.Getter;

/**
 * Factory of AdviceBase.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
@Getter
public class Advice {

  private static Environment environment;
  private static I18n i18n;

  /**
   * Constructor.
   * 
   * @param environment the application environment.
   * @param i18n        I18n
   */
  protected Advice(Environment environment, I18n i18n) {
    Advice.environment = environment;
    Advice.i18n = i18n;
  }

  /**
   * Returns an AdviceBaseDebug.
   * 
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase debug(String message) {
    return new AdviceBaseDebug(environment, i18n, message);
  }

  /**
   * Returns an AdviceBaseDebug.
   * 
   * @param code code
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase debug(String code, String message) {
    return new AdviceBaseDebug(environment, i18n, code, message);
  }

  /**
   * Returns an AdviceBaseInfo.
   * 
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase info(String message) {
    return new AdviceBaseInfo(environment, i18n, message);
  }

  /**
   * Returns an AdviceBaseInfo.
   * 
   * @param code code
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase info(String code, String message) {
    return new AdviceBaseInfo(environment, i18n, code, message);
  }

  /**
   * Returns an AdviceBaseWarn.
   * 
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase warn(String message) {
    return new AdviceBaseWarn(environment, i18n, message);
  }

  /**
   * Returns an AdviceBaseWarn.
   * 
   * @param code code
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase warn(String code, String message) {
    return new AdviceBaseWarn(environment, i18n, code, message);
  }

  /**
   * Returns an AdviceBaseError.
   * 
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase error(String message) {
    return new AdviceBaseError(environment, i18n, message);
  }

  /**
   * Returns an AdviceBaseError.
   * 
   * @param code code
   * @param message message
   * @return AdviceBase
   */
  public static AdviceBase error(String code, String message) {
    return new AdviceBaseError(environment, i18n, code, message);
  }

}
