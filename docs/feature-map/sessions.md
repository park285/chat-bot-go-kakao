# 대화 세션 관리

세션 목록에서 이전 대화를 선택하거나 새 대화를 만들고 고정·해제·삭제할 수 있다.

## 하위 기능

목록·생성·명시적 불러오기, 고정·해제, 삭제와 현재 대상 초기화. PG 메타데이터와 Valkey turn·목록은 별도 저장소다.

## 사용자 경로

`!세션`, `!세션 새로`, `!세션 1`, `!세션 핀 1`, `!세션 핀해제 1`, `!세션 삭제 1`, `!리셋`. [문법](../../internal/bot/parse/subcommands.go) · [세션 명령](../../internal/bot/sessioncmd/session_catalog_commands.go) · [관리자 경로](admin.md).

## verify 스크립트로 구동

```bash
scripts/verify/chatbotgo-runtime.sh message '!세션' '세션이 없습니다'
```

새 DB·Valkey에서 빈 목록을 확인한다. 여러 조작이 필요하면 `scenario`에 서로 다른 수신 순서로 넣어 같은 인스턴스에서 처리한다.

## 함정

명시적 불러오기는 그 명령에 연결된 스레드에만 적용한다. 이후 일반 채팅의 독립 질문을 전역 활성 포인터에 합치면 안 된다. 빈 목록은 TTL·유령 인덱스 정리나 고정 충돌을 검증하지 않는다.
