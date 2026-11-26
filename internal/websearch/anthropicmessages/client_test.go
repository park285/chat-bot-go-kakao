package anthropicmessages

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"maps"
	"net/http"
	"net/http/httptest"
	"reflect"
	"strings"
	"syscall"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	testAPIKey = "sk-test-secret-key"
	testModel  = "deepseek-v4-flash"
	testQuery  = "오늘 서울 날씨"
)

const successResponse = `{
  "id": "msg_1", "type": "message", "role": "assistant", "model": "deepseek-v4-flash",
  "stop_reason": "end_turn",
  "content": [
    {"type": "server_tool_use", "id": "srvtoolu_1", "name": "web_search", "input": {"query": "서울 날씨"}},
    {"type": "web_search_tool_result", "tool_use_id": "srvtoolu_1", "content": [
      {"type": "web_search_result", "title": "기상청", "url": "https://www.weather.go.kr/", "encrypted_content": "x", "page_age": "1 hour ago"},
      {"type": "web_search_result", "title": "네이버 날씨", "url": "https://weather.naver.com/"}
    ]},
    {"type": "text", "text": "서울은 맑음 https://www.weather.go.kr/", "citations": []},
    {"type": "server_tool_use", "id": "srvtoolu_2", "name": "web_search", "input": {"query": "서울 기온"}},
    {"type": "web_search_tool_result", "tool_use_id": "srvtoolu_2", "content": [
      {"type": "web_search_result", "title": "기온", "url": "https://example.com/temp"}
    ]},
    {"type": "text", "text": "기온은 28도 https://example.com/temp"}
  ],
  "usage": {"input_tokens": 9000, "output_tokens": 120, "server_tool_use": {"web_search_requests": 2}}
}`

func newTestServer(t *testing.T, handler http.HandlerFunc) *httptest.Server {
	t.Helper()

	server := httptest.NewServer(handler)
	t.Cleanup(server.Close)

	return server
}

func newTestClient(t *testing.T, baseURL string, opts *Options) *Client {
	t.Helper()

	client, err := NewClient(baseURL, testAPIKey, testModel, opts)
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return client
}

func decodeRequestBody(t *testing.T, r *http.Request) map[string]any {
	t.Helper()

	var body map[string]any

	if err := jsonv2.UnmarshalRead(r.Body, &body); err != nil {
		t.Errorf("decode request body: %v", err)
	}

	return body
}

func writeJSON(t *testing.T, w http.ResponseWriter, status int, payload string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)

	if _, err := io.WriteString(w, payload); err != nil {
		t.Errorf("write response: %v", err)
	}
}

type fixtureEvent struct {
	Type         string         `json:"type"`
	Index        *int           `json:"index,omitzero"`
	Message      map[string]any `json:"message,omitzero"`
	ContentBlock map[string]any `json:"content_block,omitzero"`
	Delta        map[string]any `json:"delta,omitzero"`
	Usage        map[string]any `json:"usage,omitzero"`
}

