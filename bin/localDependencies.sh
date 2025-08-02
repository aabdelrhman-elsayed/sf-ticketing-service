#!/bin/bash
if [ "$1" == "start" ]; then
  docker-compose -f docker-compose-dev.yml up -d
elif [ "$1" == "stop" ]; then
  docker-compose -f docker-compose-dev.yml down
else
  echo "Usage: localDependencies.sh start|stop"
fi
