package com.jagjeet.lookup.client.api;

import com.fasterxml.jackson.databind.JavaType;
import com.jagjeet.lookup.api.LookupAPI;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DefaultLookupAPI implements LookupAPI {
    @Override
    public <T> Optional<T> get(String namespace, String key, Class<T> valueType) {
        return Optional.empty();
    }

    @Override
    public <T> Optional<T> get(String namespace, String key, JavaType valueType) {
        return Optional.empty();
    }
}
