package com.workmotion.service.core.configuration;

import java.util.List;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("workmotion.frontend")
@Data
public class FrontendConfigurations {
  private List<String> allowedOrigins;
  private String signupPageUrl;
  private String resetPasswordPageUrl;
  private String baseUrl;
}
