package config

import (
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"os"

	"github.com/park285/shared-go/v2/pkg/workercontract"
)

// retiredSetting은 삭제한 기능이 읽던 설정 이름이다. 값이 비어 있어도 존재하면 기동을 거절해
// 운영 env나 worker profile에 남은 키가 조용히 무시되지 않게 한다. 필드 retiredBy는 오류에 싣는 퇴역 근거로,
// 결정 레코드가 있으면 DEC ID이고 코드 변경으로만 퇴역했으면 그 변경의 리비전이다.
type retiredSetting struct {
	name      string
	retiredBy string
}

const (
	lawSimRemovalDecision = "DEC-20260926-chatbotgo-law-sim-removal"
	// 6b9b96bc3(2026-07-07)부터 Iris webhook HMAC은 항상 필수다.
	webhookHMACMandatoryRevision = "revision 6b9b96bc3"
	// 08a61af12(2026-08-18)가 quota database 오류를 허가로 바꾸던 fail-open 경로를 제거했다.
	imageQuotaFailOpenRemovalRevision = "revision 08a61af12"
	// 0efded6e0(2026-08-14)이 두 번째 chat 모델과 한강 대체 API를 제거했다.
	secondarySourceRemovalRevision = "revision 0efded6e0"
	// 92c2a7f76(2026-07-21)이 mention inbox 대상 allowlist를 방·사용자 opt-out 정책으로 바꾸고 두 키의 존재 기준
	// 거절을 넣었다. 이후 1c64dc130·143ff9749는 같은 가드의 위치와 문구만 바꿨다.
	mentionInboxAllowlistRemovalRevision = "revision 92c2a7f76"
	// 143ff9749(2026-08-29)가 images_api 생성 backend를 기동 거절로 막은 뒤 IMAGE_API_* 설정은 거절 판정에만 읽혔다.
	imagesAPIBackendRejectionRevision = "revision 143ff9749"
	// 효과 없는 SESSION_MAX_TURNS와 admin runtime sessionMaxTurns 퇴역 결정(iris-stack 메타 카탈로그).
	sessionMaxTurnsRetirementDecision = "DEC-20260927-stack-chatbotgo-session-max-turns-retirement"
	// 운영 값으로 rollout flag를 고정하고 단일 값 env와 퇴역 장기기억 env를 가드로 막는 결정.
	rolloutFlagsRetirementDecision = "DEC-20260926-chatbotgo-rollout-flags-retirement"
)

