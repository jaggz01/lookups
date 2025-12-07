package com.jagjeet.lookup.autoconfigure.core.api;

import com.fasterxml.jackson.databind.JavaType;

import java.util.Optional;

public class DefaultLookupAPI implements LookupAPI{
    @Override
    public <T> Optional<T> get(String namespace, String key, Class<T> valueType) {
        return Optional.empty();
    }

    @Override
    public <T> Optional<T> get(String namespace, String key, JavaType valueType) {
        return Optional.empty();
    }
}
