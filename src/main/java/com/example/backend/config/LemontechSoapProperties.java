package com.example.backend.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "lemontech.soap")
@Getter
@Setter
public class LemontechSoapProperties {
    private String keyClient;
    private String userName;
    private String password;

}
