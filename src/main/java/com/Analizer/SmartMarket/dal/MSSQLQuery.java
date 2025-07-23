package com.Analizer.SmartMarket.dal;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Analizer.SmartMarket.service.AnalysisService;

import jakarta.persistence.EntityManager;
import java.util.Optional;
import java.util.List;

@Repository
public class MSSQLQuery {

    private final EntityManager entityManager;
    private final AnalysisService service;

    @Autowired
    public MSSQLQuery(EntityManager entityManager, AnalysisService service) {
        this.entityManager = entityManager;
        this.service = service;
    }

    /*
      AI'dan gelen mesajla tekil (single) sonuç döndürür.
    */
    
    public <T> Optional<T> sqlQuery(String message, Class<T> resultType) {
        try {
        	System.out.println("AI tarafından üretilen sorgu: ");
            Session session = entityManager.unwrap(Session.class);
            String query = parseAndValidateQuery(service.generateContent(message)); 

            System.out.println("AI tarafından üretilen sorgu: " + query);

            T result = session.createNativeQuery(query, resultType)
                              .getSingleResult();

            return Optional.ofNullable(result);
        } catch (Exception e) {
            System.err.println("sqlQuery hatası: " + e.getMessage());
            e.printStackTrace();
            return Optional.empty();
        }
    }

    /**
     * AI'dan gelen mesajla liste şeklinde veri döndürür.
     */
    public <T> List<T> sqlQueryList(String message, Class<T> resultType) {
        try {
            Session session = entityManager.unwrap(Session.class);
            String query = parseAndValidateQuery(service.generateContent(message));

            System.out.println("AI tarafından üretilen liste sorgusu: " + query);

            return session.createNativeQuery(query, resultType).getResultList();
        } catch (Exception e) {
            System.err.println("sqlQueryList hatası: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * AI'dan gelen cevabı temizler ve yalnızca SELECT sorgularına izin verir.
     */
    private String parseAndValidateQuery(String aiResponse) {
        // Gereksiz başlıkları, satır sonlarını ve noktalı virgülü kaldır
        String query = aiResponse.replaceAll("^SQL:\\s*", "")
                                 .replaceAll(";$", "")
                                 .trim();

        // Küçük harfe çevirip SELECT ile başlıyor mu kontrol et
        if (!query.toLowerCase().startsWith("select")) {
            throw new IllegalArgumentException("Sadece SELECT sorgularına izin verilir: " + query);
        }
        
        // Java alan isimlerini veritabanı kolon isimlerine dönüştür
        query = query.replaceAll("productId", "product_id")
                     .replaceAll("storeId", "store_id")
                     .replaceAll("costPrice", "cost_price")
                     .replaceAll("salePrice", "sale_price")
                     .replaceAll("monthFoyda", "month_foyda");

        return query;
    }
}