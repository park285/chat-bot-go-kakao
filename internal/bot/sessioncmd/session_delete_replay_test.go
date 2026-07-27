package sessioncmd

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

//nolint:wsl_v5 // 두 명령 사이 failure injection 해제와 replay 순서를 인접하게 검증한다.
func TestHandleSessionDeleteRetryConvergesAfterCommitFailure(t *testing.T) {
	catalog := &retryDeleteCatalog{}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-COMMIT-RETRY", Seq: 1},
		},
	}
	coordinator := &stubSessionDeletionCoordinator{commitErr: errors.New("commit unavailable")}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})
	controller := Controller{Deps: svc.Deps()}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	command := parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"}

	controller.handleSessionDeleteCommand(t.Context(), meta, command)
	coordinator.commitErr = nil
	controller.handleSessionDeleteCommand(t.Context(), meta, command)

	if coordinator.prepareCalls != 2 || coordinator.commitCalls != 2 || coordinator.abortCalls != 0 || catalog.calls != 2 || repo.calls != 1 {
		t.Fatalf("retry convergence calls prepare=%d commit=%d abort=%d catalog=%d metadata=%d", coordinator.prepareCalls, coordinator.commitCalls, coordinator.abortCalls, catalog.calls, repo.calls)
	}
	assertDeleteReplies(t, replier.messages, "delete_retry_required", "deleted 1")
}

//nolint:wsl_v5 // 두 명령의 commit/metadata replay 순서를 인접하게 검증한다.
func TestHandleSessionDeleteRetryConvergesAfterMetadataFailure(t *testing.T) {
	catalog := &retryDeleteCatalog{}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-METADATA-RETRY", Seq: 1},
		},
		errs: []error{errors.New("metadata unavailable"), errors.New("metadata still unavailable")},
	}
	coordinator := &stubSessionDeletionCoordinator{}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})
	controller := Controller{Deps: svc.Deps()}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	command := parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"}

	controller.handleSessionDeleteCommand(t.Context(), meta, command)
	controller.handleSessionDeleteCommand(t.Context(), meta, command)

	if coordinator.prepareCalls != 2 || coordinator.commitCalls != 2 || coordinator.abortCalls != 0 || catalog.calls != 2 || repo.calls != 3 {
		t.Fatalf("metadata retry convergence calls prepare=%d commit=%d abort=%d catalog=%d metadata=%d", coordinator.prepareCalls, coordinator.commitCalls, coordinator.abortCalls, catalog.calls, repo.calls)
	}
	assertDeleteReplies(t, replier.messages, "delete_retry_required", "deleted 1")
}

func assertDeleteReplies(t *testing.T, got []string, want ...string) {
	t.Helper()

	if len(got) != len(want) {
		t.Fatalf("replies = %#v, want %#v", got, want)
	}

	for index := range want {
		if got[index] != want[index] {
			t.Fatalf("replies = %#v, want %#v", got, want)
		}
	}
}
