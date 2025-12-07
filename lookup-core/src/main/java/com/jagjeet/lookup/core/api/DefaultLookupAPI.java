package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.databind.JavaType;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class DefaultLookupAPI implements LookupAPI{

    @Override
    public <T> Optional<List<T>> get(String namespace, Class<T> valueType) {
        return Optional.empty();
    }

    @Override
    public <T> Optional<T> get(String namespace, String key, JavaType javaType) {
        return Optional.empty();
    }
}
