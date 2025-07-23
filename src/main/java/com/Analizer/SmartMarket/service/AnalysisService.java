package com.Analizer.SmartMarket.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class AnalysisService {
	
	 @Value("${google.gemini.api.key}")
	 private String apiKey;
	 
    public String generateContent(String message) {
        
    	String all_message = "Sen faqat MS SQL so'rovi yozasan. Javob faqat SQL bo'lishi kerak — boshqa hech qanday matn bo'lmasin. "
    		    + "Ma'lumotlar bazasida bitta table bor: Products. Undagi columnlar quyidagicha (ism va typelarni aynan shu holatda saqla):\n"
    		    + "int product_id, String store_id, String barcode, String name, String stock, String cost_price, String sale_price, String foyda, Long month_foyda\n\n"
    		    + "Column isimlarini men yozgnimdek ol o'zgartirma. So'rovlar MS SQL formatida bo'lishi kerak. Column nomlarini o'zgartirma. Javobda faqat **bitta** `SELECT` query bo'lishi kerak.\n"
    		    + "So'rov natijasi to'g'ridan-to'g'ri `nativeQuery`'ga yuboriladi. Shuning uchun MUHIM: Barcha column nomlarini aynan yuqorida ko'rsatilgandek yoz (product_id, store_id, cost_price, sale_price, month_foyda).\n"
    		    + "Savol: " + message;

    	
        try {
            Client client = Client.builder()
                .apiKey(apiKey) // Replace with actual key
                .build();
            
            System.out.println("Client created"); // Debug print
            
            GenerateContentResponse response = client.models.generateContent(
                "gemini-2.5-flash",
                all_message,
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