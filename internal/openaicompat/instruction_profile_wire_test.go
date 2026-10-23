package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"reflect"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type invalidSequenceOperation uint8

const (
	invalidSequenceComplete invalidSequenceOperation = iota
	invalidSequenceStream
	invalidSequenceTokenCount
	invalidSequenceImageComplete
)

type invalidSequenceCase struct {
	name      string
	provider  provider
	path      string
	operation invalidSequenceOperation
}

func invalidSequenceCases() []invalidSequenceCase {
	return []invalidSequenceCase{
		{name: "preset completion", operation: invalidSequenceComplete},
		{name: "raw stream", operation: invalidSequenceStream},
		{name: "input tokens", operation: invalidSequenceTokenCount},
		{name: "image completion", operation: invalidSequenceImageComplete},
		{name: "deepseek chat completion", provider: providerDeepSeekChatCompletions, operation: invalidSequenceComplete},
	}
}

func (tt invalidSequenceCase) run(t *testing.T, client *Client, messages []ai.Message) error {
	t.Helper()

	var err error

	req := &ai.CompletionRequest{Messages: messages}

	switch tt.operation {
	case invalidSequenceComplete:
		_, err = client.Complete(t.Context(), req)
	case invalidSequenceStream:
		_, err = client.Complete(t.Context(), req)
	case invalidSequenceTokenCount:
		_, err = client.CountInputTokens(t.Context(), req)
	case invalidSequenceImageComplete:
		req.InputImages = []ai.ImageGenerationInputImage{{URL: "https://images.example/test.png"}}
		_, err = client.Complete(t.Context(), req)
	default:
		t.Fatalf("unknown invalid-sequence operation: %d", tt.operation)
	}

	if err == nil {
		return nil
	}

	return fmt.Errorf("%s: %w", tt.name, err)
}

func TestDeveloperInvalidSequenceRejectedBeforeNetwork(t *testing.T) {
	invalidMessages := []ai.Message{
		{Role: messageRoleDeveloper, Content: testDeveloperContent},
		{Role: messageRoleSystem, Content: testInvariantContent},
		{Role: messageRoleUser, Content: testUserContent},
	}

	for _, tt := range invalidSequenceCases() {
		t.Run(tt.name, func(t *testing.T) {
			var hits atomic.Int32

			server := httptest.NewServer(http.HandlerFunc(func(http.ResponseWriter, *http.Request) {
				hits.Add(1)
			}))

			defer server.Close()

			client := NewClient(server.URL+tt.path, "api-key", "gpt-5.5", "", 0, &ClientOptions{
				Provider: string(tt.provider),
				Timeout:  time.Second,
			})

			err := tt.run(t, client, invalidMessages)

			if !errors.Is(err, sharedllm.ErrInvalidInstructionSequence) {
				t.Fatalf("error = %v, want %v", err, sharedllm.ErrInvalidInstructionSequence)
			}

			if got := hits.Load(); got != 0 {
				t.Fatalf("network hits = %d, want 0", got)
			}
		})
	}
}

func assertResponsesPathPayloadParity(t *testing.T, model string) {
	t.Helper()

	captured := make(chan []instructionWireMessage, 2)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		captured <- instructionWireSequence(t, body["input"])

		writeInstructionProfileResponse(t, w, model)
	}))

	defer server.Close()

	client := NewClient(server.URL, "api-key", model, "", 0, &ClientOptions{Timeout: time.Second})
	messages := testLayeredMessages()
	wantCallerMessages := append([]ai.Message(nil), messages...)
	req := &ai.CompletionRequest{Messages: messages}

	presetSequence := completeInstructionSequence(t, client, req, captured, "Complete()")
	streamSequence := streamInstructionSequence(t, client, req)
	tokenSequence := inputTokenInstructionSequence(t, client, req)
	imageSequence := completeInstructionSequence(t, client, &ai.CompletionRequest{
		Messages: messages,
		InputImages: []ai.ImageGenerationInputImage{{
			URL: "https://images.example/test.png",
		}},
	}, captured, "Complete(image)")

	assertInstructionSequenceParity(t, presetSequence, map[string][]instructionWireMessage{
		"stream":       streamSequence,
		"input_tokens": tokenSequence,
		"image":        imageSequence,
	})
	assertInstructionWireLabelsOnce(t, presetSequence)

	if !reflect.DeepEqual(messages, wantCallerMessages) {
		t.Fatalf("caller messages mutated:\n got = %#v\nwant = %#v", messages, wantCallerMessages)
	}
}