func writeStream(t *testing.T, w http.ResponseWriter, message string) {
	t.Helper()

	var fixture struct {
		StopReason *string          `json:"stop_reason"`
		Content    []map[string]any `json:"content"`
		Usage      map[string]any   `json:"usage"`
	}

	if err := jsonv2.Unmarshal([]byte(message), &fixture); err != nil {
		t.Fatalf("decode fixture message: %v", err)
	}

	var stream strings.Builder

	emit := func(event fixtureEvent) {
		raw, err := jsonv2.Marshal(event)
		if err != nil {
			t.Fatalf("encode stream event: %v", err)
		}

		fmt.Fprintf(&stream, "event: %s\ndata: %s\n\n", event.Type, raw)
	}

	startUsage := map[string]any{}

	if input, ok := fixture.Usage["input_tokens"]; ok {
		startUsage["input_tokens"] = input
	}

	emit(fixtureEvent{Type: "message_start", Message: map[string]any{"role": "assistant", "content": []any{}, "usage": startUsage}})

	for index, block := range fixture.Content {
		text, isText := block["text"].(string)

		if block["type"] == blockTypeText && isText {
			start := make(map[string]any, len(block))
			maps.Copy(start, block)

			start["text"] = ""
			emit(fixtureEvent{Type: "content_block_start", Index: &index, ContentBlock: start})

			runes := []rune(text)
			for _, part := range []string{string(runes[:len(runes)/2]), string(runes[len(runes)/2:])} {
				emit(fixtureEvent{Type: "content_block_delta", Index: &index, Delta: map[string]any{"type": textDeltaType, "text": part}})
			}
		} else {
			emit(fixtureEvent{Type: "content_block_start", Index: &index, ContentBlock: block})
		}

		emit(fixtureEvent{Type: "content_block_stop", Index: &index})
		stream.WriteString(": keep-alive\n\n")
		emit(fixtureEvent{Type: "ping"})
	}

	emit(fixtureEvent{Type: "message_delta", Delta: map[string]any{"stop_reason": fixture.StopReason}, Usage: fixture.Usage})
	emit(fixtureEvent{Type: "message_stop"})

	w.Header().Set("Content-Type", "text/event-stream")

	if _, err := io.WriteString(w, stream.String()); err != nil {
		t.Errorf("write stream: %v", err)
	}
}

func assertRequestShape(t *testing.T, r *http.Request) {
	t.Helper()

	if r.Method != http.MethodPost || r.URL.Path != "/anthropic/v1/messages" {
		t.Errorf("request = %s %s, want POST /anthropic/v1/messages", r.Method, r.URL.Path)
	}

	for header, want := range map[string]string{
		"X-Api-Key":         testAPIKey,
		"Anthropic-Version": anthropicVersion,
		"Content-Type":      "application/json",
		"Accept":            "text/event-stream",
	} {
		if got := r.Header.Get(header); got != want {
			t.Errorf("header %s = %q, want %q", header, got, want)
		}
	}

	body := decodeRequestBody(t, r)

	if body["model"] != testModel || body["max_tokens"] != float64(defaultMaxTokens) {
		t.Errorf("model/max_tokens = %#v/%#v, want %q/%d", body["model"], body["max_tokens"], testModel, defaultMaxTokens)
	}

	if system, ok := body["system"].(string); !ok || strings.TrimSpace(system) == "" {
		t.Errorf("system = %#v, want non-empty system prompt", body["system"])
	}

	for field, want := range map[string]any{
		"thinking": map[string]any{"type": "disabled"},
		"stream":   true,
		"messages": []any{map[string]any{"role": "user", "content": testQuery}},
		"tools":    []any{map[string]any{"type": webSearchToolType, "name": webSearchToolName, "max_uses": float64(2)}},
	} {
		if !reflect.DeepEqual(body[field], want) {
			t.Errorf("%s = %#v, want %#v", field, body[field], want)
		}
	}
}

func TestGroundParsesSearchResponse(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
		assertRequestShape(t, r)
		writeStream(t, w, successResponse)
	})

	client := newTestClient(t, server.URL+"/anthropic/", &Options{MaxUses: 2})

	result, err := client.Ground(t.Context(), testQuery)
	if err != nil {
		t.Fatalf("Ground() error = %v", err)
	}

	wantBrief := "서울은 맑음 https://www.weather.go.kr/\n기온은 28도 https://example.com/temp"
	if result.Brief != wantBrief || result.SearchRequests != 2 || !result.Searched() {
		t.Fatalf("Ground() = %+v, want brief %q with 2 search requests", result, wantBrief)
	}

	wantURLs := []string{"https://www.weather.go.kr/", "https://weather.naver.com/", "https://example.com/temp"}
	if len(result.Sources) != len(wantURLs) {
		t.Fatalf("sources = %+v, want %d in order", result.Sources, len(wantURLs))
	}

	for i, want := range wantURLs {
		if result.Sources[i].URL != want {
			t.Fatalf("sources[%d] = %+v, want url %q", i, result.Sources[i], want)
		}
	}

	if result.Sources[0].Title != "기상청" {
		t.Fatalf("sources[0].Title = %q, want 기상청", result.Sources[0].Title)
	}
}

