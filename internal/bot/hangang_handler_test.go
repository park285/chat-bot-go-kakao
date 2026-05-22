package bot

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type stubHangangReporter struct {
	result string
	err    error
}

func (s *stubHangangReporter) Report(_ context.Context) (string, error) {
	return s.result, s.err
}

func TestHandleHangangCommand(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		hangang      hangangReporter
		wantContains string
	}{
		{
			name:         "successful report",
			hangang:      &stubHangangReporter{result: "[한강 수온]\n선유 9.6°C"},
			wantContains: "선유 9.6",
		},
		{
			name:         "fetch error sends error message",
			hangang:      &stubHangangReporter{err: errors.New("api down")},
			wantContains: "hangang_error",
		},
		{
			name:         "nil reporter sends error message",
			hangang:      nil,
			wantContains: "hangang_error",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			svc := newTestService(t,
				&stubSessionStore{},
				&stubMemoryContextClient{},
				&stubPublisher{},
				&stubGenerator{reply: "ok"},
				replier,
				allowGuard{},
				nil,
				Options{
					CaptureTimeout: time.Second,
					Hangang:        tc.hangang,
				},
			)

			meta := &messageContext{roomID: "test-room"}
			(hangangController{svc}).handleHangangCommand(t.Context(), meta, parse.ParsedCommand{})

			if len(replier.messages) != 1 {
				t.Fatalf("reply count = %d, want 1", len(replier.messages))
			}

			if !strings.Contains(replier.messages[0], tc.wantContains) {
				t.Fatalf("reply = %q, want substring %q", replier.messages[0], tc.wantContains)
			}
		})
	}
}
