package com.workmotion.service.consumer;

import com.amazonaws.services.sqs.AmazonSQSAsync;
import com.amazonaws.services.sqs.model.DeleteMessageRequest;
import com.amazonaws.services.sqs.model.Message;
import com.amazonaws.services.sqs.model.MessageSystemAttributeName;
import com.amazonaws.services.sqs.model.ReceiveMessageRequest;
import com.amazonaws.services.sqs.model.ReceiveMessageResult;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.workmotion.service.aws.properties.SqsConsumerProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public abstract class AbstractQueueConsumer<T> {

  private final AmazonSQSAsync amazonSQSAsync;
  private final ObjectMapper objectMapper;
  private final SqsConsumerProperties sqsConsumerProperties;
  private final String queueUrl;
  private final Class<T> type;

  public void pollQueue() {
    log.debug("Polling {} for messages...", queueUrl);
    ReceiveMessageResult receiveMessageResult =
        amazonSQSAsync.receiveMessage(
            new ReceiveMessageRequest(queueUrl)
                .withWaitTimeSeconds(getWaitTimeSeconds())
                .withAttributeNames(
                    MessageSystemAttributeName.MessageDeduplicationId.toString(),
                    MessageSystemAttributeName.ApproximateReceiveCount.toString())
                .withMaxNumberOfMessages(getMaxNumberOfMessages()));
    receiveMessageResult.getMessages().forEach(this::handleMessage);
  }

  private void handleMessage(Message message) {
    try {
      log.debug("Received message {}", message);
      var userEvent = parseEvent(message.getBody());
      handleEvent(message, userEvent);
    } catch (Exception ex) {
      log.error("Exception when processing message", ex);
      // Not re-throwing Exception cause handling of other messages can still be successful
      return;
    }
    // Only deleting message from the queue when processing was successful
    log.debug("Successfully processed message, deleting it {}", message);
    amazonSQSAsync.deleteMessage(new DeleteMessageRequest(queueUrl, message.getReceiptHandle()));
  }

  private T parseEvent(String body) {
    try {
      return objectMapper.readValue(body, type);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(String.format("Failed to parse event from body %s", body), e);
    }
  }

  protected Integer getWaitTimeSeconds() {
    return sqsConsumerProperties.getWaitTimeSeconds();
  }

  protected Integer getMaxNumberOfMessages() {
    return sqsConsumerProperties.getMaxNumberOfMessages();
  }

  protected void handleEvent(Message message, T event) {
    handleEvent(event);
  }

  protected void handleEvent(T event) {}
}
