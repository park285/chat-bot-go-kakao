# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

## r1.0.23 - 2026-12-03

- **`!팩콘` 응답을 방 루트로 전송:** `handleEmoticonCommand`가 이식된 `ThreadID`나 기존 쓰레드 문맥을 복사본에서 제거한 뒤 이미지와 안내 텍스트(목록·카테고리·미등록 키·레이트 리미트·오류)를 전송하도록 변경하고, `!팩콘` 명령의 불필요한 쓰레드 응답 설정 조회를 건너뛰도록 했습니다. 호출자의 원본 `MessageContext`는 변경하지 않습니다. Fallback delta: none.
- **이모티콘 이미지 불투명도 검사 nil 방어:** `internal/bot/emoticon/optimize.go`의 `isOpaqueImage` 픽셀 순회 경로에서 `img.At(x, y)`가 `nil`을 반환할 때 역참조하지 않도록 가드를 추가했습니다. Fallback delta: none.

## r1.0.22 - 2026-12-03

- **`!팩콘` 이모티콘 명령 이전 및 이미지 캐시 최적화:** `hololive-bot`에 있던 런타임 이모티콘 스토어(`DefaultBaseDir=/app/state/emoticons`, `EMOTICON_DIR`로 변경 가능)와 `!팩콘` 명령, 인당 1분 2장 슬라이딩 윈도우 레이트 리미트를 `chat-bot-go-kakao`로 이전했습니다. 32 MiB 상한의 인메모리 LRU 이미지 캐시(singleflight·팩 리로드 무효화), 불투명 PNG→JPEG(Q88) 자동 용량 최적화, 기동 시 백그라운드 워밍업(`WarmPack`)을 더했고 `!팩콘 목록`·`도움`·카테고리·오류 안내 문구를 다듬었습니다. Fallback delta: none.
- **주석 금지 검사와 formal 게이트 정본 동기화:** ast-grep에 `no-hidden-comments-kotlin` 규칙을 더했습니다. Kotlin 파서가 구문 노드로 만들지 않는 블록 주석과 KDoc(앞에 다른 코드가 있을 때 `enum`·`annotation`·`expect`·`actual`·`external`·`abstract`로 시작하는 선언 바로 앞)도 이제 검사에 걸리며, 여러 줄 문자열 안의 `/*`는 걸리지 않습니다. `scripts/ci/verify-tools.sh formal`은 `verification/tla/<Model>/`의 `<Model>.cfg`만이 아니라 그 폴더의 모든 `.cfg`로 TLC를 실행합니다. `AGENTS.md`와 `README.md`에 `fast-gate`가 PR이 아니라 수동 실행으로 돈다는 점을 반영하고, 추적하지 않는 `CLAUDE.md`가 `@AGENTS.md`를 import해야 하는 이유를 적었습니다.
- **형식 검증:** 이미지 생성 할당량과 공급자 호출 1회를 검사하는 TLA+ 모델 `DrawQuota`, 그리고 웹훅 inbox의 lease 회수·재시도·수동 검토 정산이 이전 실행의 늦은 결과에 덮이지 않는지 검사하는 `WebhookInboxRecovery`를 더했습니다. `WebhookInbox`의 범위 밖 설명은 새 모델을 가리킵니다.

## r1.0.21 - 2026-12-01

- **`/ready/runtime` 확인 명령:** 운영 호스트의 curl은 HTTP/3를 지원하지 않고 컨테이너의 healthcheck는 관리자 header를 보낼 수 없어, 런북의 인증된 `/ready/runtime` 확인을 실행할 수 없었습니다. `chat-bot probe-ready-runtime`이 컨테이너 안에서 봇 설정으로 이 요청을 보내고 HTTP 상태·의존성·worker profile만 출력합니다. 관리자 ID와 토큰은 출력하지 않습니다. 시험용 localhost 인증서 helper는 `internal/testsupport/testutil`로 옮겨 `internal/app` 시험과 함께 씁니다. Fallback delta: none.
