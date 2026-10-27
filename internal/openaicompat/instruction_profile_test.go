package openaicompat

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"reflect"
	"testing"
	"time"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	testInvariantLabel   = "[APPLICATION INVARIANTS]"
	testDeveloperLabel   = "[DEVELOPER INSTRUCTIONS]"
	testInvariantContent = "invariant sentinel"
	testDeveloperContent = "developer sentinel"
	testUserContent      = "user sentinel"
)

func testLayeredMessages() []ai.Message {
	return []ai.Message{
		{Role: messageRoleSystem, Content: testInvariantContent},
		{Role: messageRoleDeveloper, Content: testDeveloperContent},
		{Role: messageRoleUser, Content: testUserContent},
	}
}

func TestDeveloperLayersOpenAIResponsesCompletion(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		assertOpenAILayeredInput(t, body["input"])
		writeInstructionProfileResponse(t, w, "gpt-test")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})
	if _, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: testLayeredMessages()}); err != nil {
		t.Fatalf("Complete() error = %v", err)
	}
}

func TestDeveloperLayersGrokResponsesCompletion(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		assertSingleInstructionInput(t, body["input"], messageRoleDeveloper)
		writeInstructionProfileResponse(t, w, "grok-4.5")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})
	if client.provider != providerOpenAIResponses {
		t.Fatalf("provider = %q, want %q", client.provider, providerOpenAIResponses)
	}

	if _, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: testLayeredMessages(),
		Model:    "grok-4.5",
	}); err != nil {
		t.Fatalf("Complete() error = %v", err)
	}
}

func TestDeveloperLayersStreamPayload(t *testing.T) {
	tests := []struct {
		name             string
		model            string
		override         string
		wantSingleRole   string
		wantOpenAILayers bool
	}{
		{name: "openai", model: "gpt-5.5", wantOpenAILayers: true},
		{name: "grok model through responses provider", model: " GrOk-4.5 ", wantSingleRole: messageRoleDeveloper},
		{name: "grok request override on openai default", model: goldenDefaultModel, override: " GrOk-4.5 ", wantSingleRole: messageRoleDeveloper},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			client := newTestClient(t, "https://openaicompat.example/v1", "api-key", tt.model, "", nil)

			raw, err := client.buildStreamRequestBody(&ai.CompletionRequest{Messages: testLayeredMessages(), Model: tt.override})
			if err != nil {
				t.Fatalf("buildStreamRequestBody() error = %v", err)
			}

			body := marshalToStructure(t, raw)

			if tt.wantOpenAILayers {
				assertOpenAILayeredInput(t, body["input"])

				return
			}

			assertSingleInstructionInput(t, body["input"], tt.wantSingleRole)
		})
	}
}

func TestDeveloperLayersImageCompletion(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		assertOpenAILayeredImageInput(t, body["input"])
		writeInstructionProfileResponse(t, w, "gpt-test")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})
	if _, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: messageRoleSystem, Content: testInvariantContent},
			{Role: messageRoleDeveloper, Content: testDeveloperContent},
			{Role: messageRoleUser, Content: "earlier user"},
			{Role: messageRoleAssistant, Content: "assistant history"},
			{Role: messageRoleUser, Content: testUserContent},
		},
		InputImages: []ai.ImageGenerationInputImage{{
			URL: "https://images.example/test.png",
		}},
	}); err != nil {
		t.Fatalf("Complete() error = %v", err)
	}
}

func TestDeveloperLayersChatCompletionSingleSystem(t *testing.T) {
	tests := []struct {
		name     string
		provider provider
		model    string
	}{
		{name: "deepseek", provider: providerDeepSeekChatCompletions, model: "deepseek-test"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				body := decodeRequestBody(t, r)
				assertSingleInstructionInput(t, body["messages"], messageRoleSystem)
				writeChatInstructionProfileResponse(t, w, tt.model)
			}))
			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", tt.model, "", &ClientOptions{
				Provider: string(tt.provider),
				Timeout:  time.Second,
			})

			if _, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: testLayeredMessages()}); err != nil {
				t.Fatalf("Complete() error = %v", err)
			}
		})
	}
}

func TestDeveloperLayerAdapterDoesNotMutateCaller(t *testing.T) {
	messages := testLayeredMessages()
	want := append([]ai.Message(nil), messages...)
	client := newTestClient(t, "https://openaicompat.example/v1", "api-key", "grok-4.5", "", nil)

	if _, err := client.buildStreamRequestBody(&ai.CompletionRequest{Messages: messages}); err != nil {
		t.Fatalf("buildStreamRequestBody() error = %v", err)
	}

	if !reflect.DeepEqual(messages, want) {
		t.Fatalf("messages mutated:\n got = %#v\nwant = %#v", messages, want)
	}
}

