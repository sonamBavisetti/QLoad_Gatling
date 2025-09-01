package com.qa.gatling.scn;

import static io.gatling.javaapi.core.CoreDsl.scenario;
import static io.gatling.javaapi.http.HttpDsl.http;
import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.http.HttpProtocolBuilder;

public class Notes {

	String bodyString = "{\"label\": \"agent\", \"account_id\": 1140706, \"created_by\": \"opsui\", \"contact_mode\": \"customersupport_panels\", \"notes_detail\": \"test notes1\", \"notes_reason\": \"Acquisiton\", \"mapping_param\": \"complaint_id\", \"mapping_value\": 123, \"notes_summary\": \"on process\", \"contact_medium\": \"internal\", \"attachment_details\": [\"/host/customer_tables.sql\"]}";
	
	
	public HttpProtocolBuilder httpProtocol = http.baseUrl("http://192.168.56.102:6000/");

	public ScenarioBuilder scn = scenario("BasicSimulation")
			.exec(http("request_1")
					.get("api/v1.0/notes/?complaint_id=62323"));
}
