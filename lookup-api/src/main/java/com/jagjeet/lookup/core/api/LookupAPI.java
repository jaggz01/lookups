package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.databind.JavaType;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface LookupAPI {

    <T> Optional<List<T>> get (String namespace, Class<T> valueType);
    <T> Optional<T> get (String namespace, String key, JavaType javaType);
}
