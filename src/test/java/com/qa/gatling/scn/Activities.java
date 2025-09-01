package com.qa.gatling.scn;

import static io.gatling.javaapi.core.CoreDsl.scenario;
import static io.gatling.javaapi.http.HttpDsl.http;

import com.qa.gatling.base.TestBase;

import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import io.gatling.core.json.Json$;
import io.gatling.javaapi.core.CheckBuilder;
import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.http.HttpProtocolBuilder;
import java.util.Map;
import java.util.HashMap;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;



public class Activities {

	public HttpProtocolBuilder httpProtocol = http.baseUrl("https://fakerestapi.azurewebsites.net/api/v1/Activities");

	public ScenarioBuilder scn = scenario("BasicSimulation")
			.exec(http("request_1")
					.get("/"))
			.pause(5);
	
	public ScenarioBuilder scn_spike = scenario("SpikeSimulation") // 7
			.repeat(TestBase.NO_OF_REPEATATION).on(
		exec(http("request_1")
									.get("/").
											check(status().in(200, 201))
							
					))
					.pause(5);


}
