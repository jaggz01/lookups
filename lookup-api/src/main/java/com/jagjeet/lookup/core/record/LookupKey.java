package com.jagjeet.lookup.core.record;

import java.util.Objects;

public record LookupKey(String namespace, String key) {

    public LookupKey {
        Objects.requireNonNull(namespace, "Namespace must not be null");

        namespace = namespace.trim();
        key = Objects.nonNull(key) ? key.trim() : null;

        if (namespace.isEmpty()) {
            throw new IllegalArgumentException("Namespace must not be empty");
        }
    }

    @Override
    public String toString() {
        return namespace + ":" + key;
    }
}
