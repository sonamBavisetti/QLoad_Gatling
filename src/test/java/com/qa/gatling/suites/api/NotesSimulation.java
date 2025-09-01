package com.qa.gatling.suites.api;

import com.qa.gatling.base.TestBase;
import com.qa.gatling.scn.Activities;
import com.qa.gatling.scn.Notes;

import io.gatling.javaapi.core.OpenInjectionStep;
import io.gatling.javaapi.core.Simulation;

public class NotesSimulation extends Simulation {

	public NotesSimulation(){
		Notes notes = new Notes();
		this.setUp(notes.scn.injectOpen(TestBase.getPerformanceType(TestBase.LOAD_TYPE).toArray(new OpenInjectionStep[0])))
		.protocols(notes.httpProtocol);
	}	

}
