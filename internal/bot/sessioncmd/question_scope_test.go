package sessioncmd

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestResolveQuestionSessionRootFailuresDoNotReuseActivePointer(t *testing.T) {
	for _, name := range []string{"missing_identity", "lookup_failure", "metadata_write_failure", "wrong_room", "wrong_user", "restore_failure"} {
		t.Run(name, func(t *testing.T) {
			catalog := &stubCatalogForResolve{activeSessionID: "other-active"}
			repo := &stubMetadataRepoForResolve{}
			meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ChatLogID: "root-question", ThreadID: "root-question", ThreadFromChatLogGraft: true}

			switch name {
			case "missing_identity":
				meta.ChatLogID = ""
			case "lookup_failure":
				repo.threadErr = errors.New("metadata unavailable")
			case "metadata_write_failure":
				repo.upsertErr = errors.New("metadata write failed")
			default:
				repo.byThread = &session.SessionMetadata{SessionID: "root-session", RoomID: testRoomID, UserID: testUserID, ThreadID: "root-question"}

				switch name {
				case "wrong_room":
					repo.byThread.RoomID = "other-room"
				case "wrong_user":
					repo.byThread.UserID = "other-user"
				case "restore_failure":
					catalog.setActiveErr = errors.New("active write failed")
				}
			}

			err := (Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo}}).ResolveQuestionSession(t.Context(), meta)
			if err == nil || meta.ActiveSessionID != "" {
				t.Fatalf("error=%v session=%q, want failed unresolved question", err, meta.ActiveSessionID)
			}

			if name == "missing_identity" && repo.threadHits != 0 {
				t.Fatal("missing identity queried metadata")
			}

			if name == "metadata_write_failure" && (catalog.deletedID != "" || catalog.setActiveID != "") {
				t.Fatalf("metadata failure published session: deleted=%q active=%q", catalog.deletedID, catalog.setActiveID)
			}
		})
	}
}

func TestResolveQuestionSessionObservedThreadWinsOutboundAndRoot(t *testing.T) {
	repo := &stubMetadataRepoForResolve{byThread: &session.SessionMetadata{SessionID: "observed-session", RoomID: testRoomID, UserID: testUserID, ThreadID: "observed"}}
	catalog := &stubCatalogForResolve{activeSessionID: "other-active"}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ObservedThreadID: "observed", ThreadID: "outbound", ChatLogID: "new-message", ThreadRepliesKnown: true, ThreadRepliesEnabled: false}

	if err := (Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo}}).ResolveQuestionSession(t.Context(), meta); err != nil {
		t.Fatal(err)
	}

	if meta.ActiveSessionID != "observed-session" || repo.threadID != "observed" {
		t.Fatalf("session=%q lookup=%q", meta.ActiveSessionID, repo.threadID)
	}
}
