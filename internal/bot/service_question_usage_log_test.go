//nolint:wsl_v5 // test fixture와 assertion을 인접하게 둔다.
package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgconn"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stageErrorOutbox struct {
	blockFailOutbox

	stageErr error
}

func (o stageErrorOutbox) StageReply(context.Context, usage.StagedReply) (usage.StagedReply, error) {
	return usage.StagedReply{}, o.stageErr
}

func TestStageQuestionReplySkipsUsageLogForThreadBindingError(t *testing.T) {
	for _, test := range []struct {
		name         string
		stageErr     error
		wantUsageLog bool
	}{
		{
			name:         "thread_binding_permanent_suppressed",
			stageErr:     fmt.Errorf("%w: %w", session.ErrThreadBindingConflict, &pgconn.PgError{Code: "PTB01"}),
			wantUsageLog: false,
		},
		{
			name:         "generic_error_still_logged",
			stageErr:     errors.New("database unavailable"),
			wantUsageLog: true,
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			var logs bytes.Buffer
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
			svc.logger = slog.New(slog.NewTextHandler(&logs, nil))
			svc.questionStatus = question.State{
				Usage:        stageErrorOutbox{stageErr: test.stageErr},
				WriteTimeout: time.Second,
			}

			meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "msg-stage-1"}

			if _, err := stageQuestionReply(t.Context(), svc, meta, usage.StagedReply{}); err == nil {
				t.Fatal("stageQuestionReply() error = nil, want stage failure")
			}

			gotUsageLog := strings.Contains(logs.String(), "question_usage_record_failed")
			if gotUsageLog != test.wantUsageLog {
				t.Fatalf("question_usage_record_failed logged = %v, want %v (logs: %s)", gotUsageLog, test.wantUsageLog, logs.String())
			}
		})
	}
}
