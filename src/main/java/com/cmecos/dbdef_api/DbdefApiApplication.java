package com.cmecos.dbdef_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

/**
 * Dbdef Api.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@SpringBootApplication
@EnableSpringDataWebSupport
public class DbdefApiApplication {

  /**
   * Main method to run the application.
   *
   * @param args command line arguments
   */
	public static void main(String[] args) {
		SpringApplication.run(DbdefApiApplication.class, args);
	}

}
