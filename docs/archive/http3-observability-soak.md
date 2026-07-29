# HTTP/3 Observability And Soak Gate

## Required Metrics

Webhook delivery:

```text
webhook_delivery_total{transport="h2c|h3", outcome="..."}
webhook_delivery_duration_seconds{transport="h2c|h3"}
webhook_queue_wait_seconds{transport="h2c|h3"}
```

HTTP/3 transport:

```text
h3_connection_open_total
h3_connection_reconnect_total
h3_active_streams
h3_queue_full_total
h3_tls_verify_failure_total
h3_udp_error_total
```

If the active metrics backend cannot label by transport, keep existing h2c metric names unchanged and add separate `h3_*` series.

## Qlog

Keep qlog off by default. Enable it only for bounded incident windows:

```env
CHATBOTGO_H3_QLOG_DIR=/var/log/chatbotgo/qlog
IRIS_H3_QLOG_DIR=/var/log/iris/qlog
```

Qlog files may include timing and connection metadata. Do not retain them as normal application logs.

## H2C Reduction Gate

Do not remove or restrict h2c until all conditions are true:

```text
7일 이상 h3 webhook error rate가 h2c 대비 같거나 낮음
h3 control/reply smoke와 live traffic 모두 안정
UDP firewall/NAT issue 없음
rollback 훈련 완료
인증서 자동 갱신/렌더링 검증 완료
운영자가 h2c 제거 승인
```

H2C removal must be a separate approved change.
