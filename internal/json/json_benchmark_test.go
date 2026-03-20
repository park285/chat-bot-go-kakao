package json_test

import (
	"encoding/json"
	"fmt"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type benchmarkPayload struct {
	name     string
	value    any
	raw      []byte
	newValue func() any
}

func BenchmarkMarshalRepresentativePayloads(b *testing.B) {
	for _, payload := range benchmarkPayloads() {
		runMarshalBenchmark(b, payload.name+"/jsonx", payload.value, jsonx.Marshal)
		runMarshalBenchmark(b, payload.name+"/stdlib", payload.value, json.Marshal)
	}
}

func BenchmarkUnmarshalRepresentativePayloads(b *testing.B) {
	for _, payload := range benchmarkPayloads() {
		runUnmarshalBenchmark(b, payload.name+"/jsonx", payload.raw, payload.newValue, jsonx.Unmarshal)
		runUnmarshalBenchmark(b, payload.name+"/stdlib", payload.raw, payload.newValue, json.Unmarshal)
	}
}

func benchmarkPayloads() []benchmarkPayload {
	now := time.Unix(1_742_176_800, 0).UTC()

	return []benchmarkPayload{
		mustBenchmarkPayload("webhook_request", benchmarkWebhookRequest(), func() any { return &webhook.WebhookRequest{} }),
		mustBenchmarkPayload("memory_context_response", benchmarkContextResponse(now), func() any { return &memorytransport.ContextResponse{} }),
		mustBenchmarkPayload("session_history", benchmarkSession(now), func() any { return &session.Session{} }),
	}
}

func mustBenchmarkPayload(name string, value any, newFn func() any) benchmarkPayload {
	raw, err := json.Marshal(value)
	if err != nil {
		panic(err)
	}

	return benchmarkPayload{
		name:     name,
		value:    value,
		raw:      raw,
		newValue: newFn,
	}
}

func runMarshalBenchmark(b *testing.B, name string, value any, marshal func(any) ([]byte, error)) {
	b.Helper()

	b.Run(name, func(b *testing.B) {
		b.ReportAllocs()

		for range b.N {
			if _, err := marshal(value); err != nil {
				b.Fatal(err)
			}
		}
	})
}

func runUnmarshalBenchmark(b *testing.B, name string, raw []byte, newValue func() any, unmarshal func([]byte, any) error) {
	b.Helper()

	b.Run(name, func(b *testing.B) {
		b.ReportAllocs()

		for range b.N {
			target := newValue()
			if err := unmarshal(raw, target); err != nil {
				b.Fatal(err)
			}
		}
	})
}

func benchmarkWebhookRequest() webhook.WebhookRequest {
	threadScope := 2

	return webhook.WebhookRequest{
		Text:        "안녕하세요. 오늘 방송 시간 알려줘.",
		Room:        "room-1",
		Sender:      "user-1",
		UserID:      "user-1",
		Route:       "kakao",
		MessageID:   "message-123",
		ChatLogID:   "chatlog-456",
		RoomType:    "group",
		RoomLinkID:  "room-link-789",
		SourceLogID: 9001,
		ThreadID:    "12345",
		ThreadScope: &threadScope,
	}
}

func benchmarkContextResponse(now time.Time) memorytransport.ContextResponse {
	return memorytransport.ContextResponse{
		Personal: memorytransport.SearchBlock{
			Hits: []memorytransport.SearchHit{
				{ID: "mem-1", Score: 0.91},
				{ID: "mem-2", Score: 0.88},
				{ID: "mem-3", Score: 0.79},
			},
			Records: []memorytransport.Record{
				record("mem-1", now, 960),
				record("mem-2", now.Add(-time.Hour), 1024),
				record("mem-3", now.Add(-2*time.Hour), 1152),
			},
		},
		Knowledge: memorytransport.SearchBlock{
			Hits: []memorytransport.SearchHit{
				{ID: "know-1", Score: 0.73},
				{ID: "know-2", Score: 0.67},
			},
			Records: []memorytransport.Record{
				record("know-1", now.Add(-24*time.Hour), 1408),
				record("know-2", now.Add(-48*time.Hour), 1664),
			},
		},
	}
}

func benchmarkSession(now time.Time) session.Session {
	turns := make([]session.Turn, 0, 16)

	for i := range 16 {
		role := "user"

		if i%2 == 1 {
			role = "assistant"
		}

		turns = append(turns, session.Turn{
			Role:      role,
			Content:   fmt.Sprintf("turn-%02d %s", i, repeatedText(420+i*8)),
			CreatedAt: now.Add(time.Duration(i) * time.Minute),
		})
	}

	return session.Session{Turns: turns}
}

func record(id string, now time.Time, bodyLen int) memorytransport.Record {
	return memorytransport.Record{
		ID:         id,
		Title:      "memory title " + id,
		Summary:    repeatedText(bodyLen / 4),
		Body:       repeatedText(bodyLen),
		Importance: 0.85,
		CreatedAt:  now,
		UpdatedAt:  now.Add(5 * time.Minute),
	}
}

func repeatedText(length int) string {
	if length <= 0 {
		return ""
	}

	base := "broadcast memory profile context "

	out := make([]byte, 0, length)
	for len(out) < length {
		remaining := length - len(out)
		if remaining >= len(base) {
			out = append(out, base...)
			continue
		}

		out = append(out, base[:remaining]...)
	}

	return string(out)
}
