package com.cmecos.dbdef_api.constants;

/**
 * Application regex constants.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public final class RegexConst {
  private RegexConst() {}

  public static final String CODE = "^[A-Z]+[A-Z0-9_]*$";
  public static final String ALPHANUMERIC = "^[A-Za-z]+([A-Za-z0-9])*$";
  public static final String PASSWORD = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[a-zA-Z]).{8,}$";

}
