package question

import (
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestReplySettlementBehindHeldWriterFailsWithinWriteTimeout(t *testing.T) {
	db := statedbtest.Open(t)
	repository := usage.NewRepository(db)
	staged := usage.StagedReply{
		CanonicalMessageID: "message:held-writer", UserID: "user-held", RoomID: "room-held",
		ClientRequestID: "request-held", ReplyText: "answer", StorageText: "answer", TotalTokens: 7,
	}

	if _, err := repository.StageReply(t.Context(), staged); err != nil {
		t.Fatal(err)
	}

	logger := slog.New(slog.DiscardHandler)
	state := State{Usage: repository, WriteTimeout: 100 * time.Millisecond}
	meta := &types.MessageContext{CanonicalMessageID: staged.CanonicalMessageID, UserID: staged.UserID, RoomID: staged.RoomID}

	release, err := statedbtest.HoldWriter(t.Context(), t, db)
	if err != nil {
		t.Fatal(err)
	}

	start := time.Now()

	if state.MarkReplyDelivered(t.Context(), logger, meta) || state.ClearReply(t.Context(), logger, meta) {
		t.Fatal("reply settlement reported success behind a held state writer")
	}

	if elapsed := time.Since(start); elapsed > time.Second {
		t.Fatalf("reply settlement waited %v behind a held state writer, want the write timeout", elapsed)
	}

	release()

	if !state.MarkReplyDelivered(t.Context(), logger, meta) || !state.ClearReply(t.Context(), logger, meta) {
		t.Fatal("reply settlement failed after the writer was released")
	}

	reply, found, err := repository.LoadReply(t.Context(), staged.CanonicalMessageID)
	if err != nil || !found || !reply.Finalized {
		t.Fatalf("settled reply = %+v, found=%v, error=%v", reply, found, err)
	}
}
