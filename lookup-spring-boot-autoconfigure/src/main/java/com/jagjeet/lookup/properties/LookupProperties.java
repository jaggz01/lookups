package com.jagjeet.lookup.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(value = "lookup")
@Data
public class LookupProperties {
    private boolean enabled = true;
    private boolean cacheEnabled = true;
    private Cache cache = new Cache();
    static class Cache {
        private Duration ttl;
    }
}