func TestGroundWithoutSearchReportsZeroRequests(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		writeStream(t, w, `{"stop_reason":"end_turn","content":[{"type":"text","text":"검색이 필요 없는 질문입니다."}],"usage":{"input_tokens":10,"output_tokens":5}}`)
	})

	result, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
	if err != nil {
		t.Fatalf("Ground() error = %v", err)
	}

	if result.SearchRequests != 0 || result.Searched() || len(result.Sources) != 0 || result.Brief == "" {
		t.Fatalf("Ground() = %+v, want brief without search", result)
	}
}

func TestGroundCountsServerToolUseWhenRequestsMissing(t *testing.T) {
	t.Parallel()

	for _, usage := range []string{`{}`, `{"server_tool_use":{}}`} {
		server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
			writeStream(t, w, `{"content":[
				{"type":"server_tool_use","id":"a","name":"web_search","input":{"query":"q"}},
				{"type":"web_search_tool_result","tool_use_id":"a","content":[{"type":"web_search_result","title":"t","url":"https://a.example/"}]},
				{"type":"server_tool_use","id":"b","name":"web_search","input":{"query":"q2"}},
				{"type":"text","text":"근거"}],"usage":`+usage+`}`)
		})

		result, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
		if err != nil {
			t.Fatalf("usage %s: Ground() error = %v", usage, err)
		}

		if result.SearchRequests != 2 || !result.Searched() {
			t.Fatalf("usage %s: Ground() = %+v, want 2 search requests counted from server_tool_use blocks", usage, result)
		}
	}
}

func TestGroundToolErrorWithoutTextFails(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		writeStream(t, w, `{"stop_reason":"end_turn","content":[
			{"type":"server_tool_use","id":"a","name":"web_search","input":{"query":"q"}},
			{"type":"web_search_tool_result","tool_use_id":"a","content":{"type":"web_search_tool_result_error","error_code":"max_uses_exceeded"}}],
			"usage":{"server_tool_use":{"web_search_requests":1}}}`)
	})

	_, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
	if !errors.Is(err, ErrSearchToolFailed) || !strings.Contains(err.Error(), "max_uses_exceeded") {
		t.Fatalf("Ground() error = %v, want ErrSearchToolFailed with error_code", err)
	}
}

func TestGroundToolErrorWithTextStillReturnsBrief(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		writeStream(t, w, `{"content":[
			{"type":"web_search_tool_result","tool_use_id":"a","content":{"type":"web_search_tool_result_error","error_code":"unavailable"}},
			{"type":"text","text":"검색 실패로 답변 불가"}],"usage":{"server_tool_use":{"web_search_requests":1}}}`)
	})

	result, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
	if err != nil {
		t.Fatalf("Ground() error = %v", err)
	}

	if result.Brief != "검색 실패로 답변 불가" || len(result.Sources) != 0 {
		t.Fatalf("Ground() = %+v, want text brief without sources", result)
	}
}

func TestGroundNon2xxExposesStatusAndTypeOnly(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name, body, want string
		status           int
	}{
		{name: "json", status: http.StatusUnauthorized, want: "anthropic messages status 401 type=authentication_error", body: `{"type":"error","error":{"type":"authentication_error","message":"invalid key sk-test-secret-key leaked"}}`},
		{name: "plain", status: http.StatusBadGateway, want: "anthropic messages status 502", body: "gateway exploded"},
		{name: "long", status: http.StatusTooManyRequests, want: "anthropic messages status 429", body: `{"error":{"type":"` + strings.Repeat("a", 1000) + `","message":"leaked"}}`},
	} {
		server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
			writeJSON(t, w, tc.status, tc.body)
		})

		_, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
		if err == nil {
			t.Fatalf("%s: Ground() error = nil, want status error", tc.name)
		}

		msg := err.Error()
		if msg != tc.want || !ai.IsProviderStatus(err, tc.status) || strings.Contains(msg, "leaked") || strings.Contains(msg, "exploded") || strings.Contains(msg, testAPIKey) {
			t.Fatalf("%s: Ground() error = %q, want %q without provider message, api key, or non-token type", tc.name, msg, tc.want)
		}
	}
}

