package config

import (
	"math"
	"strings"
	"testing"
)

// 정수·불리언·실수·duration env는 파싱할 수 없는 값을 기본값으로 대체하지 않고 기동을 거절해야 한다.
// 키 목록은 load_*.go가 strict envutil 파서로 읽는 설정 전부다.
func TestLoadRejectsUnparsableTypedEnvValues(t *testing.T) {
	invalidByKind := []struct {
		kind  string
		value string
		keys  []string
	}{
		{kind: "int", value: "12abc", keys: []string{
			"SERVER_PORT", "LOG_MAX_SIZE_MB", "LOG_MAX_BACKUPS", "LOG_MAX_AGE_DAYS",
			"ADMIN_RATE_LIMIT", "ADMIN_AUDIT_MAX_ENTRIES", "GUARD_CACHE_SIZE", "GUARD_ESCALATION_THRESHOLD",
			"WEB_SEARCH_ANTHROPIC_MAX_USES", "AI_USAGE_RETENTION_DAYS",
			"IRIS_MAX_IDLE_CONNS", "IRIS_MAX_IDLE_CONNS_PER_HOST", "IMAGE_QUOTA_DAILY",
			"CLIPROXY_MAX_IDLE_CONNS", "CLIPROXY_MAX_IDLE_CONNS_PER_HOST",
			"CLIPROXY_BREAKER_FAILURE_COUNT", "CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS",
			"SESSION_MAX_COUNT", "SESSION_MAX_PINNED", "SESSION_MAX_LIST_SIZE",
			"DATABASE_MAX_OPEN_CONNS", "DATABASE_QUOTA_MAX_OPEN_CONNS",
		}},
		{kind: "bool", value: "maybe", keys: []string{
			"LOG_COMPRESS", "OTEL_EXPORTER_OTLP_INSECURE", "METRICS_ENABLED", "METRICS_PUBLIC_ENABLED",
			"CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK", "CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK", "READY_RUNTIME_PUBLIC",
			"ADMIN_ENABLED", "VALKEY_DISABLE_CACHE", "GUARD_ENABLED", "GUARD_ESCALATION_ENABLED", "TOSSINVEST_ENABLED",
			"CHATBOTGO_H3_REQUIRE_WEBHOOK", "IMAGE_GENERATION_ENABLED",
			"IMAGE_QUOTA_DISABLED", "CLIPROXY_BREAKER_ENABLED",
		}},
		{kind: "float", value: "ten-percent", keys: []string{"OTEL_TRACE_SAMPLE_RATIO"}},
		// Go duration 단위가 아닌 접미사는 time.ParseDuration이 거부하는 흔한 설정 실수다.
		{kind: "duration", value: "30sec", keys: []string{
			"READY_CACHE_TTL", "READY_TIMEOUT", "ADMIN_RATE_WINDOW", "ADMIN_AUDIT_RETENTION",
			"GUARD_CACHE_TTL", "GUARD_ESCALATION_WINDOW", "GUARD_ESCALATION_BASE_MUTE", "GUARD_ESCALATION_MAX_MUTE",
			"HTTP_READ_HEADER_TIMEOUT", "HTTP_READ_TIMEOUT", "HTTP_WRITE_TIMEOUT", "HTTP_IDLE_TIMEOUT",
			"HTTP_SHUTDOWN_TIMEOUT", "WEB_SEARCH_GROUNDING_TIMEOUT", "QUESTION_STATUS_LOOKUP_TIMEOUT",
			"AI_USAGE_WRITE_TIMEOUT", "AI_USAGE_PRUNE_TIMEOUT", "IMAGE_GENERATION_GROUNDING_TIMEOUT",
			"IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT", "CLIPROXY_BREAKER_INTERVAL",
			"CLIPROXY_BREAKER_OPEN_TIMEOUT", "SESSION_TTL", "SESSION_INDEX_PRUNE_INTERVAL", "HANGANG_API_TIMEOUT",
			"IRIS_IDLE_CONN_TIMEOUT", "IMAGE_VISION_TIMEOUT", "IMAGE_VISION_MIN_BUDGET", "CLIPROXY_DIAL_TIMEOUT",
			"CLIPROXY_RESPONSE_HEADER_TIMEOUT", "CLIPROXY_IDLE_CONN_TIMEOUT", "CLIPROXY_STREAM_TIMEOUT",
			"STREAM_NOTIFY_FIRST_DELAY", "STREAM_NOTIFY_SECOND_DELAY",
			"DATABASE_CONN_MAX_LIFETIME", "DATABASE_CONN_MAX_IDLE_TIME",
		}},
	}

	for _, group := range invalidByKind {
		for _, key := range group.keys {
			t.Run(group.kind+"/"+key, func(t *testing.T) {
				setLoadTestEnv(t)
				t.Setenv(key, group.value)

				_, err := Load()
				assertErrorContainsAll(t, err, "load default bot config", "load "+key+":")

				if strings.Contains(err.Error(), group.value) {
					t.Fatalf("Load() error = %v, must not echo the raw env value", err)
				}
			})
		}
	}
}

