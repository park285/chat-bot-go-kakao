package app

import (
	"bytes"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/testutil"
)

func TestImagePromptPreparingCreator_GroundsCharacterPromptBeforeImageGeneration(t *testing.T) {
	t.Parallel()

	buf, inner := runPromptPreparingCreatorAndCaptureLogs(t, newGroundedCharacterImageServer(t), "손오공 캐릭터 전신 일러스트")
	if inner.prompt != "grounded prompt" {
		t.Fatalf("inner prompt = %q, want grounded prompt", inner.prompt)
	}

	assertPromptPreparationResultLog(t, &buf, true, true, false, "grounded_prompt_generated")
}

func TestImagePromptPreparingCreator_RewritesGenericPromptBeforeImageGeneration(t *testing.T) {
	t.Parallel()

	buf, inner := runPromptPreparingCreatorAndCaptureLogs(t, newUngroundedImageServer(t), "푸른 유리 큐브")
	if inner.prompt != "translucent blue glass cube" {
		t.Fatalf("inner prompt = %q, want rewritten prompt", inner.prompt)
	}

	assertPromptPreparationResultLog(t, &buf, false, false, true, "rewritten_prompt_generated")
}

func TestImagePromptPreparingCreator_GenerateImageEditDoesNotMutateRequest(t *testing.T) {
	t.Parallel()

	server := newUngroundedImageServer(t)
	defer server.Close()

	inner := &capturingImageEditor{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "푸른 유리 큐브",
		SystemInstruction: "draw safely",
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "original user prompt",
	}

	result, err := creator.GenerateImageEdit(t.Context(), req)
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want image data", result)
	}

	if req.Prompt != "푸른 유리 큐브" {
		t.Fatalf("request prompt = %q, want original user prompt unchanged", req.Prompt)
	}

	if inner.editCalls != 1 {
		t.Fatalf("editCalls = %d, want 1", inner.editCalls)
	}

	if inner.editRequest == nil || inner.editRequest.Prompt != "translucent blue glass cube" {
		t.Fatalf("inner edit request = %#v, want prepared prompt", inner.editRequest)
	}
}

func TestImagePromptPreparingCreator_GenerateImageEditUpdatesFallbackPromptAfterPreparation(t *testing.T) {
	t.Parallel()

	server := newUngroundedImageServer(t)
	defer server.Close()

	inner := &capturingImageEditor{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "푸른 유리 큐브",
		SystemInstruction: "draw safely",
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "original user prompt",
		FallbackPrompt:    "Previous image prompt:\noriginal user prompt\n\nApply this edit in the next image:\n푸른 유리 큐브",
	}

	if _, err := creator.GenerateImageEdit(t.Context(), req); err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if inner.editRequest == nil {
		t.Fatal("inner edit request = nil, want prepared request")
	}

	if strings.Contains(inner.editRequest.FallbackPrompt, "푸른 유리 큐브") {
		t.Fatalf("inner fallback prompt = %q, want stale raw prompt removed", inner.editRequest.FallbackPrompt)
	}

	if !strings.Contains(inner.editRequest.FallbackPrompt, "translucent blue glass cube") {
		t.Fatalf("inner fallback prompt = %q, want prepared prompt", inner.editRequest.FallbackPrompt)
	}
}

func TestImagePromptPreparingCreator_GenerateImageEditFallbackUsesPreparedFallbackPrompt(t *testing.T) {
	t.Parallel()

	server := newUngroundedImageServer(t)
	defer server.Close()

	inner := &capturingImageCreator{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "푸른 유리 큐브",
		SystemInstruction: "draw safely",
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "original user prompt",
		FallbackPrompt:    "stale raw fallback 푸른 유리 큐브",
	}

	if _, err := creator.GenerateImageEdit(t.Context(), req); err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if inner.calls != 1 {
		t.Fatalf("fallback calls = %d, want 1", inner.calls)
	}

	if strings.Contains(inner.prompt, "푸른 유리 큐브") {
		t.Fatalf("fallback prompt = %q, want stale raw prompt removed", inner.prompt)
	}

	if !strings.Contains(inner.prompt, "translucent blue glass cube") {
		t.Fatalf("fallback prompt = %q, want prepared prompt", inner.prompt)
	}
}

func TestBotDrawEditFallbackPromptPrefersRenderedFallbackPrompt(t *testing.T) {
	t.Parallel()

	got := botDrawEditFallbackPrompt(&bot.DrawImageEditRequest{
		Prompt:         "latest",
		PreviousPrompt: "previous",
		FallbackPrompt: "rendered fallback",
	})

	if got != "rendered fallback" {
		t.Fatalf("botDrawEditFallbackPrompt() = %q, want rendered fallback", got)
	}
}

func runPromptPreparingCreatorAndCaptureLogs(t *testing.T, server *httptest.Server, promptText string) (bytes.Buffer, *capturingImageCreator) {
	t.Helper()

	var buf bytes.Buffer

	defer server.Close()

	inner := &capturingImageCreator{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)

	creator.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	result, err := creator.GenerateImage(t.Context(), promptText, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImage() result = %#v, want image data", result)
	}

	return buf, inner
}

func newGroundedCharacterImageServer(t *testing.T) *httptest.Server {
	t.Helper()

	return newSequentialImageServer(t, preparedImageServerSteps(
		"손오공 캐릭터 전신 일러스트",
		"grounded prompt",
		true,
		assertGroundingRequestBody,
	))
}

func newUngroundedImageServer(t *testing.T) *httptest.Server {
	t.Helper()

	return newSequentialImageServer(t, []imageServerStep{
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertGroundingClassifierRequestBody(t, body, "푸른 유리 큐브")
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, `{"should_ground":false}`)
			},
		},
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertRewriteRequestBody(t, body, "푸른 유리 큐브")
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, "translucent blue glass cube")
			},
		},
	})
}

func logEntriesForAppTest(t *testing.T, buf *bytes.Buffer) []map[string]any {
	t.Helper()

	return testutil.DecodeJSONLogLines(t, buf.String())
}

func assertPromptPreparationResultLog(t *testing.T, buf *bytes.Buffer, wantShouldGround, wantGroundingApplied, wantRewriteApplied bool, wantReason string) {
	t.Helper()

	entries := logEntriesForAppTest(t, buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[len(entries)-1]
	if entry["msg"] != "draw_image_prompt_preparation_result" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["should_ground"] != wantShouldGround || entry["grounding_applied"] != wantGroundingApplied || entry["rewrite_applied"] != wantRewriteApplied {
		t.Fatalf("entry = %#v", entry)
	}

	if entry["reason"] != wantReason {
		t.Fatalf("reason = %#v", entry["reason"])
	}
}
