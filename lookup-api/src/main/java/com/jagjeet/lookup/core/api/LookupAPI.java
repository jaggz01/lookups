package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.jagjeet.lookup.core.record.LookupKey;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface LookupAPI {

    public <T> Map<String, String> getAllInNameSpace(LookupKey lookupKey, Class<T> valueType);
    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) throws JsonProcessingException ;
}
