package openaicompat

import (
	"encoding/base64"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	testDeepSeekVisionModel = "deepseek-v4-flash-vision-exp"
	testDeepSeekImageBytes  = "png-bytes"
)

var testDeepSeekSystemWithSchema = testLabeledInvariant + "\n\n" + promptSchemaInstructionHeader +
	"\nJSON Schema (" + testAssistantResponse + "):\n{\"type\":\"object\"}"

func newDeepSeekTestClient(t *testing.T, baseURL string) *Client {
	t.Helper()

	return NewClient(baseURL, "api-key", testDeepSeekVisionModel, reasoningEffortLow, 0.4, &ClientOptions{
		Timeout: time.Second,
	})
}

func deepSeekImageRequest() *ai.CompletionRequest {
	return &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		InputImages: []ai.ImageGenerationInputImage{{
			Data:     []byte(testDeepSeekImageBytes),
			MIMEType: imageEditPNGMediaType,
			Detail:   "auto",
		}},
		AllowWebSearch: true,
		CacheKey:       testCacheKey,
		ResponseFormat: &ai.ResponseFormat{
			Name:   testAssistantResponse,
			Strict: true,
			Schema: map[string]any{payloadFieldType: testSchemaTypeObject},
		},
	}
}

func assertDeepSeekChatRequest(t *testing.T, r *http.Request) {
	t.Helper()

	if r.URL.Path != "/v1/chat/completions" {
		t.Fatalf("path = %q, want %q", r.URL.Path, "/v1/chat/completions")
	}

	if got := r.Header.Get("Authorization"); !strings.HasPrefix(got, "Bearer ") {
		t.Fatalf("authorization = %q", got)
	}

	if got := r.Header.Get("X-Goog-Api-Client"); got != "" {
		t.Fatalf("x-goog-api-client header = %q, want empty", got)
	}
}

func assertDeepSeekChatRequestBody(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != testDeepSeekVisionModel {
		t.Fatalf("model = %#v, want %#v", got, testDeepSeekVisionModel)
	}

	if got := body["reasoning_effort"]; got != reasoningEffortLow {
		t.Fatalf("reasoning_effort = %#v, want %#v", got, reasoningEffortLow)
	}

	for _, field := range []string{"prompt_cache_key", "tools", "tool_choice"} {
		if _, ok := body[field]; ok {
			t.Fatalf("%s = %#v, want omitted for deepseek backend", field, body[field])
		}
	}

	messages, ok := body["messages"].([]any)
	if !ok || len(messages) != 2 {
		t.Fatalf("messages = %#v, want 2 messages", body["messages"])
	}

	assertMessage(t, messages[0], testRoleSystem, testDeepSeekSystemWithSchema, "messages[0]")
	assertDeepSeekUserImageMessage(t, messages[1], "hi")
	assertJSONObjectResponseFormat(t, body["response_format"])
}

func assertDeepSeekUserImageMessage(t *testing.T, raw any, wantText string) {
	t.Helper()

	message, ok := raw.(map[string]any)
	if !ok {
		t.Fatalf("user message = %#v, want object", raw)
	}

	if got := message["role"]; got != testRoleUser {
		t.Fatalf("user message role = %#v, want %#v", got, testRoleUser)
	}

	parts, ok := message["content"].([]any)
	if !ok {
		t.Fatalf("user message content = %#v, want content parts", message["content"])
	}

	wantParts := 1

	if wantText != "" {
		wantParts = 2
	}

	if len(parts) != wantParts {
		t.Fatalf("user message parts = %#v, want %d parts", parts, wantParts)
	}

	assertDeepSeekTextPart(t, parts, wantText)

	imagePart := testutil.AssertType[map[string]any](t, "imagePart", parts[len(parts)-1])

	if imagePart["type"] != "image_url" {
		t.Fatalf("image part = %#v, want image_url", parts[len(parts)-1])
	}

	imageURL := testutil.AssertType[map[string]any](t, "imageURL", imagePart["image_url"])

	wantURL := "data:image/png;base64," + base64.StdEncoding.EncodeToString([]byte(testDeepSeekImageBytes))

	if imageURL["url"] != wantURL {
		t.Fatalf("image_url.url = %#v, want %q", imageURL["url"], wantURL)
	}

	if imageURL["detail"] != "auto" {
		t.Fatalf("image_url.detail = %#v, want auto", imageURL["detail"])
	}
}

func TestResolveProviderDeepSeek(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name        string
		rawProvider string
		want        provider
	}{
		{name: "explicit provider", rawProvider: string(providerDeepSeekChatCompletions), want: providerDeepSeekChatCompletions},
		{name: "explicit responses", rawProvider: "openai_responses", want: providerOpenAIResponses},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := resolveProvider(tc.rawProvider); got != tc.want {
				t.Fatalf("resolveProvider(%q) = %q, want %q", tc.rawProvider, got, tc.want)
			}
		})
	}
}

