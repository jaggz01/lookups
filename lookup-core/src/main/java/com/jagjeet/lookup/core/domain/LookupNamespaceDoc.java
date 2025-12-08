package com.jagjeet.lookup.core.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.couchbase.core.mapping.Document;

import java.util.Map;

@Data
@Document
public class LookupNamespaceDoc {
    @Id
    public String namespace;
    public Map<String, LookupEntry> value;
}
