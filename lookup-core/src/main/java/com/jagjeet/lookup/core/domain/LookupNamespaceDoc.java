package com.jagjeet.lookup.core.domain;

import lombok.Data;

import java.util.Map;

@Data
public class LookupNamespaceDoc {
    public String namespace;
    public Map<String, LookupEntry> value;
}
