package com.jagjeet.lookup.autoconfigure.core.model;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

@Data
public class LookupResult {
    JsonNode jsonNode;
    long cas;
}