// db-migrate(role "database")도 applySharedRuntimeEnvConfig를 먼저 실행하므로 migrator env의 shared typed 키가
// 잘못되면 DB 연결 전에 거절해야 한다. 키 목록은 load_shared.go가 strict envutil 파서로 읽는 설정 전부다.
func TestLoadDatabaseMigrateRejectsUnparsableSharedTypedEnvValues(t *testing.T) {
	invalidByKind := []struct {
		kind  string
		value string
		keys  []string
	}{
		{kind: "int", value: "12abc", keys: []string{
			"SERVER_PORT", "LOG_MAX_SIZE_MB", "LOG_MAX_BACKUPS", "LOG_MAX_AGE_DAYS",
			"ADMIN_RATE_LIMIT", "ADMIN_AUDIT_MAX_ENTRIES", "GUARD_CACHE_SIZE", "GUARD_ESCALATION_THRESHOLD",
		}},
		{kind: "bool", value: "maybe", keys: []string{
			"LOG_COMPRESS", "OTEL_EXPORTER_OTLP_INSECURE", "METRICS_ENABLED", "METRICS_PUBLIC_ENABLED",
			"CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK", "CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK", "READY_RUNTIME_PUBLIC",
			"ADMIN_ENABLED", "VALKEY_DISABLE_CACHE", "GUARD_ENABLED", "GUARD_ESCALATION_ENABLED",
		}},
		{kind: "float", value: "ten-percent", keys: []string{"OTEL_TRACE_SAMPLE_RATIO"}},
		{kind: "duration", value: "30sec", keys: []string{
			"READY_CACHE_TTL", "READY_TIMEOUT", "ADMIN_RATE_WINDOW", "ADMIN_AUDIT_RETENTION",
			"GUARD_CACHE_TTL", "GUARD_ESCALATION_WINDOW", "GUARD_ESCALATION_BASE_MUTE", "GUARD_ESCALATION_MAX_MUTE",
			"HTTP_READ_HEADER_TIMEOUT", "HTTP_READ_TIMEOUT", "HTTP_WRITE_TIMEOUT", "HTTP_IDLE_TIMEOUT",
			"HTTP_SHUTDOWN_TIMEOUT",
		}},
	}

	for _, group := range invalidByKind {
		for _, key := range group.keys {
			t.Run(group.kind+"/"+key, func(t *testing.T) {
				t.Chdir(t.TempDir())
				t.Setenv("LOG_LEVEL", "info")
				t.Setenv("DATABASE_MIGRATION_URL", testPostgresURL)
				t.Setenv(key, group.value)

				_, err := LoadDatabaseMigrateContext(t.Context())
				assertErrorContainsAll(t, err,
					"load database migrate config",
					"apply shared runtime env config",
					"load "+key+":",
				)

				if strings.Contains(err.Error(), group.value) {
					t.Fatalf("LoadDatabaseMigrateContext() error = %v, must not echo the raw env value", err)
				}
			})
		}
	}
}

// breaker 계수는 uint32 범위를 벗어나면 조용히 0이나 최댓값으로 자르지 않고 기동을 거절해야 한다.
func TestLoadRejectsOutOfRangeCLIProxyBreakerCounts(t *testing.T) {
	for _, key := range []string{"CLIPROXY_BREAKER_FAILURE_COUNT", "CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS"} {
		for _, value := range []string{"-1", "4294967296"} {
			t.Run(key+"="+value, func(t *testing.T) {
				setLoadTestEnv(t)
				t.Setenv("CLIPROXY_BREAKER_ENABLED", "false")
				t.Setenv(key, value)

				_, err := Load()
				assertErrorContainsAll(t, err, "load "+key+":")
			})
		}
	}

	t.Run("uint32 max accepted", func(t *testing.T) {
		setLoadTestEnv(t)
		t.Setenv("CLIPROXY_BREAKER_FAILURE_COUNT", "4294967295")
		t.Setenv("CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", "4294967295")

		cfg, err := Load()
		if err != nil {
			t.Fatalf("Load() error = %v", err)
		}

		if cfg.CLIProxyBreakerFailureCount != math.MaxUint32 || cfg.CLIProxyBreakerHalfOpenMax != math.MaxUint32 {
			t.Fatalf("breaker counts = (%d, %d), want uint32 max", cfg.CLIProxyBreakerFailureCount, cfg.CLIProxyBreakerHalfOpenMax)
		}
	})
}
