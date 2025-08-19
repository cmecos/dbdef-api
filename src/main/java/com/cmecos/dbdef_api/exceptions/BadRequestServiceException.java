package com.cmecos.dbdef_api.exceptions;

import com.cmecos.dbdef_api.utils.advice.AdviceBase;

/**
 * Bad Request.
 *
 * @author CMS
 * @version 2010.0601 CMS Created
 */
public class BadRequestServiceException extends ServiceException {

  /**
   * Constructor.
   *
   * @param adviceBase the advice base
   */
  public BadRequestServiceException(AdviceBase adviceBase) {
    super (adviceBase);
  }
}