func TestGroundRejectsOversizedBody(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "text/event-stream")

		_, writeErr := io.WriteString(w, "event: message_start\ndata: "+strings.Repeat("a", maxResponseBody)+"\n\n")
		if writeErr != nil && !errors.Is(writeErr, syscall.EPIPE) && !errors.Is(writeErr, syscall.ECONNRESET) {
			t.Errorf("write oversized event: %v", writeErr)
		}
	})

	_, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
	if !errors.Is(err, ErrResponseTooLarge) {
		t.Fatalf("Ground() error = %v, want ErrResponseTooLarge", err)
	}
}

func newBlockingServer(t *testing.T) *httptest.Server {
	t.Helper()

	release := make(chan struct{})

	server := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
		if _, err := io.Copy(io.Discard, r.Body); err != nil {
			t.Errorf("Copy() error = %v", err)
		}

		select {
		case <-release:
		case <-r.Context().Done():
		}

		writeStream(t, w, `{"content":[]}`)
	})

	t.Cleanup(func() { close(release) })

	return server
}

func TestGroundHonorsContextCancellation(t *testing.T) {
	t.Parallel()

	server := newBlockingServer(t)

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	_, err := newTestClient(t, server.URL, &Options{Timeout: time.Minute}).Ground(ctx, testQuery)
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("Ground() error = %v, want context deadline", err)
	}
}

func TestGroundAppliesOptionTimeout(t *testing.T) {
	t.Parallel()

	server := newBlockingServer(t)

	_, err := newTestClient(t, server.URL, &Options{Timeout: 50 * time.Millisecond, HTTPClient: &http.Client{}}).Ground(t.Context(), testQuery)
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("Ground() error = %v, want option timeout as context deadline", err)
	}
}

func TestNewClientResolvesEndpoint(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		baseURL string
		want    string
		wantErr bool
	}{
		{baseURL: "https://api.deepseek.com/anthropic", want: "https://api.deepseek.com/anthropic/v1/messages"},
		{baseURL: "https://api.deepseek.com/anthropic/", want: "https://api.deepseek.com/anthropic/v1/messages"},
		{baseURL: "https://api.example.com/v1", want: "https://api.example.com/v1/messages"},
		{baseURL: "https://api.example.com/v1/", want: "https://api.example.com/v1/messages"},
		{baseURL: " http://localhost:8080 ", want: "http://localhost:8080/v1/messages"},
		{baseURL: "https://api.example.com/v1/messages", want: "https://api.example.com/v1/messages"},
		{baseURL: "https://api.example.com/anthropic?x=1", wantErr: true},
		{baseURL: "https://api.example.com/anthropic#frag", wantErr: true},
		{baseURL: "ftp://api.example.com", wantErr: true},
		{baseURL: "api.example.com", wantErr: true},
		{baseURL: "", wantErr: true},
	} {
		client, err := NewClient(tc.baseURL, testAPIKey, testModel, nil)
		if tc.wantErr {
			if err == nil {
				t.Errorf("NewClient(%q) error = nil, want error", tc.baseURL)
			}

			continue
		}

		if err != nil {
			t.Errorf("NewClient(%q) error = %v", tc.baseURL, err)

			continue
		}

		if client.endpoint != tc.want {
			t.Errorf("NewClient(%q).endpoint = %q, want %q", tc.baseURL, client.endpoint, tc.want)
		}
	}
}