// retiredEnvSettings는 존재 기준 퇴역 env 가드의 통합 표다. 모든 항목은 os.LookupEnv로 키 존재만 판정한다.
// 제거 조건의 운영 env는 kt032의 /etc/stack-secrets/chatbotgo/bot.env·common.env와 stack-secrets master이며,
// 확인은 chatbotgo-ops가 키 존재만 본다(값 출력 금지).
//
// 법률·시뮬레이션 기능 삭제 묶음:
//   - 도입 리비전: stack-audit T06(PLN-20260926-stack-audit-refactoring).
//   - 제거 조건: 운영 bot.env·common.env와 stack-secrets master에서 아래 키가 0건이고, 운영 컨테이너 env에도
//     0건임을 chatbotgo-ops가 확인한다.
//   - 재검토: 2026-12-31.
//
// IRIS_WEBHOOK_REQUIRE_HMAC:
//   - 도입 리비전: false 값 거절은 6b9b96bc3, 필드 삭제와 존재 기준 판정은 stack-audit 2026-09-26(T17, C8).
//   - 배포 선행: T18(2026-09-26)에서 운영 bot.env에 키가 남아 있음을 확인했다. chatbotgo-ops가 키를 지운 뒤에만
//     이 가드를 배포한다.
//   - 제거 조건: 운영 bot.env·common.env·stack-secrets master와 운영 컨테이너 env에서 키가 0건이다.
//   - 재검토: 2026-12-31.
//
// IMAGE_QUOTA_FAIL_OPEN, FALLBACK_CHAT_MODEL, FALLBACK_CHAT_PROVIDER, HANGANG_FALLBACK_URL,
// MENTION_INBOX_TARGET_USER_IDS, MENTION_INBOX_TARGET_USER_IDS_FILE:
//   - 도입 리비전: IMAGE_QUOTA_FAIL_OPEN 08a61af12, FALLBACK_CHAT_*·HANGANG_FALLBACK_URL 0efded6e0(당시 빈 값은
//     통과), MENTION_INBOX_TARGET_USER_IDS* 92c2a7f76. 이 표로 통합해 존재 기준으로 통일한 것은
//     stack-audit 2026-09-26(T17).
//   - 제거 조건: 운영 bot.env·common.env·stack-secrets master와 운영 컨테이너 env에서 키가 0건이다.
//     T18(2026-09-26)은 kt032에 render된 bot.env·common.env에서만 0건을 확인했다. stack-secrets master와
//     운영 컨테이너 env의 0건은 아직 확인하지 않았으며, 가드를 지우기 전에 chatbotgo-ops가 키 존재만으로
//     확인한다. master에 키가 남아 있으면 다음 render에서 bot.env로 되살아나므로 이 확인을 건너뛰지 않는다.
//   - 삭제 리비전: 이 통합 표를 처음 배포한 release의 다음 release(T18이 정한 한 release 유예)이고, 위
//     master·컨테이너 env 확인이 선행 조건이다. 재검토: 2026-12-31.
//
// IMAGE_API_GROUNDING_MODEL, IMAGE_API_MODEL:
//   - 도입 리비전: images_api backend 거절은 143ff9749, 생산 호출자가 없던 ImagesAPIClient·Config 필드 삭제와
//     존재 기준 판정은 stack-audit T11(PLN-20260926-stack-audit-refactoring, cbgk-images-api-backend-dead).
//   - 배포 선행: T18(2026-09-26)은 이 두 키를 확인하지 않았다. chatbotgo-ops가 운영 bot.env·common.env·
//     stack-secrets master에서 키를 지우고 0건을 확인한 뒤에만 이 가드를 배포한다.
//   - 제거 조건: 운영 bot.env·common.env·stack-secrets master와 운영 컨테이너 env에서 키가 0건이다.
//   - 재검토: 2026-12-31.
//
// SESSION_MAX_TURNS:
//   - 도입 리비전: stack-audit T11(PLN-20260926-stack-audit-refactoring). 유일한 소비자였던 시뮬레이션 세션
//     store는 T06(DEC-20260926-chatbotgo-law-sim-removal)에서 삭제됐고, 이 변경이 로드·검증·compose 전달과
//     admin runtime sessionMaxTurns·Kakao admin chat 표시를 함께 지웠다.
//   - 배포 선행: iris-console이 sessionMaxTurns를 읽지 않는 버전을 먼저 배포하고, chatbotgo-ops가 운영
//     bot.env·common.env·stack-secrets master에서 키를 지우고 0건을 확인한 뒤에만 이 가드를 배포한다.
//   - 제거 조건: 운영 bot.env·common.env·stack-secrets master와 운영 컨테이너 env에서 키가 0건이다.
//   - 재검토: 2026-12-31.
//
// IMAGE_GENERATION_BACKEND, IMAGE_THREAD_GRAFT_READY, PLAINTEXT_RENDER_ENABLED, PROMPTS_STRUCTURED_OUTPUTS:
//   - 도입 리비전: stack-audit T19(PLN-20260926-stack-audit-refactoring, DEC-20260926-chatbotgo-rollout-flags-retirement).
//     IMAGE_GENERATION_BACKEND는 유효 값이 responses 하나뿐이었다(images_api 값 거절은 143ff9749). 나머지 세 flag는
//     T18(2026-09-26)이 확인한 운영 값(graft 준비됨, 평문 렌더, structured output)으로 고정하고 다른 분기를 지웠다.
//   - 배포 선행: T18에서 운영 bot.env에 IMAGE_GENERATION_BACKEND·IMAGE_THREAD_GRAFT_READY·PLAINTEXT_RENDER_ENABLED가
//     남아 있음을 확인했다(PROMPTS_STRUCTURED_OUTPUTS는 미설정). chatbotgo-ops가 bot.env·common.env·stack-secrets
//     master에서 네 키를 지우고 0건을 확인한 뒤에만 이 가드를 배포한다.
//   - 제거 조건: 운영 bot.env·common.env·stack-secrets master와 운영 컨테이너 env에서 키가 0건이다.
//   - 재검토: 2026-12-31.
//
// LONG_TERM_MEMORY_ENABLED, MEMORY_*:
//   - 도입 리비전: 장기기억 구현 제거는 df63252ee(2026-07-22)이고 그 뒤로 이 키들은 가드 없이 무시됐다. 존재 기준
//     판정은 stack-audit T19(DEC-20260926-chatbotgo-rollout-flags-retirement (4)). 목록은 df63252ee 직전 config
//     로더가 읽던 장기기억 env 이름 전부다.
//   - 배포 선행: T18(2026-09-26)은 kt032에 render된 bot.env·common.env에서만 0건을 확인했다. chatbotgo-ops가
//     stack-secrets master와 운영 컨테이너 env에서도 0건을 확인한 뒤 이 가드를 배포한다.
//   - 제거 조건: 운영 bot.env·common.env·stack-secrets master와 운영 컨테이너 env에서 키가 0건이다.
//   - 재검토: 2026-12-31.
var retiredEnvSettings = []retiredSetting{
	{name: "LAW_BOT_BEOPMANG_URL", retiredBy: lawSimRemovalDecision},
	{name: "LAW_BOT_MAX_ARTICLES", retiredBy: lawSimRemovalDecision},
	{name: "LAW_BOT_MAX_CASES", retiredBy: lawSimRemovalDecision},
	{name: "LAW_INDEX_DIR", retiredBy: lawSimRemovalDecision},
	{name: "LAW_KEYWORD_EXTRACTION_TIMEOUT", retiredBy: lawSimRemovalDecision},
	{name: "IRIS_WEBHOOK_REQUIRE_HMAC", retiredBy: webhookHMACMandatoryRevision},
	{name: "IMAGE_QUOTA_FAIL_OPEN", retiredBy: imageQuotaFailOpenRemovalRevision},
	{name: "FALLBACK_CHAT_MODEL", retiredBy: secondarySourceRemovalRevision},
	{name: "FALLBACK_CHAT_PROVIDER", retiredBy: secondarySourceRemovalRevision},
	{name: "HANGANG_FALLBACK_URL", retiredBy: secondarySourceRemovalRevision},
	{name: "MENTION_INBOX_TARGET_USER_IDS", retiredBy: mentionInboxAllowlistRemovalRevision},
	{name: "MENTION_INBOX_TARGET_USER_IDS_FILE", retiredBy: mentionInboxAllowlistRemovalRevision},
	{name: "IMAGE_API_GROUNDING_MODEL", retiredBy: imagesAPIBackendRejectionRevision},
	{name: "IMAGE_API_MODEL", retiredBy: imagesAPIBackendRejectionRevision},
	{name: "SESSION_MAX_TURNS", retiredBy: sessionMaxTurnsRetirementDecision},
	{name: "IMAGE_GENERATION_BACKEND", retiredBy: rolloutFlagsRetirementDecision},
	{name: "IMAGE_THREAD_GRAFT_READY", retiredBy: rolloutFlagsRetirementDecision},
	{name: "PLAINTEXT_RENDER_ENABLED", retiredBy: rolloutFlagsRetirementDecision},
	{name: "PROMPTS_STRUCTURED_OUTPUTS", retiredBy: rolloutFlagsRetirementDecision},
	{name: "LONG_TERM_MEMORY_ENABLED", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_CONTEXT_LIMIT", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_INDEX_LOCATION", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_INDEX_MODEL", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_INDEX_QUEUE_SIZE", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_INDEX_RATE_BURST", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_INDEX_RATE_LIMIT", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_INDEX_TIMEOUT", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_INDEX_WORKERS", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_PRUNE_BATCH_SIZE", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_PRUNE_INTERVAL", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_RETENTION", retiredBy: rolloutFlagsRetirementDecision},
	{name: "MEMORY_TOP_K", retiredBy: rolloutFlagsRetirementDecision},
}

// retiredWorkerSetting은 worker profile의 service-owned settings에서 삭제한 키다.
type retiredWorkerSetting struct {
	worker    string
	key       string
	retiredBy string
}

// retiredWorkerProfileSettings는 존재 기준 퇴역 worker profile 설정 가드의 통합 표다.
//
// 법률·시뮬레이션 기능 삭제 묶음:
//   - 도입 리비전: stack-audit T06(PLN-20260926-stack-audit-refactoring).
//   - 제거 조건: stack-secrets master와 kt032 운영 STACK_WORKER_PROFILE_FILE의 command settings에서
//     아래 키가 0건임을 chatbotgo-ops가 확인한다.
//   - 재검토: 2026-12-31.
var retiredWorkerProfileSettings = []retiredWorkerSetting{
	{worker: commandWorkerID, key: "law_timeout_ms", retiredBy: lawSimRemovalDecision},
	{worker: commandWorkerID, key: "sim_timeout_ms", retiredBy: lawSimRemovalDecision},
}

func rejectRetiredEnvSettings() error {
	var problems []error

	for _, retired := range retiredEnvSettings {
		if _, present := os.LookupEnv(retired.name); present {
			problems = append(problems, fmt.Errorf("%s is retired by %s; remove it from the environment", retired.name, retired.retiredBy))
		}
	}

	return errors.Join(problems...)
}

// rejectRetiredWorkerProfileSettings는 strict settings decode보다 먼저 실행해 퇴역 키를 결정 ID와 함께 보고한다.
func rejectRetiredWorkerProfileSettings(loaded workercontract.LoadedProfile) error {
	var problems []error

	for _, retired := range retiredWorkerProfileSettings {
		worker, exists := loaded.Profile.Workers[retired.worker]
		if !exists {
			continue
		}

		var fields map[string]jsontext.Value

		if err := jsonv2.Unmarshal(worker.Settings, &fields); err != nil {
			return fmt.Errorf("decode %s settings keys: %w", retired.worker, err)
		}

		if _, present := fields[retired.key]; present {
			problems = append(problems, fmt.Errorf("worker profile %s.%s is retired by %s; remove it from the profile", retired.worker, retired.key, retired.retiredBy))
		}
	}

	return errors.Join(problems...)
}
