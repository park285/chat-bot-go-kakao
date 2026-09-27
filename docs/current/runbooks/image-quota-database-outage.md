# Image quota database outage

`IMAGE_QUOTA_DAILY > 0`인 runtime은 quota database가 없으면 시작하지 않으며, 실행 중 reserve
query가 실패하면 image generation을 허용하지 않습니다. `IMAGE_QUOTA_FAIL_OPEN`은 retired
configuration이므로 값과 무관하게(빈 값 포함) 설정되어 있으면 시작 오류입니다. 이 가드의 도입
리비전(08a61af12), 제거 조건(운영 `bot.env`·`common.env`·stack-secrets master와 운영 컨테이너 env에서
키 0건), 삭제 시점과 재검토 날짜(2026-12-31)는 `internal/config/retired_settings.go`의 통합 퇴역 표에
있습니다. 2026-09-26 운영 확인은 kt032의 `bot.env`·`common.env`만 다뤘으므로, 가드를 지우기 전에
chatbotgo-ops가 stack-secrets master와 운영 컨테이너 env의 키 존재를 확인해야 합니다.

## 진단

1. `docker compose ps`와 PostgreSQL health를 확인합니다.
2. bot log에서 `image_quota_database_missing`, `quota_reserve_failed`,
   `quota_release_failed`의 count와 최초·최종 시각만 확인합니다. 사용자 ID와 error 원문은
   evidence artifact로 복사하지 않습니다.
3. static secret은 원문을 열지 않고 `DATABASE_URL`의 presence와 source file metadata만 확인합니다.
4. PostgreSQL 연결, schema migration level, `image_quota_usage` table 존재 여부를 read-only로
   확인합니다.

## 복구

- 원인은 PostgreSQL service, network/TLS, credential permission, schema 중 하나로 좁혀 해당
  owner에서 복구합니다.
- quota bypass, daily limit 변경, exempt identity 추가, synthetic success 반환으로 복구하지
  않습니다.
- restart나 redeploy가 필요하면 별도 운영 승인을 받은 뒤 canonical deploy script를 사용합니다.
- health/readiness가 회복되고 `quota_reserve_failed`가 더 이상 증가하지 않는지 확인합니다.

Database write, migration, secret sync, restart, redeploy, restore는 각각의 운영 승인과 runbook을
따릅니다. 결과가 불명확하면 image generation을 허용하지 않고 unavailable 상태를 유지합니다.
