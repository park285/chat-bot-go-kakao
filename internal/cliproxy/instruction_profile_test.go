package cliproxy

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"reflect"
	"testing"
	"time"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
)

const (
	testInvariantLabel   = "[APPLICATION INVARIANTS]"
	testDeveloperLabel   = "[DEVELOPER INSTRUCTIONS]"
	testInvariantContent = "invariant sentinel"
	testDeveloperContent = "developer sentinel"
	testUserContent      = "user sentinel"
)

func testLayeredMessages() []Message {
	return []Message{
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

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{Timeout: time.Second})
	if _, err := client.Complete(t.Context(), &CompletionRequest{Messages: testLayeredMessages()}); err != nil {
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

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{Timeout: time.Second})
	if client.provider != providerOpenAIResponses {
		t.Fatalf("provider = %q, want %q", client.provider, providerOpenAIResponses)
	}

	if _, err := client.Complete(t.Context(), &CompletionRequest{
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
		wantSingleRole   string
		wantOpenAILayers bool
	}{
		{name: "openai", model: "gpt-5.5", wantOpenAILayers: true},
		{name: "grok model through responses provider", model: " GrOk-4.5 ", wantSingleRole: messageRoleDeveloper},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			client := NewClient("https://cliproxy.example", "api-key", tt.model, "", 0, nil)

			raw, err := client.buildStreamRequestBody(&CompletionRequest{Messages: testLayeredMessages()})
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

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{Timeout: time.Second})
	if _, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: messageRoleSystem, Content: testInvariantContent},
			{Role: messageRoleDeveloper, Content: testDeveloperContent},
			{Role: messageRoleUser, Content: "earlier user"},
			{Role: messageRoleAssistant, Content: "assistant history"},
			{Role: messageRoleUser, Content: testUserContent},
		},
		InputImages: []ImageGenerationInputImage{{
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
		path     string
		model    string
	}{
		{name: "google", provider: providerGoogleChatCompletions, path: "/v1beta/openai", model: "gemini-test"},
		{name: "moonshot", provider: providerMoonshotChatCompletions, model: goldenModelOverride},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				body := decodeRequestBody(t, r)
				assertSingleInstructionInput(t, body["messages"], messageRoleSystem)
				writeChatInstructionProfileResponse(t, w, tt.model)
			}))
			defer server.Close()

			client := NewClient(server.URL+tt.path, "api-key", tt.model, "", 0, &ClientOptions{
				Provider: string(tt.provider),
				Timeout:  time.Second,
			})
			if _, err := client.Complete(t.Context(), &CompletionRequest{Messages: testLayeredMessages()}); err != nil {
				t.Fatalf("Complete() error = %v", err)
			}
		})
	}
}

func TestDeveloperLayerAdapterDoesNotMutateCaller(t *testing.T) {
	messages := testLayeredMessages()
	want := append([]Message(nil), messages...)
	client := NewClient("https://cliproxy.example", "api-key", "grok-4.5", "", 0, nil)

	if _, err := client.buildStreamRequestBody(&CompletionRequest{Messages: messages}); err != nil {
		t.Fatalf("buildStreamRequestBody() error = %v", err)
	}

	if !reflect.DeepEqual(messages, want) {
		t.Fatalf("messages mutated:\n got = %#v\nwant = %#v", messages, want)
	}
}

