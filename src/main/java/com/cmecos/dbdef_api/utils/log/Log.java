package com.cmecos.dbdef_api.utils.log;

import java.lang.StackWalker.StackFrame;
import java.util.Map;
import java.util.Optional;

import org.aspectj.lang.Signature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.cmecos.dbdef_api.constants.AppConst;
import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.utils.advice.AdviceBase;

import lombok.Getter;

/**
 * Application log
 *
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
@Getter
public class Log {

  private static final String WARN = "WARN";
  private static final String INFO = "INFO";
  private static final String DEBUG = "DEBUG";

  private Environment environment;
  private Logger logger;

  /**
   * Constructor.
   * 
   * @param environment the application environment.
   * @throws LogException if the logger cannot be created
   */
  public Log(Environment environment) throws LogException {
    try {
      this.environment = environment;
      
      // Application Logger.
      logger = LoggerFactory.getLogger(environment.getProperty(AppConst.NAME));

      if (logger == null) {
        throw new LogException(ErrConst.LOG_NULL, this.getClass().getSimpleName(), "Null logger.");
      }
    } catch (Exception e) {
      throw new LogException(ErrConst.LOG, this.getClass().getSimpleName(), e.getMessage());
    }
  }

  /**
   * Write to the log using the following format:
   * [code] [user] [packet] [className] [method] [advice]
   * advice = [phrase.#key1#value1..#keyN#valueN]
   *
   * @param packet packet name
   * @param className class name
   * @param method method name
   * @param adviceBase AdviceBase object containing the advice information
   */
  public void write(String packet, String className, String method, AdviceBase adviceBase) {

    String username = SecurityContextHolder.getContext().getAuthentication() != null
        ? SecurityContextHolder.getContext().getAuthentication().getName()
        : "test";

    StringBuilder sb = new StringBuilder();

    sb.append("[");
    sb.append(adviceBase.getCode()).append("] ["); // code
    sb.append(username).append("] ["); // user
    sb.append(packet).append("] [");  // packet
    sb.append(className).append("] ["); // className
    sb.append(method).append("] [");  // method

    // Phrase.
    sb.append(adviceBase.getMessage()).append(".");

    // #key1#value1..#keyN#valueN
    for (Map.Entry<String, String> entry : adviceBase.getArguments().entrySet()) {
      sb.append(environment.getProperty(AppConst.CHAR_SEP)).append(entry.getKey());
      sb.append(environment.getProperty(AppConst.CHAR_SEP)).append(entry.getValue());
    }
    sb.append("]");
    String st = sb.toString();

    switch (adviceBase.getType()) {
      case DEBUG  -> logger.debug(st);
      case INFO   -> logger.info(st);
      case WARN   -> logger.warn(st);
      default     -> logger.error(st);
    }
  }

  /**
   * Used by aop to get the package, class and method from the signature.
   * 
   * @param signature  Signature
   * @param adviceBase AdviceBase object containing the advice information
   */
  public void write(Signature signature, AdviceBase adviceBase) {
    String[] parts = signature.getDeclaringTypeName().split("\\.");
    write(parts[parts.length-2], parts[parts.length-1], signature.getName(), adviceBase);
  }

  /**
   * get the package, class and method from the signature.
   * 
   * @param adviceBase AdviceBase object containing the advice information
   */
  public void write(AdviceBase adviceBase) {
    StackFrame stackFrame = StackWalker.getInstance().walk(s -> {
      Optional<StackFrame> optional = s.skip(1).findFirst();
      return (optional.isPresent()) ? optional.get() : null;
    });
    String[] parts = stackFrame.getClassName().split("\\.");
    write(parts[parts.length - 2], parts[parts.length - 1], stackFrame.getMethodName(), adviceBase);
  }

  /**
   * get the package, class and method from the Class.
   * 
   * @param classname Class object
   * @param method Method name
   * @param adviceBase AdviceBase object containing the advice information
   */
  public void write(Class<?> classname, String method, AdviceBase adviceBase) {
    write(classname.getPackage().getName(), classname.getSimpleName(), method, adviceBase);
  }
}
