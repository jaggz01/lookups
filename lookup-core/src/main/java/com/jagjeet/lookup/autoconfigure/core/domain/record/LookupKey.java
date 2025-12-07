package com.jagjeet.lookup.autoconfigure.core.domain.record;

import java.util.Objects;

public record LookupKey(String namespace, String key) {

    public LookupKey {
        Objects.requireNonNull(namespace, "Namespace must not be null");
        Objects.requireNonNull(key, "Key must not be null");

        namespace = namespace.trim();
        key = key.trim();

        if (namespace.isEmpty()) {
            throw new IllegalArgumentException("Namespace must not be empty");
        }
        if (key.isEmpty()) {
            throw new IllegalArgumentException("Key must not be empty");
        }
    }

    @Override
    public String toString() {
        return namespace + ":" + key;
    }
}
