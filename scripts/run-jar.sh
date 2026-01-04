#!/usr/bin/env bash
# Run the packaged jar with an explicit JAVA_HOME
# Usage: ./scripts/run-jar.sh [--java-home /path/to/java] [--profile dev]
set -euo pipefail
JAVA_HOME_ARG=""
PROFILE=dev
while [[ $# -gt 0 ]]; do
  case "$1" in
    --java-home) JAVA_HOME_ARG="$2"; shift 2 ;;
    --profile) PROFILE="$2"; shift 2 ;;
    *) shift ;;
  esac
done
if [ -n "$JAVA_HOME_ARG" ]; then export JAVA_HOME="$JAVA_HOME_ARG"; fi
if [ -z "${JAVA_HOME-}" ]; then echo "ERROR: JAVA_HOME not set"; exit 1; fi
jar=$(ls target/*.jar 2>/dev/null | tail -n 1)
if [ -z "$jar" ]; then echo "ERROR: No jar found in target/ — run 'mvn -DskipTests package' first"; exit 1; fi
"$JAVA_HOME/bin/java" -jar "$jar" --spring.profiles.active="$PROFILE"