func completeInstructionSequence(
	t *testing.T,
	client *Client,
	req *ai.CompletionRequest,
	captured <-chan []instructionWireMessage,
	operation string,
) []instructionWireMessage {
	t.Helper()

	_, err := client.Complete(t.Context(), req)
	if err != nil {
		t.Fatalf("%s error = %v", operation, err)
	}

	return <-captured
}

func streamInstructionSequence(t *testing.T, client *Client, req *ai.CompletionRequest) []instructionWireMessage {
	t.Helper()

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody() error = %v", err)
	}

	return instructionWireSequence(t, marshalToStructure(t, raw)["input"])
}

func inputTokenInstructionSequence(t *testing.T, client *Client, req *ai.CompletionRequest) []instructionWireMessage {
	t.Helper()

	raw, err := client.buildInputTokenRequestBody(req)
	if err != nil {
		t.Fatalf("buildInputTokenRequestBody() error = %v", err)
	}

	return instructionWireSequence(t, marshalToStructure(t, raw)["input"])
}

func assertInstructionSequenceParity(t *testing.T, want []instructionWireMessage, gotByPath map[string][]instructionWireMessage) {
	t.Helper()

	for name, got := range gotByPath {
		if !reflect.DeepEqual(got, want) {
			t.Fatalf("%s sequence mismatch:\n got = %#v\nwant = %#v", name, got, want)
		}
	}
}

type instructionWireMessage struct {
	Role    string
	Content string
}

func instructionWireSequence(t *testing.T, raw any) []instructionWireMessage {
	t.Helper()

	input, ok := raw.([]any)
	if !ok {
		t.Fatalf("input = %#v, want message list", raw)
	}

	out := make([]instructionWireMessage, 0, len(input))
	for i, rawMessage := range input {
		message, ok := rawMessage.(map[string]any)
		if !ok {
			t.Fatalf("input[%d] = %#v, want message", i, rawMessage)
		}

		role := testutil.AssertType[string](t, "role", message[payloadFieldRole])

		out = append(out, instructionWireMessage{
			Role:    role,
			Content: instructionWireText(t, message[payloadFieldContent], i),
		})
	}

	return out
}

func instructionWireText(t *testing.T, raw any, messageIndex int) string {
	t.Helper()

	if content, ok := raw.(string); ok {
		return content
	}

	items, ok := raw.([]any)
	if !ok {
		t.Fatalf("input[%d].content = %#v, want string or content list", messageIndex, raw)
	}

	for _, rawItem := range items {
		item := testutil.AssertType[map[string]any](t, "item", rawItem)

		if item[payloadFieldType] == payloadTypeInputText {
			text := testutil.AssertType[string](t, "text", item["text"])

			return text
		}
	}

	return ""
}

func chatInstructionWireSequence(t *testing.T, params any) []instructionWireMessage {
	t.Helper()

	raw, err := jsonv2.Marshal(params)
	if err != nil {
		t.Fatalf("Marshal(chat params) error = %v", err)
	}

	body := marshalToStructure(t, raw)

	return instructionWireSequence(t, body["messages"])
}

func assertInstructionWireLabelsOnce(t *testing.T, messages []instructionWireMessage) {
	t.Helper()

	var content strings.Builder

	for _, message := range messages {
		content.WriteString(message.Content)
	}

	joined := content.String()
	if strings.Count(joined, testInvariantLabel) != 1 || strings.Count(joined, testDeveloperLabel) != 1 {
		t.Fatalf("instruction labels duplicated or missing: %#v", messages)
	}

	if strings.Count(joined, testInvariantContent) != 1 || strings.Count(joined, testDeveloperContent) != 1 {
		t.Fatalf("instruction sentinels duplicated or missing: %#v", messages)
	}
}

