package app

import (
	jsonv2 "encoding/json/v2"
	"io"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw/imagecreator"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func newCLIProxyImageRuntimeTestClient(cfg *config.Config) *cliproxy.Client {
	return cliproxy.NewClient(
		cfg.CLIProxyBaseURL,
		cfg.CLIProxyAPIKey,
		cfg.CLIProxyModel,
		cfg.CLIProxyReasoningEffort,
		cfg.CLIProxyTemperature,
		&cliproxy.ClientOptions{
			Timeout:               cfg.CLIProxyTimeout,
			DialTimeout:           cfg.CLIProxyDialTimeout,
			ResponseHeaderTimeout: cfg.CLIProxyResponseHeaderTimeout,
			IdleConnTimeout:       cfg.CLIProxyIdleConnTimeout,
			MaxIdleConns:          cfg.CLIProxyMaxIdleConns,
			MaxIdleConnsPerHost:   cfg.CLIProxyMaxIdleConnsPerHost,
			BreakerEnabled:        cfg.CLIProxyBreakerEnabled,
			Provider:              cfg.CLIProxyProvider,
		},
	)
}

func assertCLIProxyImageRequestSettings(t *testing.T, body map[string]any, action, quality string) {
	t.Helper()

	if got := body["model"]; got != appTestImageModel {
		t.Fatalf("model = %#v, want %q", got, appTestImageModel)
	}

	rawBody, err := jsonv2.Marshal(body)
	if err != nil {
		t.Fatalf("Marshal(image request) error = %v", err)
	}

	for _, want := range []string{"grounded violet face", "untrusted_grounded_visual_reference", "untrusted reference data"} {
		if !strings.Contains(string(rawBody), want) {
			t.Fatalf("image request = %s, want grounded contract substring %q", rawBody, want)
		}
	}

	if got := body["parallel_tool_calls"]; got != false {
		t.Fatalf("parallel_tool_calls = %#v, want false", got)
	}

	if got, exists := body["max_tool_calls"]; exists {
		t.Fatalf("max_tool_calls = %#v, want omitted for Codex backend compatibility", got)
	}

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")

	for field, want := range map[string]any{
		"type":          "image_generation",
		"action":        action,
		"size":          appTestImageSize,
		"quality":       quality,
		"moderation":    appTestImageModeration,
		"output_format": "png",
	} {
		if got := tool[field]; got != want {
			t.Fatalf("tool %s = %#v, want %#v", field, got, want)
		}
	}

	toolChoice, ok := body["tool_choice"].(map[string]any)
	if !ok || toolChoice["type"] != "image_generation" {
		t.Fatalf("tool_choice = %#v, want forced image_generation", body["tool_choice"])
	}
}

func newCLIProxyImageEditServer(t *testing.T, expectedEdit string) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/images/edits" {
			t.Fatalf("path = %q, want /v1/images/edits", r.URL.Path)
		}

		r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
		if err := r.ParseMultipartForm(1 << 20); err != nil { //nolint:gosec // MaxBytesReader가 body 전체를 같은 한계로 먼저 제한합니다.
			t.Fatalf("ParseMultipartForm() error = %v", err)
		}

		for field, want := range map[string]string{
			"model":         config.DefaultImageEditModel,
			"size":          appTestImageSize,
			"quality":       appTestImageQuality,
			"moderation":    appTestImageModeration,
			"output_format": "png",
		} {
			if got := r.FormValue(field); got != want {
				t.Fatalf("form %s = %q, want %q", field, got, want)
			}
		}

		if got := r.FormValue("response_format"); got != "" {
			t.Fatalf("form response_format = %q, want empty: gpt-image models reject the parameter with 400", got)
		}

		prompt := r.FormValue("prompt")

		for _, want := range []string{expectedEdit, imagecreator.VisibleTextContract()} {
			if !strings.Contains(prompt, want) {
				t.Fatalf("prompt = %q, want substring %q", prompt, want)
			}
		}

		if strings.Contains(prompt, testDrawSafely) {
			t.Fatalf("prompt = %q, want no prompt-preparation system instruction", prompt)
		}

		file, header, err := r.FormFile("image")
		if err != nil {
			t.Fatalf("FormFile(image) error = %v", err)
		}

		defer func() {
			if closeErr := file.Close(); closeErr != nil {
				t.Errorf("Close(image) error = %v", closeErr)
			}
		}()

		if got := header.Header.Get("Content-Type"); got != appTestPNGMediaType {
			t.Fatalf("image Content-Type = %q, want %q", got, appTestPNGMediaType)
		}

		data, err := io.ReadAll(file)
		if err != nil {
			t.Fatalf("ReadAll(image) error = %v", err)
		}

		if string(data) != "previous-image" {
			t.Fatalf("image data = %q, want previous-image", data)
		}

		w.Header().Set("Content-Type", "application/json")

		testutil.WriteResponse(t, w, `{"created":1,"data":[{"b64_json":"aGVsbG8="}]}`)
	}))
}

func singleObjectFromArray(t *testing.T, raw any, field, want string) map[string]any {
	t.Helper()

	items, ok := raw.([]any)
	if !ok || len(items) != 1 {
		t.Fatalf("%s = %#v, want %s", field, raw, want)
	}

	item, ok := items[0].(map[string]any)
	if !ok {
		t.Fatalf("%s[0] = %#v, want object", field, items[0])
	}

	return item
}

const testDrawSafely = "draw safely"

const (
	appTestCLIProxyImageData = "hello"
	appTestPNGMediaType      = "image/png"
	appTestImageModel        = "gpt-test"
	appTestImageSize         = "1024x1536"
	appTestImageQuality      = "high"
	appTestImageModeration   = "low"
)

func decodeJSONRequestBody(t *testing.T, r *http.Request) map[string]any {
	t.Helper()

	t.Cleanup(func() {
		if err := r.Body.Close(); err != nil {
			t.Fatalf("Close(request body) error = %v", err)
		}
	})

	var body map[string]any

	if err := jsonv2.UnmarshalRead(r.Body, &body); err != nil {
		t.Fatalf("Decode(request body) error = %v", err)
	}

	return body
}
