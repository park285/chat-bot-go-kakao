package sessioncmd

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

type failingPinMetadataRepo struct {
	stubMetadataRepoForPin

	fail bool
}

func (r *failingPinMetadataRepo) SetPinned(_ context.Context, _ string, pinned bool) error {
	if r.fail {
		return errors.New("injected transient PostgreSQL failure")
	}

	r.bySeq.Pinned = pinned

	return nil
}

func TestUnpinMetadataFailureCanRepinBeforeExpiry(t *testing.T) {
	testPinFailureRecovery(t, false)
}

func TestPinRepairsExistingStalePinnedMetadata(t *testing.T) {
	testPinFailureRecovery(t, true)
}

func testPinFailureRecovery(t *testing.T, staleMetadata bool) {
	t.Helper()

	redis := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{redis.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(client.Close)

	catalog := session.NewValkeySessionCatalog(client, time.Minute)

	sid, err := session.NewSessionID()
	if err != nil {
		t.Fatal(err)
	}

	key := memoryv2.SessionBundleKeys(sid)[0]
	if err := redis.Set(key, "synthetic session state"); err != nil {
		t.Fatal(err)
	}

	if err := catalog.PinSession(t.Context(), sid); err != nil {
		t.Fatal(err)
	}

	repo := &failingPinMetadataRepo{fail: true}

	repo.bySeq = &session.SessionMetadata{SessionID: sid, Seq: 1, Pinned: true}

	reply := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo, userLocker: &fakeLocker{}, irisClient: reply, messages: phase5TestMessages(t), sessionMaxPinned: 10})
	controller := Controller{Deps: svc.Deps()}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	controller.handleSessionUnpinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionUnpin, Prompt: "1"})
	assertSingleReply(t, reply.messages, "session_unavailable")

	if !repo.bySeq.Pinned || redis.TTL(key) != 0 {
		t.Fatal("failed metadata update must leave the session pinned")
	}

	if staleMetadata {
		if err := catalog.UnpinSession(t.Context(), sid); err != nil {
			t.Fatal(err)
		}
	} else {
		redis.FastForward(2 * time.Minute)

		if !redis.Exists(key) {
			t.Fatal("failed unpin must preserve the original pinned data")
		}
	}

	repo.fail = false
	reply.messages = nil

	controller.handleSessionPinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionPin, Prompt: "1"})
	assertSingleReply(t, reply.messages, "pinned 1")
	redis.FastForward(2 * time.Minute)

	if !redis.Exists(key) {
		t.Fatal("confirmed pinned session expired after reconciliation")
	}
}

func TestPinMetadataFailureReportsFailureAndConvergesOnRetry(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &failingPinMetadataRepo{fail: true}

	repo.bySeq = &session.SessionMetadata{SessionID: "SID-RETRY", Seq: 1}

	reply := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, userLocker: &fakeLocker{},
		irisClient: reply, messages: phase5TestMessages(t), sessionMaxPinned: 10,
	})
	controller := Controller{Deps: svc.Deps()}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	command := parse.ParsedCommand{Kind: parse.CommandSessionPin, Prompt: "1"}
	controller.handleSessionPinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "session_unavailable")

	if !catalog.pinCalled || repo.bySeq.Pinned {
		t.Fatal("metadata failure must not be reported as committed")
	}

	repo.fail = false
	reply.messages = nil

	controller.handleSessionPinCommand(t.Context(), meta, command)
	assertSingleReply(t, reply.messages, "pinned 1")

	if !repo.bySeq.Pinned {
		t.Fatal("retry did not reconcile pin metadata")
	}
}
