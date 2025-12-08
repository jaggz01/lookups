package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.databind.JavaType;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class DefaultLookupAPI implements LookupAPI{

    private final LookupRepository lookupRepository;

    @Override
    public <T> Optional<List<T>> get(String namespace, Class<T> valueType) {
        return lookupRepository.findByNamespace(namespace);
    }

    @Override
    public <T> Optional<T> get(String namespace, String key, JavaType javaType) {
        return lookupRepository.findByNamespaceAndKey(namespace, key);
    }
}
