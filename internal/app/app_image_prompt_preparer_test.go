package app

import (
	"bytes"
	"errors"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/testutil"
)

const testDrawSafely = "draw safely"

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
		SystemInstruction: testDrawSafely,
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

func TestImagePromptPreparingCreator_GenerateImageEditGroundsPromptThroughPrimaryEditor(t *testing.T) {
	t.Parallel()

	server := newGroundedImageServerForPrompt(t, "손오공 얼굴을 더 밝게 바꿔줘", "grounded edit prompt")
	defer server.Close()

	inner := &capturingImageEditor{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "손오공 얼굴을 더 밝게 바꿔줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "손오공 캐릭터 전신 일러스트",
		FallbackPrompt:    "Previous:\n손오공 캐릭터 전신 일러스트\n\nEdit:\n손오공 얼굴을 더 밝게 바꿔줘",
	}

	result, err := creator.GenerateImageEdit(t.Context(), req)
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want image data", result)
	}

	if inner.calls != 0 {
		t.Fatalf("fallback GenerateImage calls = %d, want 0", inner.calls)
	}

	if inner.editCalls != 1 {
		t.Fatalf("primary editCalls = %d, want 1", inner.editCalls)
	}

	if inner.editRequest == nil {
		t.Fatal("primary edit request = nil, want grounded edit request")
	}

	if inner.editRequest.Prompt != "grounded edit prompt" {
		t.Fatalf("primary edit prompt = %q, want grounded edit prompt", inner.editRequest.Prompt)
	}

	if string(inner.editRequest.BaseImage.Data) != "base-image" || inner.editRequest.BaseImage.MIMEType != appTestPNGMediaType {
		t.Fatalf("primary edit base image = (%q, %q), want original reference image", string(inner.editRequest.BaseImage.Data), inner.editRequest.BaseImage.MIMEType)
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
		SystemInstruction: testDrawSafely,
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

func TestImagePromptPreparingCreator_GenerateImageEditWithoutEditorDoesNotGenerateFallback(t *testing.T) {
	t.Parallel()

	server := newUngroundedImageServer(t)
	defer server.Close()

	inner := &capturingImageCreator{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "푸른 유리 큐브",
		SystemInstruction: testDrawSafely,
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "original user prompt",
		FallbackPrompt:    "stale raw fallback 푸른 유리 큐브",
	}

	if _, err := creator.GenerateImageEdit(t.Context(), req); !errors.Is(err, draw.ErrImageEditUnsupported) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageEditUnsupported", err)
	}

	if inner.calls != 0 {
		t.Fatalf("fallback calls = %d, want 0", inner.calls)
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

	result, err := creator.GenerateImage(t.Context(), promptText, testDrawSafely)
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

	return newGroundedImageServerForPrompt(t, "손오공 캐릭터 전신 일러스트", "grounded prompt")
}

func newGroundedImageServerForPrompt(t *testing.T, originalPrompt, preparedPrompt string) *httptest.Server {
	t.Helper()

	return newSequentialImageServer(t, preparedImageServerSteps(
		originalPrompt,
		preparedPrompt,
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
