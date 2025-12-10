package com.jagjeet.lookup.core.domain;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

@Data
public class LookupEntry {

    public JsonNode jsonNode;
    public long version;
    public String valueType;
    public Object value;


}
