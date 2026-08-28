package scripts

import "testing"

func assertChatbotgoForwardedEnv(t *testing.T, environment map[string]string) {
	t.Helper()

	if got := environment["CLIPROXY_API_KEY"]; got != "${CLIPROXY_API_KEY:-}" {
		t.Fatalf("bot-chatbotgo CLIPROXY_API_KEY = %q, want optional inline-key forwarding", got)
	}

	if got := environment["CLIPROXY_API_KEY_FILE"]; got != "${CLIPROXY_API_KEY_FILE:-}" {
		t.Fatalf("bot-chatbotgo CLIPROXY_API_KEY_FILE = %q, want optional file-backed-key forwarding", got)
	}

	for _, key := range []string{
		"LOG_LEVEL", "MESSAGES_PATH", "PROMPTS_PATH",
		"HTTP_READ_HEADER_TIMEOUT", "HTTP_IDLE_TIMEOUT", "HTTP_SHUTDOWN_TIMEOUT", "READY_RUNTIME_PUBLIC",
		"CHATBOTGO_HTTP_TRANSPORTS", "CHATBOTGO_H3_QLOG_DIR",
		"SESSION_MAX_TURNS", "SESSION_TTL", "VALKEY_DISABLE_CACHE",
		"GUARD_ENABLED", "GUARD_CACHE_SIZE", "GUARD_CACHE_TTL", "GUARD_RULEPACKS_DIR",
		"IRIS_HTTP_TIMEOUT_SECONDS", "IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS",
		"LAW_BOT_BEOPMANG_URL", "IMAGE_VISION_MIN_BUDGET", "IMAGE_VISION_TIMEOUT",
		"CLIPROXY_PROVIDER", "CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK",
	} {
		if got := environment[key]; got != "${"+key+":-}" {
			t.Errorf("bot-chatbotgo %s = %q, want selective common-env forwarding", key, got)
		}
	}

	for key, want := range map[string]string{
		"CHATBOTGO_H3_ADDR":                ":31001",
		"CHATBOTGO_H3_CLIENT_CA_FILE":      "/run/chatbotgo/certs/iris-ca.pem",
		"CHATBOTGO_H3_REQUIRE_CLIENT_CERT": "true",
		"CHATBOTGO_H3_REQUIRE_WEBHOOK":     "true",
	} {
		if got := environment[key]; got != want {
			t.Errorf("bot-chatbotgo %s = %q, want fixed production value %q", key, got, want)
		}
	}
}
