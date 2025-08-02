package com.workmotion.service.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties("internal-api")
public class InternalApiProperties {

  private Credentials credentials;

  @Data
  public static class Credentials {
    private String user;
    private String password;
  }
}
