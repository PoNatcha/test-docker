#!/bin/bash
set -e

if [ -n "$WAIT_HOST" ] && [ -n "$WAIT_PORT" ]; then
  echo "Waiting for $WAIT_HOST:$WAIT_PORT..."
  until (echo > "/dev/tcp/$WAIT_HOST/$WAIT_PORT") 2>/dev/null; do
    sleep 1
  done
fi

if [ -n "$SELF_CHECK" ]; then
  "$@" &
  PID=$!
  until eval "$SELF_CHECK" >/dev/null 2>&1; do
    sleep 1
  done
  echo "hello world i'm ${SERVICE_NAME:-service}"
  wait "$PID"
  exit $?
fi

echo "hello world i'm ${SERVICE_NAME:-service}"
exec "$@"
