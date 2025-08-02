package com.workmotion.service.aws;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.client.builder.AwsClientBuilder;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.sqs.AmazonSQSAsync;
import com.amazonaws.services.sqs.AmazonSQSAsyncClient;
import com.workmotion.service.aws.properties.SqsConsumerProperties;
import com.workmotion.service.aws.properties.SqsProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.EnableScheduling;

@RequiredArgsConstructor
@Configuration
@EnableConfigurationProperties({SqsProperties.class, SqsConsumerProperties.class})
@EnableScheduling
public class SqsConfiguration {

  private final SqsProperties sqsProperties;

  @Bean
  @Profile("!local")
  public AmazonSQSAsync amazonSQSAsync(AWSCredentialsProvider awsCredentialsProvider) {
    return AmazonSQSAsyncClient.asyncBuilder()
        .withRegion(Regions.fromName(sqsProperties.getRegion()))
        .withCredentials(awsCredentialsProvider)
        .build();
  }

  @Bean
  @Profile("local")
  public AmazonSQSAsync amazonSQSAsyncLocal(AWSCredentialsProvider awsCredentialsProvider) {
    return AmazonSQSAsyncClient.asyncBuilder()
        .withEndpointConfiguration(
            new AwsClientBuilder.EndpointConfiguration(
                sqsProperties.getLocalEndpointUrl(), sqsProperties.getRegion()))
        .withCredentials(awsCredentialsProvider)
        .build();
  }
}