func assertOpenAILayeredInput(t *testing.T, raw any) {
	t.Helper()

	input := instructionInput(t, raw, 3)
	assertInstructionMessage(t, input[0], testInvariantLabel, testInvariantContent, "input[0]")
	assertInstructionMessage(t, input[1], testDeveloperLabel, testDeveloperContent, "input[1]")
	assertMessage(t, input[2], messageRoleUser, testUserContent, "input[2]")
}

func assertOpenAILayeredImageInput(t *testing.T, raw any) {
	t.Helper()

	input := instructionInput(t, raw, 5)
	assertInstructionMessage(t, input[0], testInvariantLabel, testInvariantContent, "input[0]")
	assertInstructionMessage(t, input[1], testDeveloperLabel, testDeveloperContent, "input[1]")
	assertMessage(t, input[2], messageRoleUser, "earlier user", "input[2]")
	assertMessage(t, input[3], messageRoleAssistant, "assistant history", "input[3]")

	user, ok := input[4].(map[string]any)
	if !ok || user[payloadFieldRole] != messageRoleUser {
		t.Fatalf("input[4] = %#v, want user image message", input[4])
	}

	content, ok := user[payloadFieldContent].([]any)
	if !ok || len(content) != 2 {
		t.Fatalf("input[4].content = %#v, want text and image", user[payloadFieldContent])
	}

	textItem := testutil.AssertType[map[string]any](t, "textItem", content[0])

	if textItem[payloadFieldType] != payloadTypeInputText || textItem["text"] != testUserContent {
		t.Fatalf("input[4].content[0] = %#v, want user input_text", content[0])
	}

	for i := range 4 {
		message := testutil.AssertType[map[string]any](t, "message", input[i])

		if _, ok := message[payloadFieldContent].([]any); ok {
			t.Fatalf("input[%d] contains image content: %#v", i, message[payloadFieldContent])
		}
	}
}

func assertSingleInstructionInput(t *testing.T, raw any, wantRole string) {
	t.Helper()

	input := instructionInput(t, raw, 2)
	message, ok := input[0].(map[string]any)

	if !ok {
		t.Fatalf("input[0] = %#v, want message", input[0])
	}

	content := testutil.AssertType[string](t, "content", message[payloadFieldContent])

	if message[payloadFieldRole] != wantRole || !strings.Contains(content, testInvariantLabel) || !strings.Contains(content, testDeveloperLabel) {
		t.Fatalf("input[0] = %#v, want flattened %s instruction", message, wantRole)
	}

	if strings.Index(content, testInvariantLabel) >= strings.Index(content, testDeveloperLabel) {
		t.Fatalf("input[0].content labels out of order: %q", content)
	}

	if strings.Count(content, testInvariantContent) != 1 || strings.Count(content, testDeveloperContent) != 1 {
		t.Fatalf("input[0].content sentinels duplicated or missing: %q", content)
	}

	assertMessage(t, input[1], messageRoleUser, testUserContent, "input[1]")
}

func assertInstructionMessage(t *testing.T, raw any, wantLabel, wantContent, path string) {
	t.Helper()

	message, ok := raw.(map[string]any)
	if !ok {
		t.Fatalf("%s = %#v, want message", path, raw)
	}

	content := testutil.AssertType[string](t, "content", message[payloadFieldContent])

	if message[payloadFieldRole] != messageRoleDeveloper || !strings.Contains(content, wantLabel) || !strings.Contains(content, wantContent) {
		t.Fatalf("%s = %#v, want %s with %s", path, message, messageRoleDeveloper, wantLabel)
	}

	if strings.Count(content, testInvariantLabel)+strings.Count(content, testDeveloperLabel) != 1 {
		t.Fatalf("%s.content = %q, want one section label", path, content)
	}
}

func instructionInput(t *testing.T, raw any, wantLen int) []any {
	t.Helper()

	input, ok := raw.([]any)
	if !ok || len(input) != wantLen {
		t.Fatalf("input = %#v, want %d messages", raw, wantLen)
	}

	return input
}

func writeInstructionProfileResponse(t *testing.T, w http.ResponseWriter, model string) {
	t.Helper()
	testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"`+model+`","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"safe","annotations":[]}]}]}`)
}

func writeChatInstructionProfileResponse(t *testing.T, w http.ResponseWriter, model string) {
	t.Helper()
	writeTestChatCompletionStream(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"`+model+`","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":"safe"}}]}`)
}
