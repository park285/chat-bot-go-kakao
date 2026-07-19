# 질문 도움말 자산 계약

`internal/bot/assets/help/catalog.json`이 질문 도움말의 편집 가능한 의미 원본이다. 이 catalog가 카드 순서, 카드별 명령과 설명, 전체 텍스트 도움말, PNG 파일명과 승인 SHA-256을 소유한다.

`commands-basic.png`, `commands-session-user.png`, `commands-image-tools.png`는 승인된 렌더 결과다. 저장소에는 현재 이 PNG를 재현하는 deterministic raster renderer가 없다. 따라서 PNG의 픽셀과 catalog 의미가 일치하는지는 시각 검토가 소유하고, 테스트는 다음 경계를 강제한다.

- catalog가 유효한 JSON이며 필수 의미 필드가 비어 있지 않다.
- catalog 순서가 `basic`, `session-user`, `image-tools`이고 각 PNG의 SHA-256이 승인값과 일치한다.
- runtime 전체 텍스트 도움말이 catalog의 모든 카드 제목, 명령, 설명을 포함한다.
- `!이미지` legacy 별칭은 새 도움말에서 노출하지 않는다.

## 카드 변경 절차

1. `catalog.json`의 명령, 설명, 순서 또는 제목을 먼저 수정한다.
2. 동일한 의미를 반영한 PNG를 디자인 도구에서 다시 렌더한다. 기존 3장 순서와 시각 체계를 바꾸는 경우 별도 제품 검토가 필요하다.
3. 각 PNG를 직접 열어 잘림, 대비, 글자 오류와 catalog 의미의 일치를 검토한다.
4. `sha256sum internal/bot/assets/help/*.png`로 승인 후보 hash를 계산하고 catalog의 `sha256`을 갱신한다.
5. `go test ./internal/bot -run 'TestQuestionHelp' -count=1`을 실행한다.

이미지를 읽기 어려운 사용자는 `!도움 질문 텍스트`로 동일한 전체 의미를 텍스트로 받을 수 있다. 일반 `!도움` 응답에도 이 명령을 안내한다. 이미지 전송 기능이 없거나 typed-nil인 경우에도 같은 텍스트 경로를 사용한다.

## `!이미지` legacy 별칭 종료 기준

`!이미지`는 호환성을 위해 계속 파싱하지만 새 도움말에는 표시하지 않는다. parser는 이 경로를 `CommandSourceLegacyImage`로 표시하고 runtime은 `chat_bot_bot_legacy_image_alias_total`을 증가시킨다. 현재 `!질문 이미지 ...` 또는 이미지 첨부·답장 상태의 `!질문 ...`은 이 counter를 증가시키지 않는다.

별칭 제거 검토는 이 metric이 포함된 버전이 production 전체 replica에 배포된 뒤 시작한다. 아래 조건을 모두 충족하기 전에는 별칭을 제거하지 않는다.

1. 전체 replica를 합산한 `increase(chat_bot_bot_legacy_image_alias_total[30d])`가 연속 30일 동안 0이다.
2. 마지막 legacy 관측 뒤 durable inbox retry/idempotency 최소 보존 기간 7일이 추가로 지났다.
3. 같은 기간 support 문서나 운영 기록에 legacy 사용자가 없고, canonical 이미지 질문 경로의 정상 동작이 확인됐다.

legacy 관측이 한 건이라도 생기면 30일 관측 창을 그 시점부터 다시 시작한다. 제거 시에는 parser compatibility test, metric, 이 문서의 종료 항목을 같은 변경에서 정리한다.
