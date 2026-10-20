# Gemini 암묵적 캐시 최적화 인계

2026-10-20 세션의 작업을 다음 세션이 이어 가기 위한 기록이다. 조사 근거와 측정값은
[조사 기록](../current/reviews/2026-10-20-gemini-implicit-cache.md)이 소유한다.

## 목표

운영 `CHAT_PROVIDER=gemini`(Gemini API 직접 호출, `gemini-4-argon`)에서 암묵적 캐시가 적중하도록 한다.
조사 결과 원인은 Gemini API를 `v1`으로 호출한 것이었고, `v1beta`에서는 적중한다.

## 변경

이 문서를 포함한 커밋이 아래 변경을 담는다. 기준은 `main` `4676606be`이고, 작업 시점의 운영 배포 revision과 같다.

- `internal/vertexai/client.go`: `apiVersion`을 `vertexAPIVersion = "v1"`과
  `geminiAPIVersion = "v1beta"`로 나눴다. `NewGeminiAPIClient`만 `v1beta`를 쓴다.
- `internal/vertexai/gemini_api_test.go`: fixture가 `geminiAPIVersion`을 쓴다.
- `README.md`, `CHANGELOG.md`(미출시): Gemini API 호출 버전과 조사 기록 링크.
- `docs/current/reviews/2026-10-20-gemini-implicit-cache.md`: 조사 기록.

## 수행한 검증

모두 마지막 코드 수정 뒤의 결과다.

- `GOWORK=off go build ./...`, `GOWORK=off go vet -tags=integration ./internal/vertexai`
- `GOWORK=off go test -count=1 ./internal/vertexai ./internal/app ./internal/config` 통과
- `GOWORK=off CHATBOTGO_HOOK_LINT_MODE=full uv run --offline --no-sync bash scripts/pre-commit-go-checks.sh`
  exit 0, lint `0 issues`
- `TestGeminiAPILiveSmoke`(`gemini-live`와 같은 테스트, 과금) kt032에서 `v1beta`로 통과(104.8초).
  하위 테스트: 스트리밍·countTokens, 필수 검색+구조화 출력(검색 4회, 출처 3개), 이미지, YouTube 영상, memoryv2 patch.
- 운영 경로 캐시 비교(과금, 아래 부록 테스트): 약 15k tokens thread에 질문 5개
  - `v1beta`: 2~5번째 호출 모두 적중(12,885~13,070 tokens, 입력의 약 86%)
  - `v1`: 모두 0
- `git diff --check` 통과

## 배포 기록

- 2026-10-20 01:15 KST(16:15 UTC) kt032에 `be6635291`(VERSION 8.0.0, 미출시 구간)을 `chatbotgo-ops`
  deployment 절차로 배포했다. 직전 운영 revision은 `4676606be`였고 그 사이 다른 커밋은 없었다.
- 이미지 `chat-bot-go-kakao-chatbotgo-bot:release-be6635291de1-r1`(revision·version·created 라벨,
  `genai v1.73.0`, `-pgo=default.pgo` 확인). 롤백 이미지는 `release-4676606be971-r1`이다.
- redeploy helper: schema migration 완료(변경 없음), container healthy, H3 `/health` ok,
  build metadata·provenance 확인. 별도 확인: `/health`·`/ready` 정상, 재시작 0,
  `CHAT_PROVIDER=gemini`·`CHAT_MODEL=gemini-4-argon`·`GEMINI_THINKING_LEVEL=low`·`WEB_SEARCH_MODE=native` 유지,
  배포 뒤 10분 로그의 ERROR·WARN 0건.

- 2026-10-20 01:49 KST(16:49 UTC) `f6c848127`(Argon 단가)을 같은 절차로 배포했다. 이미지
  `release-f6c8481271f8-r1`, 롤백 이미지 `release-be6635291de1-r1`. helper 성공, `/health`·`/ready` 정상,
  재시작 0, provider·model 유지, 배포 뒤 5분 로그 ERROR·WARN 0건.

## 남은 작업

1. **배포 뒤 확인**: `stack-platform-ops` PostgreSQL 읽기 전용 절차로 조사 기록의 "운영 확인 쿼리"를 실행한다.
   2026-10-19 16:15 UTC 이후 `provider='gemini_api'`, `model='gemini-4-argon'`, 입력 6,144 이상인 같은
   thread의 후속 요청에서 `cached_input_tokens > 0`이 보이면 성공이다. 대부분의 요청은 2.6k tokens 안팎이라
   캐시 대상이 아니므로, 적중 건수가 아니라 대형 요청의 적중 여부로 판단한다. 자연 트래픽이 필요하므로
   대형 요청이 쌓인 뒤 확인한다. 2026-10-20 01:50 KST 기준 배포 이후 운영 Argon 요청은 0건이었다.
