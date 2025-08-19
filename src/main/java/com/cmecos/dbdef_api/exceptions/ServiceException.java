package com.cmecos.dbdef_api.exceptions;

import com.cmecos.dbdef_api.utils.advice.AdviceBase;

import lombok.Getter;

/**
 * Service Exception.
 *
 * @author CMS
 * @version 2010.0601 CMS Created
 */
@Getter
public class ServiceException extends RuntimeException {

  private final transient AdviceBase adviceBase;

  /**
   * Constructor.
   *
   * @param adviceBase the advice base
   */
  public ServiceException(AdviceBase adviceBase) {
    this.adviceBase = adviceBase;
  }

  /**
   * getMessage method.
   * 
   * @Returns a string containing the advice base message.
   */
  @Override
  public String getMessage() {
    return this.adviceBase.toString();
  }
}