#!/usr/bin/env bash

echo "Creating SQS queues..."

echo "Creating UserEventQueueDLQ."
awslocal sqs create-queue --queue-name UserEventQueueDLQ.fifo --attributes file:///docker-entrypoint-initaws.d/user-event-queue/create-dlq-attributes.json

echo "Creating UserEventQueue."
awslocal sqs create-queue --queue-name UserEventQueue.fifo --attributes file:///docker-entrypoint-initaws.d/user-event-queue/create-queue-attributes.json

echo "Creating DocusignEventsQueue"
awslocal sqs create-queue --queue-name DocusignEventsQueue.fifo --attributes file:///docker-entrypoint-initaws.d/queue-configurations/fifo-queue-attributes.json

echo "Creating EmployeeContractEventsQueue"
awslocal sqs create-queue --queue-name EmployeeContractEventsQueue.fifo --attributes file:///docker-entrypoint-initaws.d/queue-configurations/fifo-queue-attributes.json

echo "Creating ActionItemCommandsQueue"
awslocal sqs create-queue --queue-name ActionItemCommandsQueue.fifo --attributes file:///docker-entrypoint-initaws.d/queue-configurations/fifo-queue-attributes.json

echo "Creating EmploymentContractOnboardingDataCollectedEventsQueue"
awslocal sqs create-queue --queue-name EmploymentContractOnboardingDataCollectedEventsQueue.fifo --attributes file:///docker-entrypoint-initaws.d/queue-configurations/fifo-queue-attributes.json

echo "Finished SQS queues creation."