func TestNewClientRequiresKeyModelAndAppliesDefaults(t *testing.T) {
	t.Parallel()

	if _, err := NewClient("https://example.com", " ", testModel, nil); err == nil {
		t.Fatal("NewClient() with empty api key error = nil, want error")
	}

	if _, err := NewClient("https://example.com", testAPIKey, "", nil); err == nil {
		t.Fatal("NewClient() with empty model error = nil, want error")
	}

	client := newTestClient(t, "https://example.com", nil)
	if client.maxUses != defaultMaxUses || client.maxTokens != defaultMaxTokens || client.timeout != defaultTimeout {
		t.Fatalf("defaults = %d/%d/%s, want %d/%d/%s", client.maxUses, client.maxTokens, client.timeout, defaultMaxUses, defaultMaxTokens, defaultTimeout)
	}

	if client.http == nil || client.http.Timeout != defaultTimeout || client.logger == nil {
		t.Fatalf("client http/logger = %+v/%v, want default http client with timeout and discard logger", client.http, client.logger)
	}

	if _, err := client.Ground(t.Context(), "   "); err == nil {
		t.Fatal("Ground() error = nil, want empty query error")
	}
}

func TestGroundAccumulatesStreamUsageFromMessageDelta(t *testing.T) {
	t.Parallel()

	stream := "event: message_start\n" +
		`data: {"type":"message_start","message":{"content":[],"usage":{"input_tokens":10,"output_tokens":1}}}` + "\n\n" +
		"event: content_block_start\n" + `data: {"type":"content_block_start","index":0,"content_block":{"type":"text","text":""}}` + "\n\n" +
		"event: content_block_delta\n" + `data: {"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"근거"}}` + "\n\n" +
		"event: content_block_delta\n" + `data: {"type":"content_block_delta","index":0,"delta":{"type":"citations_delta","citation":{}}}` + "\n\n" +
		"event: message_delta\n" + `data: {"type":"message_delta","delta":{"stop_reason":"end_turn"},"usage":{"input_tokens":30,"output_tokens":7,"server_tool_use":{"web_search_requests":1}}}` + "\n\n" +
		"event: message_stop\n" + `data: {"type":"message_stop"}` + "\n\n"

	var decoded messagesResponse

	if err := readStream(strings.NewReader(stream), &decoded); err != nil {
		t.Fatalf("readStream() error = %v", err)
	}

	if decoded.StopReason != "end_turn" || len(decoded.Content) != 1 || decoded.Content[0].Text != "근거" {
		t.Fatalf("decoded = %+v, want one text block with stop reason", decoded)
	}

	if *decoded.Usage.InputTokens != 30 || *decoded.Usage.OutputTokens != 7 || *decoded.Usage.ServerToolUse.WebSearchRequests != 1 {
		t.Fatalf("usage = %+v, want final message_delta counters", decoded.Usage)
	}
}

func TestReadStreamAcceptsFramingPastEventLimitUntilStreamLimit(t *testing.T) {
	t.Parallel()

	const delta = "event: content_block_delta\n" + `data: {"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"a"}}` + "\n\n"

	streamOf := func(deltas int) string {
		return "event: message_start\n" + `data: {"type":"message_start","message":{"content":[],"usage":{"input_tokens":10}}}` + "\n\n" +
			"event: content_block_start\n" + `data: {"type":"content_block_start","index":0,"content_block":{"type":"text","text":""}}` + "\n\n" +
			strings.Repeat(delta, deltas) +
			"event: message_stop\n" + `data: {"type":"message_stop"}` + "\n\n"
	}

	withinFraming := maxResponseBody*3/2/len(delta) + 1

	var decoded messagesResponse

	if err := readStream(strings.NewReader(streamOf(withinFraming)), &decoded); err != nil || len(decoded.Content) != 1 || len(decoded.Content[0].Text) != withinFraming {
		t.Fatalf("readStream() = (%d blocks, %v), want %d bytes of text past the 1 MiB framing mark", len(decoded.Content), err, withinFraming)
	}

	var oversized messagesResponse

	if err := readStream(strings.NewReader(streamOf(maxStreamBody/len(delta)+1)), &oversized); !errors.Is(err, ErrResponseTooLarge) {
		t.Fatalf("readStream() error = %v, want ErrResponseTooLarge past the stream limit", err)
	}
}

