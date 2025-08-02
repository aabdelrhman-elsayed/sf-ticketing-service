package com.workmotion.service.aws.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "message-bus.sqs.consumer")
@Data
public class SqsConsumerProperties {
  private Integer waitTimeSeconds;
  private Integer maxNumberOfMessages;
}
