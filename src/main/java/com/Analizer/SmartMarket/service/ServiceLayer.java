package com.Analizer.SmartMarket.service;

import java.util.Optional;

import com.Analizer.SmartMarket.dal.MSSQLQuery;
import org.springframework.stereotype.Service;

@Service
public class ServiceLayer { 

    private final MSSQLQuery query;

    public ServiceLayer(MSSQLQuery query) {
        this.query = query;
    }

    public <T> Optional<T> executeQuery(String message, Class<T> resultType) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Query message cannot be null or empty");
        }
        
        if (resultType == null) {
            throw new IllegalArgumentException("Result type cannot be null");
        }

        return query.sqlQuery(message, resultType);
    }
}