func TestDeveloperLayerAdapterRejectsInvalidSequence(t *testing.T) {
	tests := []struct {
		name     string
		messages []ai.Message
	}{
		{
			name: "invariant after developer",
			messages: []ai.Message{
				{Role: messageRoleDeveloper, Content: testDeveloperContent},
				{Role: messageRoleSystem, Content: testInvariantContent},
				{Role: messageRoleUser, Content: testUserContent},
			},
		},
		{
			name: "instruction after history",
			messages: []ai.Message{
				{Role: messageRoleUser, Content: testUserContent},
				{Role: messageRoleAssistant, Content: "assistant history"},
				{Role: messageRoleDeveloper, Content: testDeveloperContent},
			},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			client := newTestClient(t, "https://openaicompat.example/v1", "api-key", "gpt-5.5", "", nil)
			_, err := client.buildStreamRequestBody(&ai.CompletionRequest{Messages: tt.messages})

			if !errors.Is(err, sharedllm.ErrInvalidInstructionSequence) {
				t.Fatalf("buildStreamRequestBody() error = %v, want %v", err, sharedllm.ErrInvalidInstructionSequence)
			}
		})
	}
}

func TestDeveloperLayerUnknownRoleDefaultsToUser(t *testing.T) {
	client := newTestClient(t, "https://openaicompat.example/v1", "api-key", "gpt-5.5", "", nil)

	raw, err := client.buildStreamRequestBody(&ai.CompletionRequest{
		Messages: []ai.Message{{Role: "tool", Content: "untrusted output"}},
	})
	if err != nil {
		t.Fatalf("buildStreamRequestBody() error = %v", err)
	}

	body := marshalToStructure(t, raw)
	input := instructionInput(t, body["input"], 1)
	assertMessage(t, input[0], messageRoleUser, "untrusted output", "input[0]")
}

func TestDeveloperInstructionProfileResolver(t *testing.T) {
	tests := []struct {
		name     string
		provider provider
		model    string
		want     sharedllm.InstructionProfile
	}{
		{name: "openai", provider: providerOpenAIResponses, model: "gpt-5.5", want: sharedllm.InstructionProfileOpenAI},
		{name: "codex", provider: providerOpenAIResponses, model: "codex-mini", want: sharedllm.InstructionProfileOpenAI},
		{name: "grok model capability", provider: providerOpenAIResponses, model: " GrOk-4.5 ", want: sharedllm.InstructionProfileSingleDeveloper},
		{name: "deepseek provider precedence", provider: providerDeepSeekChatCompletions, model: "grok-4.5", want: sharedllm.InstructionProfileSingleSystem},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if got := resolveInstructionProfile(tt.provider, tt.model); got != tt.want {
				t.Fatalf("resolveInstructionProfile(%q, %q) = %v, want %v", tt.provider, tt.model, got, tt.want)
			}
		})
	}
}

func TestDeveloperOwnedResponsesPathsHavePayloadParity(t *testing.T) {
	tests := []struct {
		name  string
		model string
	}{
		{name: "openai", model: "gpt-5.5"},
		{name: "grok", model: "grok-4.5"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			assertResponsesPathPayloadParity(t, tt.model)
		})
	}
}

func TestDeveloperChatCompletionPayloadOrdersInstructions(t *testing.T) {
	tests := []struct {
		name     string
		provider provider
		baseURL  string
		model    string
	}{
		{name: "deepseek", provider: providerDeepSeekChatCompletions, baseURL: DeepSeekBaseURL, model: "deepseek-test"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			client := newTestClient(t, tt.baseURL, "api-key", tt.model, "", &ClientOptions{Provider: string(tt.provider)})
			req := &ai.CompletionRequest{Messages: testLayeredMessages()}

			params, err := client.buildChatCompletionParams(req)
			if err != nil {
				t.Fatalf("buildChatCompletionParams error = %v", err)
			}

			sequence := chatInstructionWireSequence(t, params)

			if len(sequence) != 2 || sequence[0].Role != messageRoleSystem || sequence[1].Role != messageRoleUser {
				t.Fatalf("sequence = %#v, want system then user", sequence)
			}

			assertInstructionWireLabelsOnce(t, sequence)
		})
	}
}
