package sessioncmd

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestCreateSessionPublishesOnlyAfterMetadataCommit(t *testing.T) {
	db := statedbtest.Open(t)
	catalog := session.NewStateSessionCatalog(db, time.Hour)
	metadata := session.NewStateMetadataRepo(db)
	upsertStarted := make(chan struct{})
	allowCommit := make(chan struct{})
	repo := &stubMetadataRepoForNew{nextSeqVal: 1, upsertHook: func(md *session.SessionMetadata) error {
		close(upsertStarted)
		<-allowCommit

		return metadata.Upsert(t.Context(), md)
	}}
	meta := &types.MessageContext{RoomID: "room", UserID: "user"}
	controller := Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo}}
	done := make(chan error, 1)

	go func() {
		_, err := controller.createAndActivateSessionLocked(t.Context(), meta, "thread")
		done <- err
	}()

	select {
	case <-upsertStarted:
	case <-time.After(time.Second):
		close(allowCommit)
		t.Fatal("metadata upsert was not reached")
	}

	before, listErr := catalog.ListSessions(t.Context(), "room", "user", 5)
	active, activeErr := catalog.GetActiveSession(t.Context(), "room", "user")

	close(allowCommit)

	if err := <-done; err != nil {
		t.Fatal(err)
	}

	if listErr != nil || activeErr != nil || len(before) != 0 || active != "" {
		t.Fatalf("before commit: refs=%v active=%q errors=%v/%v", before, active, listErr, activeErr)
	}

	refs, err := catalog.ListSessions(t.Context(), "room", "user", 5)
	if err != nil || len(refs) != 1 || refs[0].SessionID != repo.upsertMeta.SessionID || meta.ActiveSessionID != repo.upsertMeta.SessionID {
		t.Fatalf("after commit: refs=%v active=%q metadata=%v error=%v", refs, meta.ActiveSessionID, repo.upsertMeta, err)
	}
}

func TestCreateSessionPublishFailureRetainsConfirmedMetadata(t *testing.T) {
	db := statedbtest.Open(t)
	repo := session.NewStateMetadataRepo(db)
	unavailable := session.NewStateSessionCatalog(nil, time.Hour)
	meta := &types.MessageContext{RoomID: "room", UserID: "user", ThreadID: "thread"}
	controller := Controller{Deps: Deps{Catalog: unavailable, MetadataRepo: repo}}
	_, sessionErr := controller.createAndActivateSessionLocked(t.Context(), meta, "thread")

	if sessionErr == nil || !strings.Contains(sessionErr.Error(), "publish new session") || meta.ActiveSessionID != "" {
		t.Fatalf("failed publication: active=%q err=%v", meta.ActiveSessionID, sessionErr)
	}

	md, sessionErr := repo.GetBySeq(t.Context(), "room", "user", 1)
	if sessionErr != nil {
		t.Fatal(sessionErr)
	}

	if err := controller.ResolveActiveSession(t.Context(), meta); err == nil || meta.ActiveSessionID != "" {
		t.Fatalf("unavailable publication: active=%q err=%v", meta.ActiveSessionID, err)
	}

	catalog := session.NewStateSessionCatalog(db, time.Hour)

	controller.Deps.Catalog = catalog

	if err := controller.ResolveActiveSession(t.Context(), meta); err != nil {
		t.Fatal(err)
	}

	refs, sessionErr := catalog.ListSessions(t.Context(), "room", "user", 5)
	if sessionErr != nil || len(refs) != 1 || refs[0].SessionID != md.SessionID || meta.ActiveSessionID != md.SessionID {
		t.Fatalf("recovered publication: refs=%v active=%q err=%v", refs, meta.ActiveSessionID, sessionErr)
	}
}
