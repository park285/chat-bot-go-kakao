package app

import (
	"bytes"
	"io"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
)

func TestBuildImageRuntime_FailsWhenQuotaDBMissingAndNotFailOpen(t *testing.T) {
	t.Parallel()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 5
	cfg.ImageQuotaFailOpen = false

	var logs bytes.Buffer

	_, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, nil)
	if err == nil {
		t.Fatal("buildImageRuntime() error = nil, want error for missing DB with failOpen=false")
	}

	logOutput := logs.String()

	for _, want := range []string{
		"image_quota_database_missing",
		"image_quota_daily=5",
		"image_quota_fail_open=false",
	} {
		if !strings.Contains(logOutput, want) {
			t.Fatalf("buildImageRuntime() logs = %q, want substring %q", logOutput, want)
		}
	}
}

func TestBuildImageRuntime_UsesUnavailableQuotaEnforcerWhenQuotaDBMissingAndFailOpen(t *testing.T) {
	t.Parallel()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 5
	cfg.ImageQuotaFailOpen = true

	var logs bytes.Buffer

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, nil)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v, want nil for failOpen=true", err)
	}

	if runtime.QuotaEnforcer == nil {
		t.Fatal("QuotaEnforcer = nil, want unavailable enforcer")
	}

	// failOpen=true이므로 unavailable enforcer가 생성 함수를 통과시킨다.
	result, _, execErr := runtime.QuotaEnforcer.Execute(t.Context(), "user-1", func() (*bot.DrawImageResult, error) {
		return &bot.DrawImageResult{Text: "ok"}, nil
	})
	if execErr != nil {
		t.Fatalf("Execute() error = %v, want nil for failOpen", execErr)
	}

	if result == nil || result.Text != "ok" {
		t.Fatalf("Execute() result = %v, want text=ok", result)
	}
}

func TestBuildImageRuntime_UsesCLIProxyImageCreator(t *testing.T) {
	t.Parallel()

	server := newCLIProxyImageTestServer(t)
	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want CLIProxy-backed creator")
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
		return
	}

	if result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage().MIMEType = %q, want %q", result.MIMEType, appTestPNGMediaType)
	}

	if string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want %q", string(result.ImageData), appTestCLIProxyImageData)
	}
}

func TestBuildImageRuntime_UsesPreparedPromptForIMA2Primary(t *testing.T) {
	t.Parallel()

	promptServer := newCLIProxyImagePromptOnlyServer(t)
	defer promptServer.Close()

	ima2Server := newIMA2ImageServerForAppTest(t, "minimal blue cube product render", false)
	defer ima2Server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(promptServer.URL)

	cfg.ImageBackends = []string{config.ImageBackendIMA2, config.ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ima2Server.URL

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want ima2-backed creator")
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
		return
	}

	if result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage().MIMEType = %q, want %q", result.MIMEType, appTestPNGMediaType)
	}

	if string(result.ImageData) == appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want non-CLIProxy image bytes", string(result.ImageData))
	}
}

func TestBuildImageRuntime_PassesConfiguredIMA2ImageSize(t *testing.T) {
	t.Parallel()

	promptServer := newSequentialImageServer(t, preparedImageServerSteps(
		"dense korean letter",
		"dense korean letter",
		false,
		assertRewriteRequestBody,
	)[:2])
	defer promptServer.Close()

	ima2Server := newIMA2ImageServerWithRequestCheck(t, func(t *testing.T, body map[string]any) {
		t.Helper()

		if got := body["size"]; got != "1024x1536" {
			t.Fatalf("size = %#v, want 1024x1536", got)
		}
	}, false)
	defer ima2Server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(promptServer.URL)

	cfg.ImageBackends = []string{config.ImageBackendIMA2, config.ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ima2Server.URL
	cfg.IMA2ImageSize = "1024x1536"

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "dense korean letter", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
		return
	}
}

func TestIMA2ImageCreatorAdapterSendsUserPromptWithVisibleTextContract(t *testing.T) {
	t.Parallel()

	ima2Server := newIMA2ImageServerForAppTest(t, "손오공 캐릭터 전신 일러스트", false)
	defer ima2Server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: ima2Server.URL})}

	result, err := adapter.GenerateImage(t.Context(), "손오공 캐릭터 전신 일러스트", "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterAddsVisibleTextContract(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 prompt", promptText, []string{
			`스티커에 "카푸봇 최고"라고 적어줘`,
			"Visible text contract",
			"Allowed visible text: only exact visible text explicitly requested by the user in the prompt above",
			"protected literal",
			"Preserve spelling, capitalization, punctuation, line breaks, and language",
			"Add only allowed visible text",
			"pseudo-text",
			"fake writing",
		})
		assertAppPromptContainsNone(t, "ima2 prompt", promptText, []string{
			"large enough to read",
			"high contrast",
			"front-facing",
			"simple clean typography",
		})
	}, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImage(t.Context(), `스티커에 "카푸봇 최고"라고 적어줘`, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterAddsVisibleTextContractToEdits(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageEditServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 edit prompt", promptText, []string{
			`문구를 "다시 시작"으로 바꿔줘`,
			"Visible text contract",
			"Allowed visible text: only exact visible text explicitly requested by the user in the prompt above",
			"protected literal",
			"Preserve spelling, capitalization, punctuation, line breaks, and language",
			"Add only allowed visible text",
			"pseudo-text",
			"fake writing",
		})
	}, []byte("previous-image"), appTestPNGMediaType, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:    `문구를 "다시 시작"으로 바꿔줘`,
		BaseImage: bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImageEdit() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterDoesNotTreatStyleQuotesAsVisibleText(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 prompt", promptText, []string{
			`"cyberpunk" 스타일의 고양이`,
			"Visible text contract",
			"only exact visible text explicitly requested by the user in the prompt above",
		})
		assertAppPromptContainsNone(t, "ima2 prompt", promptText, []string{
			`Allowed visible text: ["cyberpunk"]`,
		})
	}, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImage(t.Context(), `"cyberpunk" 스타일의 고양이`, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterDoesNotSkipContractWhenPromptMentionsContractPhrase(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 prompt", promptText, []string{
			`간판에 "Visible text contract:"라고 적어줘`,
			"Visible text contract:",
			"Allowed visible text: only exact visible text explicitly requested by the user in the prompt above",
			"protected literal",
		})
	}, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImage(t.Context(), `간판에 "Visible text contract:"라고 적어줘`, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}
