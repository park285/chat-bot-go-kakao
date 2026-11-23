package sessioncmd

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func TestPinCommandsPreserveContextWhenTransactionFails(t *testing.T) {
	pool := migrateddb.New(t)
	catalog := session.NewPGSessionCatalog(pool, time.Hour)
	repo := session.NewPGMetadataRepo(pool)

	sid, idErr := session.NewSessionID()
	if idErr != nil {
		t.Fatal(idErr)
	}

	if err := repo.Upsert(t.Context(), &session.SessionMetadata{SessionID: sid, RoomID: testRoomID, UserID: testUserID, Seq: 1}); err != nil {
		t.Fatal(err)
	}

	if _, err := pool.Exec(t.Context(), `INSERT INTO session_context_parts(session_id,part,body,expires_at) VALUES ($1,'state','{}',now() + interval '5 minutes')`, sid); err != nil {
		t.Fatal(err)
	}

	reply := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo, userLocker: &fakeLocker{}, irisClient: reply, messages: phase5TestMessages(t), sessionMaxPinned: 1})
	controller := Controller{Deps: svc.Deps()}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	command := parse.ParsedCommand{Prompt: "1"}
	controller.HandleSessionPinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "pinned 1")

	if _, err := pool.Exec(t.Context(), `ALTER TABLE session_context_parts ADD CONSTRAINT test_pin_persistence CHECK (expires_at IS NULL)`); err != nil {
		t.Fatal(err)
	}

	reply.messages = nil

	controller.HandleSessionUnpinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "session_unavailable")

	md, idErr := repo.GetBySeq(t.Context(), testRoomID, testUserID, 1)
	if idErr != nil || !md.Pinned {
		t.Fatalf("failed unpin changed metadata: %v, %v", md, idErr)
	}

	var persistent bool

	if err := pool.QueryRow(t.Context(), `SELECT expires_at IS NULL FROM session_context_parts WHERE session_id=$1`, sid).Scan(&persistent); err != nil || !persistent {
		t.Fatalf("failed unpin changed retention: %v, %v", persistent, err)
	}

	if _, err := pool.Exec(t.Context(), `ALTER TABLE session_context_parts DROP CONSTRAINT test_pin_persistence`); err != nil {
		t.Fatal(err)
	}

	reply.messages = nil

	controller.HandleSessionUnpinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "unpinned 1")

	md, idErr = repo.GetBySeq(t.Context(), testRoomID, testUserID, 1)
	if idErr != nil || md.Pinned {
		t.Fatalf("retried unpin did not commit metadata: %v, %v", md, idErr)
	}

	if err := pool.QueryRow(t.Context(), `SELECT expires_at > now() FROM session_context_parts WHERE session_id=$1`, sid).Scan(&persistent); err != nil || !persistent {
		t.Fatalf("retried unpin did not restore expiry: %v, %v", persistent, err)
	}
}
