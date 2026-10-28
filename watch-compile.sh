#!/bin/sh

LAST=""
while true; do
  CURRENT=$(find src/main/java -name '*.java' -exec stat -c '%Y %n' {} \; | sort | md5sum)
  if [ "$CURRENT" != "$LAST" ]; then
    LAST="$CURRENT"
    sleep 0.5
    ./mvnw compile
  fi
  sleep 1
done