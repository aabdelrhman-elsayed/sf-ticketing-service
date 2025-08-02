package com.workmotion.service;

import static org.testcontainers.containers.localstack.LocalStackContainer.Service.S3;
import static org.testcontainers.containers.localstack.LocalStackContainer.Service.SNS;
import static org.testcontainers.containers.localstack.LocalStackContainer.Service.SQS;

import java.util.Map;
import org.junit.ClassRule;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.testcontainers.containers.BindMode;
import org.testcontainers.containers.localstack.LocalStackContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest(classes = {MainApplication.class})
//@ContextConfiguration(initializers = BaseIT.Initializer.class)
@AutoConfigureMockMvc
@ActiveProfiles(profiles = {"integration-test", "local"})
public class BaseIT {

//  private static final String POSTGRES_IMAGE_NAME = "postgres:latest";
//  private static final String LOCALSTACK_IMAGE = "localstack/localstack:0.11.3";
  private static final String WORKMOTION = "workmotion";

  //  @ClassRule
  //  public static PostgreSQLContainer postgresdb =
  //      new PostgreSQLContainer<>(DockerImageName.parse(POSTGRES_IMAGE_NAME))
  //          .withUsername(WORKMOTION)
  //          .withPassword(WORKMOTION)
  //          .withDatabaseName(WORKMOTION)
  //          .withReuse(true);

//  @ClassRule
//  public static LocalStackContainer localstack =
//      new LocalStackContainer(DockerImageName.parse(LOCALSTACK_IMAGE))
//          .withServices(S3, SQS, SNS)
//          .withEnv("DEFAULT_REGION", "eu-central-1")
//          .withEnv("AWS_DEFAULT_REGION", "eu-central-1")
//          .withClasspathResourceMapping(
//              "/localstack/docker-entrypoint-initaws",
//              "/docker-entrypoint-initaws.d",
//              BindMode.READ_ONLY)
//          // The default wait strategy of the LocalStack Testcontainers module waits for the
//          // "Ready." log output.
//          // Unfortunately, this output might be visible before all our scripts finished the
//          // initialization. That's why we override it.
//          .withReuse(true)
//          .waitingFor(Wait.forLogMessage(".*Finished AWS stack creation\\.\n", 1));

//  public static class Initializer
//      implements ApplicationContextInitializer<ConfigurableApplicationContext> {
//    @Override
//    public void initialize(ConfigurableApplicationContext configurableApplicationContext) {
//      //      postgresdb.start();
//      localstack.start();
//
//      //      TestPropertyValues values =
//      //          TestPropertyValues.of("spring.datasource.url=" + postgresdb.getJdbcUrl());
//      //      values.applyTo(configurableApplicationContext);
//
//      // MessageBus SQS configuration
//      String sqsEndpoint = localstack.getEndpointConfiguration(SQS).getServiceEndpoint();
//      TestPropertyValues.of(
//              Map.of(
//                  "message-bus.sqs.queues.user-event-queue.url",
//                      String.format("%s/000000000000/UserEventQueue.fifo", sqsEndpoint),
//                  "message-bus.sqs.queues.action-item-commands-queue.url",
//                      String.format("%s/000000000000/ActionItemCommandsQueue.fifo", sqsEndpoint)))
//          .applyTo(configurableApplicationContext);
//
//      // Employee contract related queues
//      TestPropertyValues.of(
//              Map.of(
//                  "message-bus.sqs.queues.employee-contract-events-queue.url",
//                  String.format("%s/000000000000/EmployeeContractEventsQueue.fifo", sqsEndpoint),
//                  "message-bus.sqs.queues.docusign-events-queue.url",
//                  String.format("%s/000000000000/DocusignEventsQueue.fifo", sqsEndpoint),
//                  "message-bus.sqs.queues.employment-contract-onboarding-data-collected-events-queue.url",
//                  String.format(
//                      "%s/000000000000/EmploymentContractOnboardingDataCollectedEventsQueue.fifo",
//                      sqsEndpoint)))
//          .applyTo(configurableApplicationContext);
//
//      TestPropertyValues.of(
//              Map.of(
//                  // Disable SQS consumer for most integration tests, the ones that need it can
//                  // enable this property
//                  "message-bus.sqs.consumer.enabled", "false",
//                  // Reduce polling latency for integration test, normally it could take up to 20
//                  // seconds
//                  "message-bus.sqs.consumer.pollingFixedDelayMilliseconds", "100",
//                  "message-bus.sqs.queues.scheduled-events-queue.pollingFixedDelayMilliseconds",
//                      "100",
//                  "message-bus.sqs.queues.company-scheduled-events-queue.pollingFixedDelayMilliseconds",
//                      "100",
//                  "message-bus.sqs.consumer.waitTimeSeconds", "1"))
//          .applyTo(configurableApplicationContext);
//
//      // MessageBus SNS configuration
//      TestPropertyValues.of(
//              Map.of(
//                  "message-bus.sns.localEndpointUrl",
//                  localstack.getEndpointConfiguration(SNS).getServiceEndpoint(),
//                  "message-bus.sns.topics.onboarding-timeline-topic.arn",
//                  "arn:aws:sns:eu-central-1:000000000000:OnboardingTimelineEventsTopic"))
//          .applyTo(configurableApplicationContext);
//
//      // S3 FileManager configuration
//      TestPropertyValues.of(
//              Map.of(
//                  "file-manager.s3.localEndpointUrl",
//                      localstack.getEndpointConfiguration(S3).getServiceEndpoint(),
//                  "file-manager.s3.publicBucket", "workmotion-public-test-bucket",
//                  "file-manager.s3.privateBucket", "workmotion-private-test-bucket"))
//          .applyTo(configurableApplicationContext);
//    }
//  }
}
