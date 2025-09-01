package com.qa.gatling.base;

import static io.gatling.javaapi.core.CoreDsl.*;
import java.util.Arrays;
import java.util.List;
import io.gatling.javaapi.core.OpenInjectionStep;

public class TestBase {
	public static final String ENV = System.getProperty("env", "dev");
	public static final String LOAD_TYPE = System.getProperty("loadType", "LoadAtOnce");
	public static final int NO_OF_USERS = Integer.parseInt(System.getProperty("noOfUsers", "10"));
	public static final int DURATION_IN_SECONDS = Integer.parseInt(System.getProperty("duration", "1")) * 60;
	public static final int NO_OF_REPEATATION = Integer.parseInt(System.getProperty("noOfRepeation", "1"));
	public static final int SPIKE_LOAD = Integer.parseInt(System.getProperty("spikeLoad", "50"));
	public static final int SPIKE_DURATION_IN_SECONDS = Integer.parseInt(System.getProperty("spikeLoadDuration", "1"))* 60;

	public static List<OpenInjectionStep> getPerformanceType(String loadType) {
		switch (loadType) {
		case "LoadAtOnce":
			return Arrays.asList(getOpenInjectionStep("atOnceUsers", new int[] { NO_OF_USERS }));
		case "ConstantLoad":
			return Arrays.asList(getOpenInjectionStep("constantUsersPerSec", new int[] { NO_OF_USERS, DURATION_IN_SECONDS }));
		case "ConstantSpikeTest":
			return Arrays.asList(
					getOpenInjectionStep("constantUsersPerSec", new int[] { NO_OF_USERS, DURATION_IN_SECONDS }),
					getOpenInjectionStep("rampUsers",
							new int[] { SPIKE_LOAD, SPIKE_DURATION_IN_SECONDS }),
					getOpenInjectionStep("constantUsersPerSec", new int[] { NO_OF_USERS, DURATION_IN_SECONDS }));
		default:
			throw new RuntimeException("Load type not configured");
		}
	}

	public static OpenInjectionStep getOpenInjectionStep(String stepType, int[] stepArgs) {

		switch (stepType) {
		case "atOnceUsers":
			return atOnceUsers(stepArgs[0]);
		case "constantUsersPerSec":
			return constantUsersPerSec(stepArgs[0]).during(stepArgs[1]);
		case "constantUsersRandomized":
			return constantUsersPerSec(stepArgs[0]).during(stepArgs[1]).randomized();
		case "rampUsers":
			return rampUsers(stepArgs[0]).during(stepArgs[1]);
		case "rampUsersPerSec":
			return rampUsersPerSec(stepArgs[0]).to(stepArgs[1]).during(stepArgs[2]);
		case "rampUsersPerSecRandomized":
			return rampUsersPerSec(stepArgs[0]).to(stepArgs[1]).during(stepArgs[2]).randomized();
		default:
			throw new RuntimeException("open injection type not defined");

		}
	}

}
