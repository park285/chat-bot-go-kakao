package sessioncmd

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleSessionLoadCommand_Success(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: testOldSessionID}
	repo := &stubMetadataRepoForResolve{
		bySeq: &session.SessionMetadata{
			SessionID: testTargetSessionID,
			ThreadID:  "target-thread",
			Seq:       3,
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testWebhookThread, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "3"}

	(Controller{Deps: svc.Deps()}).HandleSessionLoadCommand(t.Context(), meta, parsed)

	if !catalog.setActiveCalled {
		t.Fatal("SetActiveSession was not called")
	}

	if catalog.setActiveID != testTargetSessionID {
		t.Fatalf("SetActiveSession called with %q, want %q", catalog.setActiveID, testTargetSessionID)
	}

	if meta.ActiveSessionID != testTargetSessionID {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, testTargetSessionID)
	}

	if meta.SessionOriginThreadID != "target-thread" {
		t.Fatalf("activeThreadID = %q, want immutable metadata origin", meta.SessionOriginThreadID)
	}

	wantBinding := (session.ThreadBinding{RoomID: testRoomID, UserID: testUserID, ThreadID: testWebhookThread, SessionID: testTargetSessionID})
	if repo.bound != wantBinding || repo.upsertCalled {
		t.Fatalf("binding = %#v, upsertCalled=%v, want durable alias without metadata mutation", repo.bound, repo.upsertCalled)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "loaded 3" {
		t.Fatalf("reply = %v, want [\"loaded 3\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_AlreadyCurrent(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: "SAME-SID"}
	repo := &stubMetadataRepoForResolve{
		bySeq: &session.SessionMetadata{SessionID: "SAME-SID", ThreadID: "old-thread", Seq: 1},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testNewThread, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "1"}

	(Controller{Deps: svc.Deps()}).HandleSessionLoadCommand(t.Context(), meta, parsed)

	if !catalog.setActiveCalled || catalog.setActiveID != "SAME-SID" {
		t.Fatalf("SetActiveSession state = called:%v id:%q", catalog.setActiveCalled, catalog.setActiveID)
	}

	if meta.SessionOriginThreadID != "old-thread" {
		t.Fatalf("activeThreadID = %q, want immutable metadata origin", meta.SessionOriginThreadID)
	}

	wantBinding := (session.ThreadBinding{RoomID: testRoomID, UserID: testUserID, ThreadID: testNewThread, SessionID: "SAME-SID"})
	if repo.bound != wantBinding || repo.upsertCalled {
		t.Fatalf("binding = %#v, upsertCalled=%v, want durable alias without metadata mutation", repo.bound, repo.upsertCalled)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "loaded 1" {
		t.Fatalf("reply = %v, want [\"loaded 1\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_InvalidNumber(t *testing.T) {
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      &stubCatalogForLoad{},
		metadataRepo: &stubMetadataRepoForResolve{},
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "abc"}

	(Controller{Deps: svc.Deps()}).HandleSessionLoadCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "invalid_number" {
		t.Fatalf("reply = %v, want [\"invalid_number\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_NotFound(t *testing.T) {
	repo := &stubMetadataRepoForResolve{
		seqErr: session.ErrMetadataNotFound,
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      &stubCatalogForLoad{},
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "99"}

	(Controller{Deps: svc.Deps()}).HandleSessionLoadCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "session_not_found" {
		t.Fatalf("reply = %v, want [\"session_not_found\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_MetadataRepoUnavailable(t *testing.T) {
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:    &stubCatalogForResolve{},
		irisClient: replier,
		messages:   sessionTestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "1"}

	(Controller{Deps: svc.Deps()}).HandleSessionLoadCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "session_unavailable" {
		t.Fatalf("reply = %v, want [\"session_unavailable\"]", replier.messages)
	}
}

// --- Phase 4: !세션 새로 / !세션 삭제 / !리셋 확장 테스트 ---

func TestHandleSessionNewCommand_Success(t *testing.T) {
	catalog := &stubCatalogForNew{}
	repo := &stubMetadataRepoForNew{nextSeqVal: 4}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionNew}

	(Controller{Deps: svc.Deps()}).HandleSessionNewCommand(t.Context(), meta, parsed)

	if !repo.upsertCalled {
		t.Fatal("Upsert was not called")
	}

	if repo.upsertMeta == nil || !session.ValidateSessionID(repo.upsertMeta.SessionID) || catalog.setActiveID != repo.upsertMeta.SessionID {
		t.Fatalf("published ID differs from metadata: active=%q metadata=%#v", catalog.setActiveID, repo.upsertMeta)
	}

	if meta.ActiveSessionID != repo.upsertMeta.SessionID {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, repo.upsertMeta.SessionID)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "new 4" {
		t.Fatalf("reply = %v, want [\"new 4\"]", replier.messages)
	}
}

func TestHandleSessionNewCommand_MetadataRepoUnavailable(t *testing.T) {
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: &stubCatalogForNew{}, irisClient: replier, messages: phase4TestMessages(t)})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).HandleSessionNewCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionNew})

	assertSingleReply(t, replier.messages, "session_unavailable")
}

// --- 삭제 테스트 스텁 ---

func TestHandleSessionDeleteCommand_Single(t *testing.T) {
	catalog := &stubCatalogForDelete{}
	repo := &stubMetadataRepoForDelete{
		bySeq: &session.SessionMetadata{SessionID: "SID-1", Seq: 1},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"}

	(Controller{Deps: svc.Deps()}).HandleSessionDeleteCommand(t.Context(), meta, parsed)

	if len(catalog.deletedIDs) != 1 || catalog.deletedIDs[0] != "SID-1" {
		t.Fatalf("deletedIDs = %v, want [SID-1]", catalog.deletedIDs)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "deleted 1" {
		t.Fatalf("reply = %v, want [\"deleted 1\"]", replier.messages)
	}
}

func TestHandleSessionDeleteCommand_HidesPinnedIndicator(t *testing.T) {
	catalog := &stubCatalogForDelete{}
	repo := &stubMetadataRepoForDelete{
		bySeq: &session.SessionMetadata{SessionID: "SID-P", Seq: 2, Pinned: true},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "2"}

	(Controller{Deps: svc.Deps()}).HandleSessionDeleteCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "deleted 2" {
		t.Fatalf("reply = %v, want [\"deleted 2\"]", replier.messages)
	}
}

func TestHandleSessionDeleteCommand_NotFound(t *testing.T) {
	catalog := &stubCatalogForDelete{}
	repo := &stubMetadataRepoForDelete{
		seqErr: session.ErrMetadataNotFound,
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "99"}

	(Controller{Deps: svc.Deps()}).HandleSessionDeleteCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "session_not_found" {
		t.Fatalf("reply = %v, want [\"session_not_found\"]", replier.messages)
	}
}

func TestHandleSessionDeleteCommand_InvalidInput(t *testing.T) {
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      &stubCatalogForDelete{},
		metadataRepo: &stubMetadataRepoForDelete{},
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "abc"}

	(Controller{Deps: svc.Deps()}).HandleSessionDeleteCommand(t.Context(), meta, parsed)

	assertSingleReply(t, replier.messages, "invalid_number")
}

func TestHandleSessionListCommand_ShowsAllSessionsWithoutPinnedIndicator(t *testing.T) {
	now := time.Date(2026, time.April, 6, 12, 34, 0, 0, time.UTC)
	catalog := &stubCatalogForList{
		activeSessionID: "SID-2",
		refs: []session.SessionRef{
			{SessionID: "SID-2", LastActivity: now},
			{SessionID: "SID-1", LastActivity: now.Add(-time.Minute)},
		},
	}
	repo := &stubMetadataRepoForDelete{
		metas: []session.SessionMetadata{
			{SessionID: "SID-2", Seq: 2, Preview: "두 번째 세션", Pinned: true},
			{SessionID: "SID-1", Seq: 1, Preview: "첫 번째 세션"},
		},
	}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:            catalog,
		metadataRepo:       repo,
		irisClient:         replier,
		messages:           phase4ListTestMessages(t),
		sessionMaxListSize: 20,
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).HandleSessionListCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionList})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if !strings.Contains(got, "[2] 두 번째 세션") || !strings.Contains(got, "[1] 첫 번째 세션") {
		t.Fatalf("reply %q should contain both sessions", got)
	}

	if strings.Contains(got, "← 현재") {
		t.Fatalf("reply %q should not contain active session indicator", got)
	}

	if strings.Contains(got, "📌") {
		t.Fatalf("reply %q should not contain pinned indicator", got)
	}
}

