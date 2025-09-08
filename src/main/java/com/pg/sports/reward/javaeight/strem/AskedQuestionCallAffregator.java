package com.pg.sports.reward.javaeight.strem;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pg.sports.reward.entity.Person;

public class AskedQuestionCallAffregator {

	static class CallLog {
		String userId;
		int duration;
		String timestamp;

		CallLog(String userId, int duration, String timestamp) {
			this.userId = userId;
			this.duration = duration;
			this.timestamp = timestamp;
		}
	}

	static class Person {
		public String name;
		public String country;
	}

	public static void main(String[] args) throws JsonMappingException, JsonProcessingException {
		List<CallLog> callLogs = Arrays.asList(new CallLog("U1", 100, "2025-07-31T10:00:00Z"),
				new CallLog("U2", 200, "2025-07-31T10:05:00Z"), new CallLog("U1", 300, "2025-07-31T10:10:00Z"),
				new CallLog("U3", 50, "2025-07-31T10:15:00Z"), new CallLog("U2", 100, "2025-07-31T10:20:00Z"),
				new CallLog("U4", 500, "2025-07-31T10:25:00Z"));

		// Step 1: Aggregate total durations
		Map<String, Integer> durationMap = new HashMap<>();
		for (CallLog log : callLogs) {
			durationMap.put(log.userId, durationMap.getOrDefault(log.userId, 0) + log.duration);
		}

		// Step 2: Sort and print top 3 users
		durationMap.entrySet().stream().sorted((a, b) -> b.getValue() - a.getValue()).limit(3)
				.forEach(entry -> System.out.println(entry.getKey() + " " + entry.getValue()));

		String jsonInput = "[\n" + "  { \"name\": \"Alice\", \"country\": \"USA\" },\n"
				+ "  { \"name\": \"Bob\", \"country\": \"India\" },\n"
				+ "  { \"name\": \"Charlie\", \"country\": \"USA\" },\n"
				+ "  { \"name\": \"David\", \"country\": \"India\" },\n"
				+ "  { \"name\": \"Eve\", \"country\": \"Germany\" }\n" + "]";

		ObjectMapper mapper = new ObjectMapper();

		List<Person> people = mapper.readValue(jsonInput, new TypeReference<List<Person>>() {
		});

		people.stream()
				.collect(Collectors.groupingBy(p -> p.country, 
						Collectors.mapping(p -> p.name, Collectors.toList())// You’ll need to access name
				// manually inside each list if you want to print names otherwise object address
				)).forEach((country, names) -> System.out.println(country + " → " + names));
	
		
		
	
	}
}
