package app

import (
	"net/http"
	"testing"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func assertGroundedImageGenerationTool(t *testing.T, body map[string]any) {
	t.Helper()

	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single image_generation tool", body["tools"])
	}

	tool, ok := tools[0].(map[string]any)
	if !ok || tool["type"] != "image_generation" {
		t.Fatalf("tool = %#v, want image_generation", tools[0])
	}
}

func assertGroundedImageVisibleTextInstructions(t *testing.T, body map[string]any) {
	t.Helper()

	instructions, ok := body["instructions"].(string)
	if !ok {
		t.Fatalf("instructions = %#v, want string", body["instructions"])
	}

	assertAppPromptContainsAll(t, "image generation instructions", instructions, []string{
		"The visible text contract is a hard constraint.",
		"Preserve allowed visible text exactly during prompt revision or optimization.",
		"Add only allowed visible text",
	})
}

func writeCLIProxyTextResponse(t *testing.T, w http.ResponseWriter, text string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	encodedText, err := jsonx.Marshal(text)
	if err != nil {
		t.Fatalf("json.Marshal(text) error = %v", err)
	}

	body := `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":` + string(encodedText) + `,"annotations":[]}]}]}`

	if _, err := w.Write([]byte(body)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}
}

func writeCLIProxyImageSSE(t *testing.T, w http.ResponseWriter, model, imageB64 string) {
	t.Helper()

	w.Header().Set("Content-Type", "text/event-stream")
	w.Header().Set("Cache-Control", "no-cache")

	flusher, ok := w.(http.Flusher)
	if !ok {
		t.Fatal("response writer does not implement http.Flusher")
	}

	if _, err := w.Write([]byte(
		"event: response.output_item.done\n" +
			"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"" + imageB64 + "\"}}\n\n" +
			"event: response.completed\n" +
			"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"" + model + "\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"" + imageB64 + "\"}]}}\n\n",
	)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}

	flusher.Flush()
}
