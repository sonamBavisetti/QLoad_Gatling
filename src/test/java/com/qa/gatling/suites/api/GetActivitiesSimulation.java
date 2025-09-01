package com.qa.gatling.suites.api;

import com.qa.gatling.base.TestBase;
import com.qa.gatling.scn.Activities;

import io.gatling.javaapi.core.OpenInjectionStep;
import io.gatling.javaapi.core.Simulation;

public class GetActivitiesSimulation extends Simulation {

	public GetActivitiesSimulation(){
		Activities act = new Activities();
		this.setUp(act.scn_spike.injectOpen(TestBase.getPerformanceType(TestBase.LOAD_TYPE).toArray(new OpenInjectionStep[0])))
		.protocols(act.httpProtocol);
	}	

}
