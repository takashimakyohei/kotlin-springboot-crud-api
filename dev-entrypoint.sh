#!/bin/bash
set -e

while true; do
  ./gradlew bootRun &
  PID=$!
  # src, resources, buildファイルの変更を監視
  inotifywait -e modify,create,delete -r src src/main/resources build.gradle.kts settings.gradle.kts > /dev/null 2>&1
  kill $PID
  wait $PID
  echo "[INFO] Change detected. Restarting Spring Boot..."
done

