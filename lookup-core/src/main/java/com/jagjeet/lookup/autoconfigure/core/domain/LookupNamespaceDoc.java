package com.jagjeet.lookup.autoconfigure.core.domain;

import lombok.Data;

import java.util.Map;

@Data
public class LookupNamespaceDoc {
    public String namespace;
    public Map<String, LookupEntry> value;
}
