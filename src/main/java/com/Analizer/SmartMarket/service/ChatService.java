package com.Analizer.SmartMarket.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class ChatService {

	@Value("${google.gemini.api.key}")
	 private String apiKey;
	
	public String chattingMethod(String message) {
		try {
            Client client = Client.builder()
                .apiKey(apiKey) // Replace with actual key
                .build();
            
            
            GenerateContentResponse response = client.models.generateContent(
                "gemini-2.5-flash",
                message,
                null
            );
            
            String result = response.text();
            System.out.println("API Response: " + result);
            return result;
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return "Error: " + e.getMessage();
        }
	}
}
