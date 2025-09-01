package com.qa.gatling.utils;

import com.qa.gatling.base.TestBase;

public class ConfigUtils {
	
	private static final String configPath = getConfigPath(TestBase.ENV);

	private static String getConfigPath(String env) {
		switch (env) {
		case "dev":
			return "$.dev";
		case "preprod1":
			return "$.preprod1";
		case "preprod2":
			return "$.preprod2";
		case "prod":
			return "$.prod";
		default:
			throw new RuntimeException("Environment is not configured in configuration table");
		}
	}
	
	public String getBaseURI() {
		return configPath+"api.uris.base_uri";
	}
	
	
}
