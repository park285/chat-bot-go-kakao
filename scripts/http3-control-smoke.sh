#!/usr/bin/env bash
set -euo pipefail

if [ "${CHATBOTGO_HTTP3_LIVE_SMOKE:-0}" != "1" ]; then
  cat >&2 <<'MSG'
Refusing to run live HTTP/3 control smoke without CHATBOTGO_HTTP3_LIVE_SMOKE=1.

Required env:
  IRIS_TRANSPORT=h3
  IRIS_BASE_URL=https://iris.internal:3001
  IRIS_H3_CA_FILE=/run/chatbotgo/certs/iris-ca.pem
MSG
  exit 2
fi

: "${IRIS_TRANSPORT:?missing IRIS_TRANSPORT}"
: "${IRIS_BASE_URL:?missing IRIS_BASE_URL}"

if [ -z "${IRIS_H3_CA_FILE:-}" ] && [ -n "${IRIS_H3_CA_CERT_FILE:-}" ]; then
  echo "IRIS_H3_CA_CERT_FILE is deprecated; set IRIS_H3_CA_FILE instead" >&2
  IRIS_H3_CA_FILE=$IRIS_H3_CA_CERT_FILE
fi

: "${IRIS_H3_CA_FILE:?missing IRIS_H3_CA_FILE}"

if [ "$IRIS_TRANSPORT" != "h3" ]; then
  echo "IRIS_TRANSPORT must be h3 for HTTP/3 smoke" >&2
  exit 2
fi

case "$IRIS_BASE_URL" in
  https://*) ;;
  *)
    echo "IRIS_BASE_URL must use https:// for HTTP/3 smoke" >&2
    exit 2
    ;;
esac

if [ ! -r "$IRIS_H3_CA_FILE" ]; then
  echo "IRIS_H3_CA_FILE is not readable" >&2
  exit 2
fi

PATH=/usr/local/go/bin:$PATH GOWORK=off \
  go run ./scripts/http3-control-smoke.go
