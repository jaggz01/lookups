package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.jagjeet.lookup.core.exception.LookUpWriteFailedException;
import com.jagjeet.lookup.core.exception.LookupJsonProcessingException;
import com.jagjeet.lookup.core.record.LookupKey;
import reactor.core.publisher.Mono;

import java.util.Map;

public interface ReactiveLookupAPI {

    Mono<Map<String, String>> getAllInNamespace(LookupKey lookupKey);

    <T> Mono<T> get(LookupKey lookupKey, TypeReference<T> typeReference) throws LookupJsonProcessingException, JsonProcessingException;

    <T> Mono<T> get(LookupKey lookupKey, Class<T> valueType) throws LookupJsonProcessingException, JsonProcessingException;

    <T> void saveOrUpdate(LookupKey lookupKey, T value) throws LookUpWriteFailedException, JsonProcessingException;
}