func TestDeveloperLayerAdapterRejectsInvalidSequence(t *testing.T) {
	tests := []struct {
		name     string
		messages []Message
	}{
		{
			name: "invariant after developer",
			messages: []Message{
				{Role: messageRoleDeveloper, Content: testDeveloperContent},
				{Role: messageRoleSystem, Content: testInvariantContent},
				{Role: messageRoleUser, Content: testUserContent},
			},
		},
		{
			name: "instruction after history",
			messages: []Message{
				{Role: messageRoleUser, Content: testUserContent},
				{Role: messageRoleAssistant, Content: "assistant history"},
				{Role: messageRoleDeveloper, Content: testDeveloperContent},
			},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			client := NewClient("https://cliproxy.example", "api-key", "gpt-5.5", "", 0, nil)
			_, err := client.buildStreamRequestBody(&CompletionRequest{Messages: tt.messages})

			if !errors.Is(err, sharedllm.ErrInvalidInstructionSequence) {
				t.Fatalf("buildStreamRequestBody() error = %v, want %v", err, sharedllm.ErrInvalidInstructionSequence)
			}
		})
	}
}

func TestDeveloperLayerUnknownRoleDefaultsToUser(t *testing.T) {
	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.5", "", 0, nil)

	raw, err := client.buildStreamRequestBody(&CompletionRequest{
		Messages: []Message{{Role: "tool", Content: "untrusted output"}},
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
		{name: "google provider precedence", provider: providerGoogleChatCompletions, model: "grok-4.5", want: sharedllm.InstructionProfileSingleSystem},
		{name: "moonshot provider precedence", provider: providerMoonshotChatCompletions, model: "grok-4.5", want: sharedllm.InstructionProfileSingleSystem},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if got := resolveInstructionProfile(tt.provider, tt.model); got != tt.want {
				t.Fatalf("resolveInstructionProfile(%q, %q) = %v, want %v", tt.provider, tt.model, got, tt.want)
			}
		})
	}
}

func TestDeveloperPresetCompletionRequestSetsResolvedProfile(t *testing.T) {
	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.5", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: testLayeredMessages(),
		Model:    " GrOk-4.5 ",
	})

	if got.InstructionProfile == nil {
		t.Fatal("InstructionProfile = nil, want resolved profile")
	}

	if *got.InstructionProfile != sharedllm.InstructionProfileSingleDeveloper {
		t.Fatalf("InstructionProfile = %v, want %v", *got.InstructionProfile, sharedllm.InstructionProfileSingleDeveloper)
	}

	if len(got.Messages) != len(testLayeredMessages()) {
		t.Fatalf("len(Messages) = %d, want canonical messages before preset adaptation", len(got.Messages))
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

func TestDeveloperChatCompletionStreamingPayloadParity(t *testing.T) {
	tests := []struct {
		name     string
		provider provider
		baseURL  string
		model    string
	}{
		{name: "google", provider: providerGoogleChatCompletions, baseURL: "https://generativelanguage.googleapis.com/v1beta/openai", model: "gemini-test"},
		{name: "moonshot", provider: providerMoonshotChatCompletions, baseURL: "https://api.moonshot.ai", model: goldenModelOverride},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			client := NewClient(tt.baseURL, "api-key", tt.model, "", 0, &ClientOptions{Provider: string(tt.provider)})
			req := &CompletionRequest{Messages: testLayeredMessages()}

			nonStream, err := client.buildChatCompletionParams(req, false)
			if err != nil {
				t.Fatalf("buildChatCompletionParams(non-stream) error = %v", err)
			}

			stream, err := client.buildChatCompletionParams(req, true)
			if err != nil {
				t.Fatalf("buildChatCompletionParams(stream) error = %v", err)
			}

			nonStreamSequence := chatInstructionWireSequence(t, nonStream)
			streamSequence := chatInstructionWireSequence(t, stream)

			if !reflect.DeepEqual(streamSequence, nonStreamSequence) {
				t.Fatalf("stream sequence mismatch:\n got = %#v\nwant = %#v", streamSequence, nonStreamSequence)
			}

			if len(nonStreamSequence) != 2 || nonStreamSequence[0].Role != messageRoleSystem || nonStreamSequence[1].Role != messageRoleUser {
				t.Fatalf("sequence = %#v, want system then user", nonStreamSequence)
			}

			assertInstructionWireLabelsOnce(t, nonStreamSequence)
		})
	}
}
