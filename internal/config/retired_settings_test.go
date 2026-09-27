package config

import (
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/workercontract"
	"go.yaml.in/yaml/v3"
)

func TestLoadBotRejectsRetiredEnvByPresence(t *testing.T) {
	for _, retired := range retiredEnvSettings {
		t.Run(retired.name, func(t *testing.T) {
			setLoadTestEnv(t)
			// 빈 값도 운영 env에 키가 남았다는 뜻이므로 거절해야 한다.
			t.Setenv(retired.name, "")

			_, err := LoadBot()
			if err == nil || !strings.Contains(err.Error(), retired.name+" is retired by "+retired.retiredBy) {
				t.Fatalf("LoadBot() error = %v, want presence-based retired env rejection", err)
			}
		})
	}
}

// TestLoadBotRejectsGuardedRetiredEnvKeys는 T17 이전에 흩어져 있던 퇴역 env 가드가 값이 비어 있어도
// 키 존재만으로 기동을 거절하는지 고정한다. 이전에는 FALLBACK_CHAT_*·HANGANG_FALLBACK_URL이 빈 값을
// 통과시켰고 IRIS_WEBHOOK_REQUIRE_HMAC은 false만 거절했다.
func TestLoadBotRejectsGuardedRetiredEnvKeys(t *testing.T) {
	for _, key := range []string{
		"IRIS_WEBHOOK_REQUIRE_HMAC",
		"IMAGE_QUOTA_FAIL_OPEN",
		"FALLBACK_CHAT_MODEL",
		"FALLBACK_CHAT_PROVIDER",
		"HANGANG_FALLBACK_URL",
		"MENTION_INBOX_TARGET_USER_IDS",
		"MENTION_INBOX_TARGET_USER_IDS_FILE",
	} {
		t.Run(key, func(t *testing.T) {
			setLoadTestEnv(t)
			t.Setenv(key, "")

			if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), key+" is retired by ") {
				t.Fatalf("LoadBot() error = %v, want presence-based retired env rejection for %s", err, key)
			}
		})
	}
}

// TestLoadBotRejectsRolloutFlagAndMemoryEnvByPresence는 DEC-20260926-chatbotgo-rollout-flags-retirement로
// 삭제한 rollout flag·단일 값 env와 가드 없이 무시되던 장기기억 env가 빈 값으로도 기동을 거절하는지 고정한다.
// 이전에는 빈 값이 기본값으로 읽혀 통과했고 장기기억 env는 읽는 곳 없이 무시됐다.
func TestLoadBotRejectsRolloutFlagAndMemoryEnvByPresence(t *testing.T) {
	for _, key := range []string{
		"IMAGE_GENERATION_BACKEND",
		"IMAGE_THREAD_GRAFT_READY",
		"PLAINTEXT_RENDER_ENABLED",
		"PROMPTS_STRUCTURED_OUTPUTS",
		"LONG_TERM_MEMORY_ENABLED",
		"MEMORY_CONTEXT_LIMIT",
		"MEMORY_INDEX_LOCATION",
		"MEMORY_INDEX_MODEL",
		"MEMORY_INDEX_QUEUE_SIZE",
		"MEMORY_INDEX_RATE_BURST",
		"MEMORY_INDEX_RATE_LIMIT",
		"MEMORY_INDEX_TIMEOUT",
		"MEMORY_INDEX_WORKERS",
		"MEMORY_PRUNE_BATCH_SIZE",
		"MEMORY_PRUNE_INTERVAL",
		"MEMORY_RETENTION",
		"MEMORY_TOP_K",
	} {
		t.Run(key, func(t *testing.T) {
			setLoadTestEnv(t)
			t.Setenv(key, "")

			if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), key+" is retired by ") {
				t.Fatalf("LoadBot() error = %v, want presence-based retired env rejection for %s", err, key)
			}
		})
	}
}

// 아래 두 테스트는 재도입 방지 영구 계약이다. 저장소가 주는 env 원천(.env.example, compose environment)은
// retiredEnvSettings가 기동을 거절하는 키를 빈 값으로라도 주지 않는다. 특정 키의 퇴역 가드가 아니라 퇴역 표와
// env 원천 사이의 정합성 계약이므로 제거 조건이 없다. 표에서 항목을 지우면 그 키 검사도 함께 사라진다.

// TestEnvExampleDoesNotAssignRetiredEnvSettings는 퇴역 가드를 넣은 변경에서 같은 키를 주는 .env.example 줄을
// 함께 지웠는지 고정한다. 예시 파일을 복사한 배포가 새 가드에 바로 막히지 않게 한다.
func TestEnvExampleDoesNotAssignRetiredEnvSettings(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, retired := range retiredEnvSettings {
		if _, assigned := keys[retired.name]; assigned {
			t.Errorf(".env.example assigns retired env %s (retired by %s)", retired.name, retired.retiredBy)
		}
	}
}

// TestComposeDoesNotForwardRetiredEnvSettings는 compose가 퇴역 키를 전달하지 않는지 고정한다.
// `KEY: ${KEY:-}` 형태의 전달도 컨테이너에 빈 값 키를 만들어 존재 기준 가드에 걸리고, 배포한 bot이 기동 거절로
// 재시작을 반복하게 된다.
func TestComposeDoesNotForwardRetiredEnvSettings(t *testing.T) {
	t.Parallel()

	data, err := os.ReadFile(filepath.Join("..", "..", "deploy", "compose", "chatbotgo.yml"))
	if err != nil {
		t.Fatalf("read chatbotgo compose: %v", err)
	}

	var compose struct {
		Services map[string]struct {
			Environment map[string]string `yaml:"environment"`
		} `yaml:"services"`
	}

	if err := yaml.Unmarshal(data, &compose); err != nil {
		t.Fatalf("decode chatbotgo compose: %v", err)
	}

	// 서비스 이름이 바뀌어 검사가 빈 map을 도는 일이 없게 bot 서비스의 존재를 먼저 확인한다.
	if _, ok := compose.Services["bot-chatbotgo"]; !ok {
		t.Fatal("chatbotgo compose has no bot-chatbotgo service")
	}

	for name, service := range compose.Services {
		for _, retired := range retiredEnvSettings {
			if _, forwarded := service.Environment[retired.name]; forwarded {
				t.Errorf("compose service %s forwards retired env %s (retired by %s)", name, retired.name, retired.retiredBy)
			}
		}
	}
}

func TestLoadBotRejectsRetiredLawSimWorkerProfileSettings(t *testing.T) {
	raw, err := os.ReadFile(filepath.Join("testdata", "stack-worker-profile.json"))
	if err != nil {
		t.Fatal(err)
	}

	for _, retired := range retiredWorkerProfileSettings {
		t.Run(retired.key, func(t *testing.T) {
			setLoadTestEnv(t)

			mutated := strings.Replace(string(raw), `"ask_timeout_ms": 255000`, `"ask_timeout_ms": 255000, "`+retired.key+`": 90000`, 1)
			if mutated == string(raw) {
				t.Fatal("test profile no longer contains command.ask_timeout_ms")
			}

			path := filepath.Join(t.TempDir(), "worker-profile.json")

			// #nosec G703 -- path is rooted in the test-owned temporary directory.
			if err := os.WriteFile(path, []byte(mutated), 0o600); err != nil {
				t.Fatal(err)
			}

			t.Setenv(workercontract.ProfileFileEnv, path)

			want := "worker profile " + retired.worker + "." + retired.key + " is retired by " + lawSimRemovalDecision
			if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), want) {
				t.Fatalf("LoadBot() error = %v, want %q", err, want)
			}
		})
	}
}
