package com.cmecos.dbdef_api.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.utils.advice.Advice;

/**
 * Controller Exception Handler.
 *
 * Handles exceptions thrown by controllers and returns appropriate HTTP responses.
 *
 * @author CMS
 * @version 1.0.0
 */
@RestControllerAdvice
public class ControllerExceptionHandler {

  /**
   * Handles NotFoundServiceException and returns a 404 Not Found response.
   *
   * @param e the NotFoundServiceException
   * @return ResponseEntity with error message and 404 status
   */
	@ExceptionHandler(value = NotFoundServiceException.class, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> notFoundExceptionHandler(NotFoundServiceException e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getAdviceBase().toString());
	}

  /**
   * Handles BadRequestServiceException and returns a 400 Bad Request response.
   *
   * @param e the BadRequestServiceException
   * @return ResponseEntity with error message and 400 status
   */
  @ExceptionHandler(value = BadRequestServiceException.class, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> badRequestExceptionHandler(BadRequestServiceException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getAdviceBase().toString());
	}

  /**
   * Handles HttpMessageNotReadableException and returns a 400 Bad Request response.
   *
   * @param e the HttpMessageNotReadableException
   * @return ResponseEntity with error message and 400 status
   */
  @ExceptionHandler(value = HttpMessageNotReadableException.class, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> httpMessageNotReadableExceptionHandler(HttpMessageNotReadableException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
			Advice.error("400", ErrConst.BAD_REQUEST)
					.addArgument("message", e.getMessage())
					.toString()
		);
	}

}
