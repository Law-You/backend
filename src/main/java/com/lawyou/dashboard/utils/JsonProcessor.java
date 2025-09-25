package com.lawyou.dashboard.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lawyou.dashboard.exception.ResponseException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JsonProcessor {

    private final ObjectMapper objectMapper;

    public <T> T fromJson(String json, TypeReference<T> typeReference){
        try {
            return objectMapper.readValue(json, typeReference);
        } catch (Exception e) {
            throw new ResponseException("Failed to parse JSON");
        }
    }

    public String toJson(Object object){
        try {
            return objectMapper.writeValueAsString(object);
        } catch (Exception e) {
            throw new ResponseException("Failed to convert JSON");
        }
    }
}
