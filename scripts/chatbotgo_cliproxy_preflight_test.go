package scripts

import (
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestChatbotgoRuntimeEnvLibRequiresCLIProxyReady(t *testing.T) {
	server := newCLIProxyTestServer(t)

	t.Run("direct key", func(t *testing.T) {
		readyEnv := "CLIPROXY_BASE_URL=  " + server.URL + "  \n" +
			"CLIPROXY_PROVIDER=  AUTO  \n" +
			"CLIPROXY_API_KEY=proxy-key\n"
		ready := writeCLIProxyTestFile(t, t.TempDir(), "runtime.env", readyEnv)

		runChatbotgoRuntimeEnvLib(t, "require_cliproxy_ready "+shellQuote(ready))
	})

	t.Run("file-backed key", func(t *testing.T) {
		secretDir := t.TempDir()
		apiKeyFile := writeCLIProxyTestFile(t, secretDir, "cliproxy-api-key", "  proxy-key\n")
		fileBackedEnv := "CLIPROXY_BASE_URL=" + server.URL + "/v1beta/openai\n" +
			"CLIPROXY_PROVIDER=google_chat_completions\n" +
			"CLIPROXY_API_KEY_FILE=" + apiKeyFile + "\n"
		fileBacked := writeCLIProxyTestFile(t, secretDir, "runtime.env", fileBackedEnv)

		runChatbotgoRuntimeEnvLib(t, "require_cliproxy_ready "+shellQuote(fileBacked))
	})

	t.Run("symlink key", func(t *testing.T) {
		secretDir := t.TempDir()
		apiKeyFile := writeCLIProxyTestFile(t, secretDir, "cliproxy-api-key", "proxy-key\n")
		symlinkKey := filepath.Join(secretDir, "cliproxy-api-key-link")

		if err := os.Symlink(apiKeyFile, symlinkKey); err != nil {
			t.Fatalf("Symlink cliproxy api key error = %v", err)
		}

		symlinkBackedEnv := "CLIPROXY_BASE_URL=" + server.URL + "/v1\n" +
			"CLIPROXY_API_KEY_FILE=" + symlinkKey + "\n"
		symlinkBacked := writeCLIProxyTestFile(t, secretDir, "symlink-runtime.env", symlinkBackedEnv)
		output := expectCLIProxyReadinessFailure(t, symlinkBacked, "must not be a symlink")

		if strings.Contains(output, "proxy-key") {
			t.Fatalf("symlink-backed validation leaked secret value:\n%s", output)
		}
	})

	t.Run("unreachable", func(t *testing.T) {
		unreachable := writeCLIProxyTestFile(t, t.TempDir(), "runtime.env",
			"CLIPROXY_BASE_URL=http://127.0.0.1:1/v1\nCLIPROXY_API_KEY=proxy-key\n")

		expectCLIProxyReadinessFailure(t, unreachable, "CLIProxy authenticated readiness probe failed")
	})

	t.Run("unauthorized", func(t *testing.T) {
		unauthorized := writeCLIProxyTestFile(t, t.TempDir(), "runtime.env",
			"CLIPROXY_BASE_URL="+server.URL+"/v1\nCLIPROXY_API_KEY=wrong-key\n")

		expectCLIProxyReadinessFailure(t, unauthorized, "CLIProxy authenticated readiness probe failed")
	})
}

func newCLIProxyTestServer(t *testing.T) *httptest.Server {
	t.Helper()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch {
		case r.URL.Path != "/v1/models" && r.URL.Path != "/v1beta/openai/models":
			http.NotFound(w, r)
		case r.Header.Get("Authorization") != "Bearer proxy-key":
			http.Error(w, "unauthorized", http.StatusUnauthorized)
		default:
			w.WriteHeader(http.StatusOK)
		}
	}))
	t.Cleanup(server.Close)

	return server
}

func writeCLIProxyTestFile(t *testing.T, dir, name, content string) string {
	t.Helper()

	path := filepath.Join(dir, name)
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile %s error = %v", name, err)
	}

	return path
}

func expectCLIProxyReadinessFailure(t *testing.T, envPath, want string) string {
	t.Helper()

	output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_cliproxy_ready "+shellQuote(envPath))
	if err == nil {
		t.Fatalf("expected CLIProxy validation to fail, output:\n%s", output)
	}

	if !strings.Contains(output, want) {
		t.Fatalf("CLIProxy validation output = %q, want substring %q", output, want)
	}

	return output
}