2. **비용 확인**: 같은 시점 이후 `gemini_api` Argon 행의 `price_version`이 `gemini-standard-2026-10-20`이고
   `estimated_cost_nanousd`가 채워지는지 본다. 2026-12-01 00:00 UTC 이후 행은 `gemini-standard-2026-12-01`이어야 한다.

## 완료한 후속

- **Argon 단가**(`f6c848127`): 조사 기록 최적화 6.
- **영상 입력 캐시**: YouTube 영상은 반복 요청도 캐시되지 않았다(조사 기록 "영상 입력"). 코드 변경 없음.
- **운영형 대화 확인**: 7턴 대화의 6·7번째 요청이 입력의 56~58%를 캐시에서 읽었다(조사 기록 최적화 3).
- **긴 문서·기록 guard 수정(로컬):** shared-go의 서식 경계 수 차단을 순차 검사로 대체했다. 독립 Base64 구간은 국소 디코딩하고 구간 사이의 조합은 분기별 필수 리터럴 상태로 검사해 전역 후보·스캔 소진에 의한 오탐을 줄였다. 실제 문서 두 개·2,500자 답변·후속 질문과 코드형 기록 5종 각각 300행에서 기록 보존 및 세션·합본의 완전 검사를 로컬 Composer로 확인했다. 엔진은 `promptguard-engine-v3.2.5`이며 근거와 유지하는 거부 조건은 조사 기록 최적화 5에 있다. shared-go v2.15.0 릴리스와 소비자 pin 갱신은 2026-10-20에 했고 배포는 하지 않았다.

## 후속 후보 (이번 범위 밖)

- **thread 두 번째 요청:** 첫 요청의 contents가 시각 메시지로 시작해 두 번째 요청이 빗나갈 수 있다(조사 기록 해석).
  순서 변경은 thread당 한 요청만 영향을 받고 답변 품질 확인이 필요해 보류했다.

## 재현 방법

인증은 kt032에만 있다. 로컬에서 테스트 바이너리를 빌드하고 kt032 임시 디렉터리에서 실행한 뒤 지운다.
인증 값은 원격 셸 안에서만 읽고 출력하지 않는다.

1. 부록의 테스트를 scratch 경로에 저장하고 overlay로 빌드한다(저장소에는 파일을 추가하지 않는다).

   ```bash
   printf '{"Replace":{"%s":"%s"}}' "$PWD/internal/vertexai/zz_cache_probe_integration_test.go" "$SCRATCH/cache_probe_integration_test.go" > "$SCRATCH/overlay.json"
   GOWORK=off CGO_ENABLED=0 go test -c -tags=integration -overlay "$SCRATCH/overlay.json" -o "$SCRATCH/vertexai.test" ./internal/vertexai
   ```

2. kt032에 `mktemp -d`로 디렉터리를 만들고 `configs/`를 `$D/configs`로, 바이너리를 `$D/internal/vertexai/`로 복사한다.
   테스트는 `../../configs`를 읽는다.
3. 원격에서 실행한다. `GEMINI_API_KEY_FILE`은 bot 컨테이너 env 값(`/run/chatbotgo/...`)을
   호스트 경로(`/etc/stack-secrets/chatbotgo/...`)로 바꿔 쓴다.

   ```bash
   cd "$D/internal/vertexai"
   sudo env RUN_GEMINI_CACHE_PROBE=true CHAT_MODEL=gemini-4-argon GEMINI_API_KEY_FILE="$keyfile" \
     ./vertexai.test -test.run '^TestGeminiAPIProductionCacheProbe$' -test.v -test.count=1 -test.timeout 20m
   ```

   기능 smoke는 같은 바이너리에 `RUN_GEMINI_LIVE_SMOKE=true`와 `-test.run '^TestGeminiAPILiveSmoke$'`를 준다.
4. `trap 'rm -rf "$D"' EXIT`로 정리하고 디렉터리가 남지 않았는지 확인한다.

호출 비용은 smoke 1회와 캐시 비교 1회를 합쳐 1달러 안팎이다(단가 기준 추정).

## 부록: 운영 경로 캐시 비교 테스트

