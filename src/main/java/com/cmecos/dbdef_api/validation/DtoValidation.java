package com.cmecos.dbdef_api.validation;

import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

/**
 * DTO Validation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface DtoValidation {

  /**
   * validate Input Format.
   * 
   * @param result BindingResult
   */
  default void validateInputFormat(BindingResult result) {
    if (result.hasFieldErrors()) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.BAD_REQUEST)
          .addValidationArguments(result.getFieldErrors()));
    }
  }
}