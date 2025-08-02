package com.workmotion.service.aws;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@RequiredArgsConstructor
@Configuration
@EnableConfigurationProperties({AWSProperties.class})
public class AWSConfig {
  private final AWSProperties awsProperties;

  @Bean
  @Profile("!local")
  public AWSCredentialsProvider awsCredentialsProvider() {
    return new DefaultAWSCredentialsProviderChain();
  }

  @Bean
  @Profile("local")
  public AWSStaticCredentialsProvider awsCredentialsProviderLocal() {
    return new AWSStaticCredentialsProvider(
        new BasicAWSCredentials(awsProperties.getAccessKey(), awsProperties.getSecretKey()));
  }
}