```go
//go:build integration

package vertexai

import (
	jsonv2 "encoding/json/v2"
	"fmt"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/llmlive"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// 운영 Gemini API client와 composer로 6,144 tokens 이상 thread를 이어 붙이며 암묵적 캐시 적중을 기록한다.
func TestGeminiAPIProductionCacheProbe(t *testing.T) {
	if !llmlive.Enabled("RUN_GEMINI_CACHE_PROBE") {
		t.Skip("set RUN_GEMINI_CACHE_PROBE=true")
	}

	apiKey, err := envutil.StringOrSecretFile("GEMINI_API_KEY", "")
	if err != nil || apiKey == "" {
		t.Fatalf("GEMINI_API_KEY_FILE is required (load error %v)", err)
	}

	prompts, err := prompt.NewStoreFromPath(filepath.Join("../..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatal(err)
	}
	templates, err := prompt.NewUserTemplateStore(filepath.Join("../..", "configs", "user_templates"))
	if err != nil {
		t.Fatal(err)
	}
	guard, err := promptguard.NewGuard(promptguard.Config{Enabled: true, UseEmbeddedDefaults: true, CacheMaxSize: 100, CacheTTL: time.Hour}, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatal(err)
	}
	raw, err := os.ReadFile(filepath.Join("../..", "configs", "schemas", "bot.json"))
	if err != nil {
		t.Fatal(err)
	}
	var schema map[string]any
	if err := jsonv2.Unmarshal(raw, &schema); err != nil {
		t.Fatal(err)
	}
	composer := promptcomposer.NewStructuredComposer(prompts, templates, guard, slog.New(slog.DiscardHandler))

	for _, version := range []string{geminiAPIVersion, "v1"} {
		t.Run(version, func(t *testing.T) { productionCacheThread(t, apiKey, version, composer, schema) })
	}
}

// productionCacheThread는 운영 NewGeminiAPIClient와 같은 필드로 지정한 API 버전의 client를 만들고 한 thread를 이어 간다.
func productionCacheThread(t *testing.T, apiKey, version string, composer *promptcomposer.Composer, schema map[string]any) {
	sdk, err := genai.NewClient(t.Context(), &genai.ClientConfig{
		Backend: genai.BackendGeminiAPI, APIKey: apiKey,
		HTTPOptions: genai.HTTPOptions{BaseURL: geminiAPIBaseURL, APIVersion: version},
	})
	if err != nil {
		t.Fatal(err)
	}
	client := newClient(sdk.Models, liveModel(t), 1)
	client.provider = providerGemini
	client.thinkingLevel = genai.ThinkingLevelLow
	client.countContentsOnly = true
	client.observeSearchToolCalls = true

	var notes strings.Builder
	fmt.Fprintf(&notes, "%s 회의(%s)에서 정리한 팀별 메모를 기억해 줘.\n", time.Now().Format("1월 2일 15시 4분 5초"), version)
	teams := []string{"기획", "디자인", "백엔드", "프론트엔드", "인프라", "데이터", "보안", "고객지원", "마케팅", "운영"}
	tasks := []string{"일정 조정", "문서 정리", "회고 준비", "예산 검토", "채용 면접", "교육 자료", "품질 점검", "고객 인터뷰"}
	for i := range 450 {
		fmt.Fprintf(&notes, "%d번째 메모: %s 팀은 이번 주에 %s을 맡았고 금요일 오후에 결과를 공유하기로 했다.\n", i+1, teams[i%len(teams)], tasks[(i*3)%len(tasks)])
	}
	sess := session.Session{Turns: []session.Turn{
		{Role: "user", Content: notes.String()},
		{Role: "assistant", Content: "메모를 확인했습니다."},
	}}

	questions := []string{"17번째 메모에서 어느 팀이 무엇을 맡았어?", "142번째 메모는?", "281번째 메모는?", "333번째 메모는?", "404번째 메모는?"}
	for i, question := range questions {
		if i > 0 {
			time.Sleep(5 * time.Second)
		}
		messages, err := composer.Compose(sess, question)
		if err != nil {
			t.Fatal(err)
		}
		result, err := client.Complete(t.Context(), &cliproxy.CompletionRequest{
			Messages: messages, AllowWebSearch: true, DisableRetries: true,
			ResponseFormat: &cliproxy.ResponseFormat{Name: "bot_response", Strict: true, Schema: schema},
		})
		if err != nil {
			t.Fatalf("call %d: %v", i+1, err)
		}
		if i == 0 && result.Usage.InputTokens < 6144 {
			t.Fatalf("notes turn was not sent: input=%d", result.Usage.InputTokens)
		}
		t.Logf("GEMINI_CACHE version=%s call=%d input=%d cached=%d searches=%d", version, i+1, result.Usage.InputTokens, result.Usage.CachedInput, result.WebSearchCalls)
		sess.Turns = append(sess.Turns, session.Turn{Role: "user", Content: question}, session.Turn{Role: "assistant", Content: result.Text})
	}
}
```
