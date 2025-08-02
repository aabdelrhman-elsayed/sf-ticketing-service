package com.workmotion.service.core.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("okta")
@Data
public class OktaConfigurations {
  private String redirectUrl;
}
