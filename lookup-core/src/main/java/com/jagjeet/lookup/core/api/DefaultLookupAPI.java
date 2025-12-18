package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.jagjeet.lookup.core.record.LookupKey;
import com.jagjeet.lookup.core.service.LookupService;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class DefaultLookupAPI implements LookupAPI {

    private final LookupService lookupService;

    public <T> Map<String, String> getAllInNameSpace(LookupKey lookupKey, Class<T> valueType) {
        return lookupService.getAllInNamespace(lookupKey);
    }

    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) throws JsonProcessingException {
        return lookupService.get(lookupKey, valueType);
    }
}
