package sessioncmd

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testutil"
)

type failingUpsertRepo struct {
	stubMetadataRepoForNew
}

func (r *failingUpsertRepo) Upsert(context.Context, *session.SessionMetadata) error {
	return errors.New("db down")
}

func TestUpsertSessionMetadataBestEffortLogsWarnOnFailure(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))

	upsertSessionMetadataBestEffort(t.Context(), logger, &failingUpsertRepo{}, &session.SessionMetadata{
		RoomID:    "room-1",
		UserID:    "user-1",
		SessionID: "sid-1",
	})

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want single session_metadata_upsert_failed entry", entries)
	}

	entry := entries[0]
	if entry["msg"] != "session_metadata_upsert_failed" {
		t.Fatalf("msg = %#v, want session_metadata_upsert_failed", entry["msg"])
	}

	if entry["level"] != "WARN" {
		t.Fatalf("level = %#v, want WARN", entry["level"])
	}

	if entry["error"] != "db down" {
		t.Fatalf("error = %#v, want db down", entry["error"])
	}

	if entry["room"] != "room-1" || entry["user_id"] != "user-1" || entry["session_id"] != "sid-1" {
		t.Fatalf("attrs = %#v, want room/user_id/session_id", entry)
	}
}

func TestUpsertSessionMetadataBestEffortSucceedsWithoutLog(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	repo := &stubMetadataRepoForNew{}

	upsertSessionMetadataBestEffort(t.Context(), logger, repo, &session.SessionMetadata{SessionID: "sid-1"})

	if !repo.upsertCalled {
		t.Fatal("Upsert was not called")
	}

	if entries := testutil.DecodeJSONLogLines(t, buf.String()); len(entries) != 0 {
		t.Fatalf("log entries = %#v, want none on success", entries)
	}
}
