package com.workmotion.service.security.config;

import feign.auth.BasicAuthRequestInterceptor;
import org.springframework.context.annotation.Bean;

public class FeignRequestInterceptor {

  @Bean
  public BasicAuthRequestInterceptor requestInterceptor(
      InternalApiProperties internalApiProperties) {
    return new BasicAuthRequestInterceptor(
        internalApiProperties.getCredentials().getUser(),
        internalApiProperties.getCredentials().getPassword());
  }
}
