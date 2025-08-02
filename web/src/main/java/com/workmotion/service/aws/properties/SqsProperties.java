package com.workmotion.service.aws.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "message-bus.sqs")
@Data
public class SqsProperties {
  private String region;
  private String localEndpointUrl;
}
