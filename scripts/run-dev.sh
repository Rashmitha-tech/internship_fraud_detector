#!/usr/bin/env bash
# Bash helper to run the app for development.
# Usage:
#   ./scripts/run-dev.sh         # run using H2 dev profile
#   ./scripts/run-dev.sh --docker  # start MySQL via docker compose then run

set -euo pipefail
USE_DOCKER=false
if [ "${1-}" = "--docker" ]; then
  USE_DOCKER=true
fi

if [ "$USE_DOCKER" = true ]; then
  echo "Starting MySQL with Docker Compose..."
  docker compose up -d
fi

JAVA_HOME=${JAVA_HOME:-/usr/lib/jvm/jdk-21}
echo "Using JAVA_HOME=$JAVA_HOME"
export JAVA_HOME

echo "Starting Spring Boot (dev profile -> H2)..."
./mvnw -Dspring-boot.run.profiles=dev spring-boot:run
