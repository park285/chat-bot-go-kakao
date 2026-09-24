package sessioncmd

import (
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestCreateSessionPublishesOnlyAfterMetadataCommit(t *testing.T) {
	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true, DisableRetry: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(client.Close)

	catalog := session.NewValkeySessionCatalog(client, time.Hour)
	upsertStarted := make(chan struct{})
	allowCommit := make(chan struct{})
	repo := &stubMetadataRepoForNew{
		nextSeqVal: 1,
		upsertHook: func(*session.SessionMetadata) error {
			close(upsertStarted)
			<-allowCommit

			return nil
		},
	}
	meta := &types.MessageContext{RoomID: "room", UserID: "user"}
	controller := Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo}}
	done := make(chan error, 1)

	go func() {
		_, createErr := controller.createAndActivateSessionLocked(t.Context(), meta, "thread")
		done <- createErr
	}()

	select {
	case <-upsertStarted:
	case <-time.After(time.Second):
		close(allowCommit)
		t.Fatal("metadata upsert was not reached")
	}

	indexKey := memoryv2.SessionIndexKey(meta.RoomID, meta.UserID)
	if server.Exists(indexKey) {
		close(allowCommit)
		t.Fatal("session index was visible before metadata commit")
	}

	active, err := catalog.GetActiveSession(t.Context(), meta.RoomID, meta.UserID)
	if err != nil || active != "" {
		close(allowCommit)
		t.Fatalf("active pointer before commit = %q, %v", active, err)
	}

	close(allowCommit)

	if createErr := <-done; createErr != nil {
		t.Fatal(createErr)
	}

	refs, err := catalog.ListSessions(t.Context(), meta.RoomID, meta.UserID, 5)
	if err != nil || len(refs) != 1 || refs[0].SessionID != repo.upsertMeta.SessionID || meta.ActiveSessionID != repo.upsertMeta.SessionID {
		t.Fatalf("published session mismatch: refs=%v meta=%q stored=%v err=%v", refs, meta.ActiveSessionID, repo.upsertMeta, err)
	}
}

func TestCreateSessionPublishFailureRetainsConfirmedMetadata(t *testing.T) {
	catalog := session.NewValkeySessionCatalog(nil, time.Hour)
	repo := &stubMetadataRepoForNew{nextSeqVal: 1}
	meta := &types.MessageContext{RoomID: "room", UserID: "user"}
	_, err := (Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo}}).createAndActivateSessionLocked(t.Context(), meta, "thread")

	if err == nil || !strings.Contains(err.Error(), "publish new session") {
		t.Fatalf("publish error = %v", err)
	}

	if !repo.upsertCalled || repo.upsertMeta == nil || repo.upsertMeta.SessionID == "" || repo.deletedID != "" || meta.ActiveSessionID != "" {
		t.Fatalf("confirmed metadata was lost or session activated: repo=%+v active=%q", repo, meta.ActiveSessionID)
	}

	repo.byThread = repo.upsertMeta

	failedRead := &types.MessageContext{RoomID: "room", UserID: "user", ThreadID: "thread"}

	if resolveErr := (Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo}}).ResolveActiveSession(t.Context(), failedRead); resolveErr == nil || failedRead.ActiveSessionID != "" {
		t.Fatalf("persistent Valkey failure appeared successful: session=%q err=%v", failedRead.ActiveSessionID, resolveErr)
	}

	assertExplicitReceiptRepublishes(t, repo)
}

func assertExplicitReceiptRepublishes(t *testing.T, repo *stubMetadataRepoForNew) {
	t.Helper()

	server := miniredis.RunT(t)

	client, clientErr := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true, DisableRetry: true})
	if clientErr != nil {
		t.Fatal(clientErr)
	}

	t.Cleanup(client.Close)

	recoveredCatalog := session.NewValkeySessionCatalog(client, time.Hour)
	recovered := &types.MessageContext{RoomID: "room", UserID: "user", ThreadID: "thread"}

	if resolveErr := (Controller{Deps: Deps{Catalog: recoveredCatalog, MetadataRepo: repo}}).ResolveActiveSession(t.Context(), recovered); resolveErr != nil {
		t.Fatal(resolveErr)
	}

	refs, listErr := recoveredCatalog.ListSessions(t.Context(), "room", "user", 5)
	if listErr != nil || len(refs) != 1 || refs[0].SessionID != repo.upsertMeta.SessionID || recovered.ActiveSessionID != repo.upsertMeta.SessionID {
		t.Fatalf("metadata receipt did not restore same index ID: refs=%v active=%q err=%v", refs, recovered.ActiveSessionID, listErr)
	}

	if repo.deletedID != "" || !session.ValidateSessionID(recovered.ActiveSessionID) {
		t.Fatalf("metadata receipt lost during recovery: repo=%+v", repo)
	}
}
