package com.cmecos.dbdef_api.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.exceptions.ServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;
import com.cmecos.dbdef_api.utils.log.Log;

import lombok.AllArgsConstructor;

/**
 * Log messages for requests.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Aspect
@Component
@AllArgsConstructor
public class ControllerAspect {
  private static final String POINT = 
      "execution(* com.cmecos.dbdef_api.domains.*.*Controller.*(..))";
      //|| "execution(* com.cmecos.dbdef_api.security.controllers.*.*(..))"

  private final Log log;

  /**
   * Log advice before request
   * 
   * @param joinPoint JoinPoint
   */
  @Before(value = POINT)
  public void loggerBefore(JoinPoint joinPoint) {
    log.write(joinPoint.getSignature(), Advice.info("201", MsgConst.START).addSignatureArguments(joinPoint.getArgs()));
  }

  /**
   * Log advice after request
   * 
   * @param joinPoint JoinPoint
   */
  @AfterReturning(pointcut = POINT)
  public void loggerAfterReturning(JoinPoint joinPoint) {
    log.write(joinPoint.getSignature(), Advice.info("299", MsgConst.END));
  }

  /**
   * Error log advice on request ServiceException
   * 
   * @param joinPoint JoinPoint
   * @param e         ServiceException
   */
  @AfterThrowing(pointcut = POINT, throwing = "e")
  public void loggerAfterThrowing(JoinPoint joinPoint, ServiceException e) {
    log.write(joinPoint.getSignature(), e.getAdviceBase());
  }

}
