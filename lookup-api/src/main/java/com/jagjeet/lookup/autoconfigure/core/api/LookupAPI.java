package com.jagjeet.lookup.autoconfigure.core.api;

import com.fasterxml.jackson.databind.JavaType;

import java.util.Optional;

public interface LookupAPI {

    <T> Optional<T> get (String namespace, String key, Class<T> valueType);

    <T> Optional<T> get (String namespace, String key, JavaType valueType);
}
