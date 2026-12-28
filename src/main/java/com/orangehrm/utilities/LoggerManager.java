package com.orangehrm.utilities;

import org.apache.logging.log4j.LogManager;

public class LoggerManager {
	
	
//	This method returns a logger instance for the provided class
	public static org.apache.logging.log4j.Logger getLogger(Class<?> clazz) {
		return LogManager.getLogger();
	}
}
