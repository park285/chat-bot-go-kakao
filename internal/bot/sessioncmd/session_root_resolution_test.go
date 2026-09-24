package sessioncmd

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestResolveActiveSession_RootUsesExplicitRoomUserSelection(t *testing.T) {
	catalog := &stubCatalogForResolve{activeSessionID: "SID-SELECTED"}
	repo := &stubMetadataRepoForResolve{metas: []session.SessionMetadata{{
		SessionID: "SID-SELECTED",
		RoomID:    testRoomID,
		UserID:    testUserID,
		ThreadID:  testOriginThread,
	}}}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("resolveActiveSession() error = %v", err)
	}

	if meta.ActiveSessionID != "SID-SELECTED" || meta.SessionOriginThreadID != testOriginThread {
		t.Fatalf("resolved root selection = (%q,%q), want explicit selected session", meta.ActiveSessionID, meta.SessionOriginThreadID)
	}

	if repo.threadHits != 0 {
		t.Fatalf("exact thread lookup calls = %d, want 0 for root selection", repo.threadHits)
	}
}

func TestResolveActiveSession_RootActiveMetadataFailureFailsClosed(t *testing.T) {
	catalog := &stubCatalogForResolve{activeSessionID: "SID-SELECTED"}
	repo := &stubMetadataRepoForResolve{getErr: errors.New("metadata unavailable")}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("resolveActiveSession() error = nil, want metadata failure")
	}

	if meta.ActiveSessionID != "" {
		t.Fatalf("ActiveSessionID = %q, want empty after failed metadata validation", meta.ActiveSessionID)
	}
}

func TestResolveActiveSession_RootWithoutSelectionCreatesRootSession(t *testing.T) {
	catalog := &stubCatalogForResolve{}
	repo := &stubMetadataRepoForResolve{}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("resolveActiveSession() error = %v", err)
	}

	if repo.upsertMeta == nil || !session.ValidateSessionID(meta.ActiveSessionID) || meta.ActiveSessionID != repo.upsertMeta.SessionID || repo.upsertMeta.ThreadID != "" {
		t.Fatalf("root session result = id %q metadata %#v", meta.ActiveSessionID, repo.upsertMeta)
	}
}

func TestResolveActiveSession_RootStaleSelectionCreatesRootSession(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "SID-STALE",
	}
	repo := &stubMetadataRepoForResolve{}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("resolveActiveSession() error = %v", err)
	}

	if repo.upsertMeta == nil || !session.ValidateSessionID(meta.ActiveSessionID) || meta.ActiveSessionID != repo.upsertMeta.SessionID || meta.ActiveSessionID == "SID-STALE" {
		t.Fatalf("ActiveSessionID = %q, want fresh root session", meta.ActiveSessionID)
	}
}