func TestDeepSeekClientCapabilities(t *testing.T) {
	t.Parallel()

	client := NewClient("https://api.deepseek.com", "api-key", testDeepSeekVisionModel, "", 0, &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions)})

	if !client.usesChatCompletions() {
		t.Fatal("usesChatCompletions() = false, want true")
	}

	if !client.provider.supportsStrictStructuredOutputs() == false {
		t.Fatal("provider must not claim strict json_schema support (rejected upstream with 400)")
	}

	if !client.SupportsStructuredOutputs() {
		t.Fatal("SupportsStructuredOutputs() = false, want true via json_object + prompt schema")
	}

	if client.SupportsImageGeneration() {
		t.Fatal("SupportsImageGeneration() = true, want false")
	}

	if client.SupportsNativeWebSearch() {
		t.Fatal("SupportsNativeWebSearch() = true, want false")
	}

	if err := client.ResponsesPresetErr(); err != nil {
		t.Fatalf("ResponsesPresetErr() = %v, want nil", err)
	}
}

func TestCompleteDeepSeekChatCompletionsWithImages(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertDeepSeekChatRequest(t, r)
		assertDeepSeekChatRequestBody(t, decodeRequestBody(t, r))

		writeTestChatCompletionStream(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"deepseek-v4-flash-vision-exp","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":"  빨간 사각형  ","reasoning_content":"단색 이미지"}}],"usage":{"prompt_tokens":139,"prompt_tokens_details":{"cached_tokens":64},"completion_tokens":20,"completion_tokens_details":{"reasoning_tokens":12},"total_tokens":159,"prompt_cache_hit_tokens":64,"prompt_cache_miss_tokens":75}}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", testDeepSeekVisionModel, reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	got, err := client.Complete(t.Context(), deepSeekImageRequest())
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "빨간 사각형" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "빨간 사각형")
	}

	if got.Usage != (ai.TokenUsage{
		InputTokens:     139,
		OutputTokens:    20,
		TotalTokens:     159,
		CachedInput:     64,
		ReasoningOutput: 12,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteDeepSeekChatCompletionsExcludesReasoningContent(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertDeepSeekChatRequest(t, r)
		assertDeepSeekChatRequestBody(t, decodeRequestBody(t, r))

		writeTestSSE(t, w,
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-v4-flash-vision-exp\",\"choices\":[{\"index\":0,\"delta\":{\"role\":\"assistant\",\"content\":\"\",\"reasoning_content\":\"이미지를 본다\"},\"finish_reason\":null}],\"usage\":null}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-v4-flash-vision-exp\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\"빨간\"},\"finish_reason\":null}],\"usage\":null}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-v4-flash-vision-exp\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\" 사각형\"},\"finish_reason\":null}],\"usage\":null}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-v4-flash-vision-exp\",\"choices\":[],\"usage\":{\"prompt_tokens\":139,\"prompt_tokens_details\":{\"cached_tokens\":0},\"completion_tokens\":20,\"completion_tokens_details\":{\"reasoning_tokens\":12},\"total_tokens\":159}}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-v4-flash-vision-exp\",\"choices\":[{\"index\":0,\"delta\":{},\"finish_reason\":\"stop\"}],\"usage\":null}\n\n",
			"data: [DONE]\n\n",
		)
	}))
	defer server.Close()

	client := newDeepSeekTestClient(t, server.URL)
	if client.provider != providerOpenAIResponses {
		t.Fatalf("provider = %q, want responses before explicit override", client.provider)
	}

	client = NewClient(server.URL, "api-key", testDeepSeekVisionModel, reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	got, err := client.Complete(t.Context(), deepSeekImageRequest())
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "빨간 사각형" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "빨간 사각형")
	}

	if got.Model != testDeepSeekVisionModel {
		t.Fatalf("Complete().Model = %q, want %q", got.Model, testDeepSeekVisionModel)
	}
}

func TestConvertChatMessagesAppendsImageOnlyUserMessage(t *testing.T) {
	t.Parallel()

	converted := convertChatMessages(
		[]ai.Message{{Role: messageRoleSystem, Content: "rules"}},
		[]ai.ImageGenerationInputImage{{Data: []byte(testDeepSeekImageBytes), MIMEType: imageEditPNGMediaType, Detail: "auto"}},
	)

	if len(converted) != 2 {
		t.Fatalf("len(converted) = %d, want 2 (system + image-only user)", len(converted))
	}

	user := converted[1].OfUser
	if user == nil {
		t.Fatalf("converted[1] = %#v, want user message", converted[1])
	}

	if len(user.Content.OfArrayOfContentParts) != 1 || user.Content.OfArrayOfContentParts[0].OfImageURL == nil {
		t.Fatalf("image-only user content = %#v, want one image_url part", user.Content)
	}
}

func TestConvertChatMessagesSkipsFileIDOnlyImages(t *testing.T) {
	t.Parallel()

	converted := convertChatMessages(
		[]ai.Message{{Role: messageRoleUser, Content: "hi"}},
		[]ai.ImageGenerationInputImage{{FileID: "file-1"}},
	)

	if len(converted) != 1 || converted[0].OfUser == nil {
		t.Fatalf("converted = %#v, want single user message", converted)
	}

	if !converted[0].OfUser.Content.OfString.Valid() {
		t.Fatalf("user content = %#v, want plain string when no image_url can be built", converted[0].OfUser.Content)
	}
}

func assertDeepSeekTextPart(t *testing.T, parts []any, wantText string) {
	t.Helper()

	if wantText == "" {
		return
	}

	textPart := testutil.AssertType[map[string]any](t, "textPart", parts[0])

	if textPart["type"] != "text" || textPart["text"] != wantText {
		t.Fatalf("text part = %#v, want %q", parts[0], wantText)
	}
}
