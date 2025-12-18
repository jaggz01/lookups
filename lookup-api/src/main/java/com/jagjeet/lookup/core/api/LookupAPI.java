package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JavaType;
import com.jagjeet.lookup.core.exception.LookUpWriteFailedException;
import com.jagjeet.lookup.core.exception.LookupJsonProcessingException;
import com.jagjeet.lookup.core.record.LookupKey;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface LookupAPI {

    public Map<String, String> getAllInNameSpace(LookupKey lookupKey);

    public <T> Optional<T> get(LookupKey lookupKey, TypeReference<T> typeReference) throws LookupJsonProcessingException;

    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) throws LookupJsonProcessingException;

    public <T> void save(LookupKey lookupKey, T value) throws LookUpWriteFailedException;

}
