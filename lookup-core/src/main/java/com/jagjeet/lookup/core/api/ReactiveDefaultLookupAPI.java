package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.jagjeet.lookup.core.exception.LookUpWriteFailedException;
import com.jagjeet.lookup.core.exception.LookupJsonProcessingException;
import com.jagjeet.lookup.core.record.LookupKey;
import reactor.core.publisher.Mono;

import java.util.Map;

public class ReactiveDefaultLookupAPI implements  ReactiveLookupAPI{
    @Override
    public Mono<Map<String, String>> getAllInNameSpace(LookupKey lookupKey) {
        return null;
    }

    @Override
    public <T> Mono<T> get(LookupKey lookupKey, TypeReference<T> typeReference) throws LookupJsonProcessingException {
        return null;
    }

    @Override
    public <T> Mono<T> get(LookupKey lookupKey, Class<T> valueType) throws LookupJsonProcessingException {
        return null;
    }

    @Override
    public <T> void saveOrUpdate(LookupKey lookupKey, T value) throws LookUpWriteFailedException {

    }
}
