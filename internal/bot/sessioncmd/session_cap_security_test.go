package sessioncmd

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestCreateAndActivateSessionChecksMaxCountBeforeMetadataGrowth_ee71bffa(t *testing.T) {
	t.Parallel()

	catalog := &stubCatalogForNew{
		refs: []session.SessionRef{
			{SessionID: "01HX0000000000000000000000"},
			{SessionID: "01HX0000000000000000000001"},
		},
	}
	repo := &stubMetadataRepoForNew{nextSeqVal: 3}
	controller := Controller{Deps: Deps{
		Catalog:         catalog,
		MetadataRepo:    repo,
		Messages:        phase4TestMessages(t),
		SessionMaxCount: 2,
	}}
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	_, err := controller.createAndActivateSessionLocked(t.Context(), meta, meta.SessionThreadKey())
	if err == nil {
		t.Fatal("createAndActivateSessionLocked() error = nil, want session count limit")
	}

	if repo.nextHits != 0 {
		t.Fatalf("NextSeq calls = %d, want 0 before metadata growth", repo.nextHits)
	}

	if catalog.createHits != 0 {
		t.Fatalf("CreateSession calls = %d, want 0 when max count is reached", catalog.createHits)
	}

	if catalog.listLimit != 2 {
		t.Fatalf("ListSessions limit = %d, want max count 2", catalog.listLimit)
	}
}
