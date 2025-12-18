package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.jagjeet.lookup.core.exception.LookUpWriteFailedException;
import com.jagjeet.lookup.core.exception.LookupJsonProcessingException;
import com.jagjeet.lookup.core.record.LookupKey;

import java.util.Map;
import java.util.Optional;

public interface LookupAPI {

    Map<String, String> getAllInNameSpace(LookupKey lookupKey);

    <T> Optional<T> get(LookupKey lookupKey, TypeReference<T> typeReference) throws LookupJsonProcessingException;

    <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) throws LookupJsonProcessingException;

    <T> void saveOrUpdate(LookupKey lookupKey, T value) throws LookUpWriteFailedException;

}
