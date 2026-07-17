# 수동 통합 스모크 실행 계약

이 저장소에는 운영 대상 또는 외부 provider를 접촉할 수 있어 기본 테스트와 자동 CI에서 의도적으로 제외한 스모크가 있습니다. 두 테스트는 자동화 누락이 아니라 **명시적 수동 전용 경로**이며, 실행자는 대상과 비용·비밀정보 사용을 확인한 뒤 실행해야 합니다.

## 공통 실행기

저장소 루트에서 다음 runner를 사용합니다.

```bash
bash scripts/ci/manual-smokes.sh <live-e2e|llm-role>
```

runner는 `GOWORK=off`를 강제하고 정확한 테스트 하나만 선택합니다. 일반 `go test ./...` 또는 pre-push gate는 아래 live smoke를 자동 실행하지 않습니다.

## `live-e2e`

웹훅 수신, Iris reply stub, session store, admin cross-room reset 경로를 통합 태그로 검증합니다.

```bash
VALKEY_URL=redis://127.0.0.1:6379/0 \
  bash scripts/ci/manual-smokes.sh live-e2e
```

계약:

- runner가 `CHATBOT_LIVE_E2E=1`을 설정합니다.
- `VALKEY_URL`이 없으면 테스트가 `redis://127.0.0.1:6379/0`을 사용합니다.
- 테스트 내부의 Iris endpoint는 `httptest` stub이며 실제 Iris 서버를 호출하지 않습니다.
- Valkey는 테스트 전용 인스턴스를 사용해야 합니다. 공유 운영 DB를 지정하지 않습니다.
- 대상 테스트는 `TestLiveIntegrationWebhookAndAdminCrossRoomFlow` 하나입니다.

## `llm-role`

실제 CLIProxy/OpenAI Responses 호환 endpoint에 요청을 보내 system/developer/user 권한 계층이 고정 출력 계약을 유지하는지 확인합니다.

```bash
CLIPROXY_BASE_URL=https://example.invalid/v1 \
CLIPROXY_API_KEY_FILE=/run/secrets/cliproxy_api_key \
LLM_ROLE_SMOKE_MODEL=<model> \
  bash scripts/ci/manual-smokes.sh llm-role
```

필수 설정:

- `CLIPROXY_BASE_URL`
- `CLIPROXY_API_KEY` 또는 `CLIPROXY_API_KEY_FILE`
- `LLM_ROLE_SMOKE_MODEL`

선택 설정:

- `CLIPROXY_REASONING_EFFORT`
- `CLIPROXY_TIMEOUT` — 기본 1분

계약:

- runner가 `RUN_LLM_ROLE_SMOKE=true`를 설정합니다.
- 실제 외부 provider를 호출하므로 네트워크 사용, 과금, rate limit이 발생할 수 있습니다.
- 비밀값을 명령행 인자나 로그에 출력하지 않습니다. 가능하면 secret file을 사용합니다.
- 성공 조건은 응답 본문이 정확히 `ROLE_LAYER_OK`인 것입니다.
- 대상 테스트는 `TestInstructionProfileIntegration` 하나입니다.

## 자동화 경계

`live-e2e`를 주기 실행에 편입하려면 전용 disposable Valkey 제공 방식이 먼저 고정돼야 합니다. `llm-role`을 자동화하려면 repository secret, 허용 provider, 비용 상한, 실행 주기와 실패 대응 정책에 대한 별도 승인이 필요합니다. 승인 전에는 두 경로를 scheduled 또는 PR workflow에 배선하지 않습니다.