func TestParseDeleteSeqs(t *testing.T) {
	tests := []struct {
		input   string
		want    []int
		wantErr bool
	}{
		{"1", []int{1}, false},
		{"1 3 5", []int{1, 3, 5}, false},
		{"", nil, true},
		{"abc", nil, true},
		{"0", nil, true},
		{"-1", nil, true},
	}

	for _, tt := range tests {
		got, err := parseDeleteSeqs(tt.input)
		if (err != nil) != tt.wantErr {
			t.Errorf("parseDeleteSeqs(%q) error = %v, wantErr %v", tt.input, err, tt.wantErr)

			continue
		}

		if !tt.wantErr && len(got) != len(tt.want) {
			t.Errorf("parseDeleteSeqs(%q) = %v, want %v", tt.input, got, tt.want)
		}
	}
}

// --- resetSession 메타데이터 확장 테스트 ---

func TestResetSession_MetadataTurnCountReset(t *testing.T) {
	sessions := &stubSessionStore{}
	repo := &stubMetadataRepoForReset{}

	svc := newPartialServiceForTest(partialServiceForTest{sessions: sessions, metadataRepo: repo})
	meta := &types.MessageContext{
		RoomID:          testRoomID,
		UserID:          testUserID,
		ActiveSessionID: "SID-RESET",
	}

	if err := (Controller{Deps: svc.Deps()}).resetSession(t.Context(), meta); err != nil {
		t.Fatalf("resetSession() error = %v", err)
	}

	if !repo.resetTurnCountCalled {
		t.Fatal("ResetTurnCount was not called")
	}

	if repo.resetTurnCountID != "SID-RESET" {
		t.Fatalf("ResetTurnCount called with %q, want %q", repo.resetTurnCountID, "SID-RESET")
	}

	if sessions.resetCalls != 1 || sessions.resetSession != "SID-RESET" {
		t.Fatalf("Reset calls/session = %d/%q, want 1/%q", sessions.resetCalls, sessions.resetSession, "SID-RESET")
	}
}

