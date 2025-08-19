package com.cmecos.dbdef_api.exceptions;

import com.cmecos.dbdef_api.utils.advice.AdviceBase;

/**
 * Not Found.
 *
 * @author CMS
 * @version 2010.0601 CMS Created
 */
public class NotFoundServiceException extends ServiceException {

  /**
   * Constructor.
   *
   * @param adviceBase the advice base
   */
  public NotFoundServiceException(AdviceBase adviceBase) {
    super (adviceBase);
  }
}