func TestGroundRejectsBrokenStreams(t *testing.T) {
	t.Parallel()

	start := "event: message_start\n" + `data: {"type":"message_start","message":{"content":[],"usage":{"input_tokens":10}}}` + "\n\n"
	text := "event: content_block_start\n" + `data: {"type":"content_block_start","index":0,"content_block":{"type":"text","text":"partial"}}` + "\n\n"

	for _, tc := range []struct {
		name, stream string
		want         error
	}{
		{name: "missing message_stop", stream: start + text, want: ai.ErrStreamIncomplete},
		{name: "named error", stream: start + "event: error\n" + `data: {"type":"error","error":{"type":"overloaded_error","message":"leaked"}}` + "\n\n", want: ai.ErrStreamFailed},
		{name: "unnamed error frame", stream: `data: {"error":{"message":"leaked"}}` + "\n\n", want: ai.ErrStreamFailed},
		{name: "delta before block", stream: start + "event: content_block_delta\n" + `data: {"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"x"}}` + "\n\n", want: ai.ErrMalformedProviderEnvelope},
		{name: "invalid json", stream: start + "data: {not json\n\n", want: ai.ErrMalformedProviderEnvelope},
	} {
		server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
			w.Header().Set("Content-Type", "text/event-stream")

			if _, err := io.WriteString(w, tc.stream); err != nil {
				t.Errorf("write stream: %v", err)
			}
		})

		_, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
		if !errors.Is(err, tc.want) || strings.Contains(err.Error(), "leaked") || strings.Contains(err.Error(), "partial") {
			t.Fatalf("%s: Ground() error = %v, want %v without provider text", tc.name, err, tc.want)
		}
	}
}

func TestGroundRejectsNonStreamResponse(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")

		if _, err := io.WriteString(w, `{"content":[{"type":"text","text":"leaked"}],"usage":{"input_tokens":1,"output_tokens":1}}`); err != nil {
			t.Errorf("write body: %v", err)
		}
	})

	_, err := newTestClient(t, server.URL, nil).Ground(t.Context(), testQuery)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) || strings.Contains(err.Error(), "leaked") {
		t.Fatalf("Ground() error = %v, want malformed envelope without provider text", err)
	}
}

func TestReadStreamReportsUsageOnlyAfterMessageDelta(t *testing.T) {
	t.Parallel()

	start := "event: message_start\n" + `data: {"type":"message_start","message":{"content":[],"usage":{"input_tokens":25,"output_tokens":1}}}` + "\n\n"
	delta := "event: message_delta\n" + `data: {"type":"message_delta","delta":{"stop_reason":"end_turn"},"usage":{"input_tokens":25,"output_tokens":40}}` + "\n\n"
	failure := "event: error\n" + `data: {"type":"error","error":{"type":"overloaded_error"}}` + "\n\n"

	var provisional messagesResponse

	if err := readStream(strings.NewReader(start+failure), &provisional); !errors.Is(err, ai.ErrStreamFailed) {
		t.Fatalf("readStream() error = %v, want stream failure", err)
	}

	if provisional.Usage.InputTokens != nil || provisional.Usage.OutputTokens != nil {
		t.Fatalf("usage = %+v, want unreported usage before message_delta", provisional.Usage)
	}

	var final messagesResponse

	if err := readStream(strings.NewReader(start+delta), &final); !errors.Is(err, ai.ErrStreamIncomplete) {
		t.Fatalf("readStream() error = %v, want incomplete stream", err)
	}

	if final.Usage.OutputTokens == nil || *final.Usage.OutputTokens != 40 {
		t.Fatalf("usage = %+v, want message_delta usage", final.Usage)
	}
}
