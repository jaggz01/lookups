package com.jagjeet.lookup.model;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

@Data
public class LookupResult {
    JsonNode jsonNode;
    long cas;
}

