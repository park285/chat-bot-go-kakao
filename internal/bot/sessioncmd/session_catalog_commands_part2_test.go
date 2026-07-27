package sessioncmd

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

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
}

func TestResetSession_NoMetadataWhenInactive(t *testing.T) {
	sessions := &stubSessionStore{}
	repo := &stubMetadataRepoForReset{}

	svc := newPartialServiceForTest(partialServiceForTest{sessions: sessions, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resetSession(t.Context(), meta); err != nil {
		t.Fatalf("resetSession() error = %v", err)
	}

	if repo.resetTurnCountCalled {
		t.Fatal("ResetTurnCount should not be called when activeSessionID is empty")
	}
}

// --- Phase 5: !세션 핀/핀해제 테스트 ---

func TestHandleSessionPinCommand_Success(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 3, Pinned: false},
		},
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

	(Controller{Deps: svc.Deps()}).handleSessionPinCommand(t.Context(), meta, parsed)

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
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 1, Pinned: true},
		},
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

	(Controller{Deps: svc.Deps()}).handleSessionPinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionPin, Prompt: "1"})

	if catalog.pinCalled {
		t.Fatal("PinSession should not be called for already-pinned session")
	}

	assertSingleReply(t, replier.messages, "pinned 1")
}

func TestHandleSessionPinCommand_CapReached(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 5, Pinned: false},
		},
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

	(Controller{Deps: svc.Deps()}).handleSessionPinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionPin, Prompt: "5"})

	assertSingleReply(t, replier.messages, "pinned_limit 10")
}

func TestHandleSessionUnpinCommand_Success(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-UNPIN", Seq: 2},
		},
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

	(Controller{Deps: svc.Deps()}).handleSessionUnpinCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionUnpin, Prompt: "2"})

	if !catalog.unpinCalled {
		t.Fatal("UnpinSession was not called")
	}

	if !repo.setPinnedCalled || repo.setPinnedValue {
		t.Fatal("SetPinned(false) was not called")
	}

	assertSingleReply(t, replier.messages, "unpinned 2")
}

// --- Phase 6: model/temperature 테스트 스텁 ---
