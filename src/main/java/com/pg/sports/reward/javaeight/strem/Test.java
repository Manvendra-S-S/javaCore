package com.pg.sports.reward.javaeight.strem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {

	List<String> orders = Arrays.asList( 
			"299.99,Electronics,2023-06-21T14:35:00",
		    "299.99,Electronics,2023-06-21T14:35:00", 
		    "159.99,Clothing,2023-06-21T15:40:00",  
		    "159.99,Clothing,2023-06-21T15:40:00",  
		    "199.99,Electronics,2023-06-22T09:15:00", 
		    "149.99,Home,2023-06-22T10:20:00" 
		); 

		public static Map<String, Double> analyzeOrders(List<String> orders,String startDateTime,String endDateTime){
			DateTimeFormatter customeDateTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:m");
			DateTimeFormatter isoDateTime = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
			LocalDateTime start = LocalDateTime.parse(startDateTime, customeDateTime);
			LocalDateTime end = LocalDateTime.parse(endDateTime, customeDateTime);
			System.out.println(end+" "+ endDateTime);
			Map<String, Double>  map = new HashMap();
			for(String order:orders) {
				String[] split = order.split(",");
				String date = split[2];
				LocalDateTime orderDate = LocalDateTime.parse(date, isoDateTime);
				 if (!orderDate.isBefore(start) && !orderDate.isAfter(end)) {
			            String category = split[1];
			            double amount = Double.parseDouble(split[0]);
			            map.put(category, map.getOrDefault(category, 0.0) + amount);
			        }
			}
			return map;
		} 
	
	public static void main(String[] args) {
			List<String> orders = Arrays.asList( 
				    "299.99,Electronics,2023-06-21T14:35:00", 
				    "299.99,Electronics,2023-06-21T14:35:00", 
				    "159.99,Clothing,2023-06-21T15:40:00",  
				    "199.99,Electronics,2023-06-22T09:15:00", 
				    "149.99,Home,2023-06-22T10:20:00" 
				); 			
	Map<String, Double> ans = analyzeOrders(orders,"2023-06-21 00:0","2023-06-21 23:5");
		ans.entrySet().forEach( k -> {
		System.out.println(		k.getKey() +" "+k.getValue());			
		});
	}
}
