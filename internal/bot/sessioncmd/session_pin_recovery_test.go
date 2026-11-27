package sessioncmd

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestPinCommandsPreserveContextWhenTransactionFails(t *testing.T) {
	db := statedbtest.Open(t)
	catalog := session.NewStateSessionCatalog(db, time.Hour)
	repo := session.NewStateMetadataRepo(db)

	sid, idErr := session.NewSessionID()
	if idErr != nil {
		t.Fatal(idErr)
	}

	if err := repo.Upsert(t.Context(), &session.SessionMetadata{SessionID: sid, RoomID: testRoomID, UserID: testUserID, Seq: 1}); err != nil {
		t.Fatal(err)
	}

	statedbtest.Exec(t, db, `INSERT INTO session_context_parts(session_id,part,body,expires_at) VALUES (?1,'state','{}',?2)`, sid, time.Now().Add(5*time.Minute).UnixMilli())

	reply := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo, userLocker: &fakeLocker{}, irisClient: reply, messages: phase5TestMessages(t), sessionMaxPinned: 1})
	controller := Controller{Deps: svc.Deps()}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	command := parse.ParsedCommand{Prompt: "1"}
	controller.HandleSessionPinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "pinned 1")

	statedbtest.Exec(t, db, `CREATE TRIGGER test_pin_persistence BEFORE UPDATE OF expires_at ON session_context_parts WHEN NEW.expires_at IS NOT NULL
BEGIN SELECT RAISE(ABORT, 'test pin persistence'); END`)

	reply.messages = nil

	controller.HandleSessionUnpinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "session_unavailable")

	md, idErr := repo.GetBySeq(t.Context(), testRoomID, testUserID, 1)
	if idErr != nil || !md.Pinned {
		t.Fatalf("failed unpin changed metadata: %v, %v", md, idErr)
	}

	var persistent bool

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT expires_at IS NULL FROM session_context_parts WHERE session_id=?1`, sid).Scan(&persistent); err != nil || !persistent {
		t.Fatalf("failed unpin changed retention: %v, %v", persistent, err)
	}

	statedbtest.Exec(t, db, `DROP TRIGGER test_pin_persistence`)

	reply.messages = nil

	controller.HandleSessionUnpinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "unpinned 1")

	md, idErr = repo.GetBySeq(t.Context(), testRoomID, testUserID, 1)
	if idErr != nil || md.Pinned {
		t.Fatalf("retried unpin did not commit metadata: %v, %v", md, idErr)
	}

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT expires_at > ?2 FROM session_context_parts WHERE session_id=?1`, sid, time.Now().UnixMilli()).Scan(&persistent); err != nil || !persistent {
		t.Fatalf("retried unpin did not restore expiry: %v, %v", persistent, err)
	}
}