func TestResetSession_NoMetadataWhenInactive(t *testing.T) {
	sessions := &stubSessionStore{}
	repo := &stubMetadataRepoForReset{}

	svc := newPartialServiceForTest(partialServiceForTest{sessions: sessions, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resetSession(t.Context(), meta); err == nil {
		t.Fatal("unresolved reset must fail closed")
	}

	if repo.resetTurnCountCalled {
		t.Fatal("ResetTurnCount should not be called when activeSessionID is empty")
	}
}

// --- Phase 5: !세션 핀/핀해제 테스트 ---

func TestHandleSessionPinCommand_Success(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 3, Pinned: false},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:          catalog,
		metadataRepo:     repo,
		userLocker:       locker,
		irisClient:       replier,
		messages:         phase5TestMessages(t),
		sessionMaxPinned: 10,
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandSessionPin, Prompt: "3"}

	(Controller{Deps: svc.Deps()}).HandleSessionPinCommand(t.Context(), meta, parsed)

	if !catalog.pinCalled {
		t.Fatal("PinSession was not called")
	}

	if catalog.pinnedID != "SID-PIN" {
		t.Fatalf("PinSession called with %q, want %q", catalog.pinnedID, "SID-PIN")
	}

	if !repo.setPinnedCalled || !repo.setPinnedValue {
		t.Fatal("SetPinned(true) was not called")
	}

	assertSingleReply(t, replier.messages, "pinned 3")
}

func TestHandleSessionPinCommand_AlreadyPinned(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 1, Pinned: true},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:          catalog,
		metadataRepo:     repo,
		userLocker:       locker,
		irisClient:       replier,
		messages:         phase5TestMessages(t),
		sessionMaxPinned: 10,
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).HandleSessionPinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionPin, Prompt: "1"})

	if !catalog.pinCalled || !repo.setPinnedCalled {
		t.Fatal("already-pinned session must reconcile both stores")
	}

	assertSingleReply(t, replier.messages, "pinned 1")
}

func TestHandleSessionPinCommand_CapReached(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		bySeq:          &session.SessionMetadata{SessionID: "SID-PIN", Seq: 5, Pinned: false},
		countPinnedVal: 10,
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:          catalog,
		metadataRepo:     repo,
		userLocker:       locker,
		irisClient:       replier,
		messages:         phase5TestMessages(t),
		sessionMaxPinned: 10,
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).HandleSessionPinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionPin, Prompt: "5"})

	assertSingleReply(t, replier.messages, "pinned_limit 10")
}

func TestHandleSessionUnpinCommand_Success(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		bySeq: &session.SessionMetadata{SessionID: "SID-UNPIN", Seq: 2},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase5TestMessages(t),
	})

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).HandleSessionUnpinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionUnpin, Prompt: "2"})

	if !catalog.unpinCalled {
		t.Fatal("UnpinSession was not called")
	}

	if !repo.setPinnedCalled || repo.setPinnedValue {
		t.Fatal("SetPinned(false) was not called")
	}

	assertSingleReply(t, replier.messages, "unpinned 2")
}

// --- Phase 6: model/temperature 테스트 스텁 ---
