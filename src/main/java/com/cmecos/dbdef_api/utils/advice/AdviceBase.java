package com.cmecos.dbdef_api.utils.advice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.env.Environment;
import org.springframework.validation.FieldError;

import com.cmecos.dbdef_api.constants.AppConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.utils.i18n.I18n;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Getter;

/**
 * Composes app notices.
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Getter
public abstract class AdviceBase {

  @JsonIgnore
  private Environment environment;

  @JsonIgnore
  private I18n i18n;

  private String date;                    // date
  private String type;                    // type of advice: DEBUG, INFO, WARN, ERROR.
  private String code;                    // code of advice: 1XX, 2XX, 3XX, 4XX.
  private String message;                 // advice message.
  private Map<String, String> arguments;  // useful information for the advice.

  /**
   * Constructor.
   * 
   * @param environment the application environment.
   * @param i18n I18n
   */
  protected AdviceBase(Environment environment, I18n i18n) {
    this.environment = environment;
    this.i18n = i18n;
  }

  /**
   * setup.
   * @param type Type of AdviceBase: DEBUG, INFO, WARN, ERROR.
   * @param code Code of AdviceBase: 1XX, 2XX, 3XX, 4XX.
   * @param message AdviceBase message.
   * @return AdviceBase
   */
  protected AdviceBase setup(String type, String code, String message) {
    this.date = LocalDateTime
        .now()
        .format(DateTimeFormatter.ofPattern(environment.getProperty(AppConst.DATETIME_FORMAT)));
    this.type = type;
    this.code = code;
    try {
      this.message = i18n.getSource().getMessage(message, null, i18n.getLocale());
    } catch (RuntimeException e) {
      this.message = message;
    }
    this.arguments = new LinkedHashMap<>();
    return this;
  }

  /**
   * Adds a Argument to the advice.
   * 
   * @param name name of the argument
   * @param value value of the argument
   * @param keyPos position of the argument in the method signature
   * 
   * @return AdviceBase
   */
  public AdviceBase addArgument(String name, String value, int keyPos) {
    if (keyPos == 0) {
      try {
        this.arguments.put(
          i18n.getSource().getMessage(name, null, i18n.getLocale()),
          i18n.getSource().getMessage(value, null, i18n.getLocale()));
      } catch (RuntimeException e) {
        this.arguments.put(name, value);
      }
    } else {
      try {
        this.arguments.put(
          i18n.getSource().getMessage(name, null, i18n.getLocale()) + "(" + keyPos + ")",
          i18n.getSource().getMessage(value, null, i18n.getLocale()));
      } catch (RuntimeException e) {
        this.arguments.put(name + "(" + keyPos + ")", value);
      }
    }
    return this;
  }

  /**
   * Adds a Argument to the advice.
   * 
   * @param name name of the argument
   * @param value value of the argument
   * @return AdviceBase
   */
  public AdviceBase addArgument(String name, String value) {
    return addArgument(name, value, 0);
  }

  /**
   * Add Signature method arguments.
   * 
   * @param arguments Object[] arguments
   * @return AdviceBase
   */
  public AdviceBase addSignatureArguments(Object[] arguments) {
    int n = 1;
    String argString;
    for (Object arg : arguments) {
      argString = arg.toString();
      if (!argString.startsWith("org.springframework.validation")) {
        this.addArgument(MsgConst.ARGUMENT, arg.toString(), n++);
      }
    }
    return this;
  }

  /**
   * Add Validation method arguments.
   * 
   * @param errors List of FieldError
   * @return AdviceBase
   */
  @SuppressWarnings("null")
  public AdviceBase addValidationArguments(List<FieldError> errors) {
    for (FieldError err : errors) {
      this.addArgument(err.getField(), err.getDefaultMessage());
      this.addArgument(MsgConst.VALUE, err.getRejectedValue() == null ? "" : err.getRejectedValue().toString());
    }
    return this;
  }

  /**
   * Returns the value of a Argument.
   *
   * @param name name of the argument
   * @return String value of the argument, or null if not found
   */
  public String getArgument(String name) {
    return this.arguments.get(name);
  }

  /**
   * Returns a string containing the AdviceBase.
   *
   * @return String representation of the AdviceBase
   */
  @Override
  public String toString() {
    try {
      return new ObjectMapper().writeValueAsString(this);
    } catch (JsonProcessingException e) {
      return "";
    }
  }

}
