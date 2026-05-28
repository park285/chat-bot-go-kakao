package bot

import (
	"context"
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type stubHangangReporter struct {
	result string
	err    error
}

func (s *stubHangangReporter) Report(_ context.Context) (string, error) {
	return s.result, s.err
}

type stubHangangRuntime struct {
	replies []string
}

func (s *stubHangangRuntime) SendReplyWithPolicy(_ context.Context, _ *hangang.MessageMeta, message, _ string) bool {
	s.replies = append(s.replies, message)

	return true
}

func (s *stubHangangRuntime) SendLoggedFailureReply(
	ctx context.Context,
	meta *hangang.MessageMeta,
	logKey, detail, messageKey, failureLog string,
) {
	message := messageKey
	if messageKey == "bot.hangang.error" {
		message = "hangang_error"
	}

	s.SendReplyWithPolicy(ctx, meta, message, failureLog)
}

func TestHandleHangangCommand(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		hangang      hangang.Reporter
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

			runtime := &stubHangangRuntime{}
			meta := &hangang.MessageMeta{RoomID: "test-room"}
			hangang.Controller{
				Deps: hangang.Deps{
					Runtime:  runtime,
					Reporter: tc.hangang,
				},
			}.HandleHangangCommand(t.Context(), meta, parse.ParsedCommand{})

			if len(runtime.replies) != 1 {
				t.Fatalf("reply count = %d, want 1", len(runtime.replies))
			}

			if !strings.Contains(runtime.replies[0], tc.wantContains) {
				t.Fatalf("reply = %q, want substring %q", runtime.replies[0], tc.wantContains)
			}
		})
	}
}
