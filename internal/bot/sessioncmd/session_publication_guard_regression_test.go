package sessioncmd

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type publicationGuardStub struct {
	err     error
	checked []string
}

func (g *publicationGuardStub) CheckSessionReplyAllowed(_ context.Context, sessionID string) error {
	g.checked = append(g.checked, sessionID)

	return g.err
}

func (*publicationGuardStub) PrepareSessionDeletion(context.Context, string) error { return nil }
func (*publicationGuardStub) CommitSessionDeletion(context.Context, string) error  { return nil }
func (*publicationGuardStub) AbortSessionDeletion(context.Context, string) error   { return nil }

type publicationCountingCatalog struct {
	*stubCatalogForResolve

	creates int
	sets    int
}

func (c *publicationCountingCatalog) CreateSession(ctx context.Context, roomID, userID, threadID, sessionID string) (session.SessionRef, error) {
	c.creates++

	return c.stubCatalogForResolve.CreateSession(ctx, roomID, userID, threadID, sessionID)
}

func (c *publicationCountingCatalog) SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error {
	c.sets++

	return c.stubCatalogForResolve.SetActiveSession(ctx, roomID, userID, sessionID)
}

func TestSessionPublicationGuardErrorDoesNotPublish(t *testing.T) {
	guardErr := errors.New("injected deletion marker lookup failure")

	const sessionID = "SID-GUARD-TARGET"

	for _, test := range []struct {
		name    string
		prepare func(*stubCatalogForResolve, *stubMetadataRepoForResolve, *types.MessageContext)
	}{
		{
			name: "thread restore",
			prepare: func(_ *stubCatalogForResolve, repo *stubMetadataRepoForResolve, meta *types.MessageContext) {
				meta.ThreadID = "thread-guard"
				repo.byThread = &session.SessionMetadata{SessionID: sessionID, RoomID: testRoomID, UserID: testUserID, ThreadID: "thread-guard"}
			},
		},
		{
			name: "root selection",
			prepare: func(catalog *stubCatalogForResolve, repo *stubMetadataRepoForResolve, _ *types.MessageContext) {
				catalog.activeSessionID = sessionID
				repo.metas = []session.SessionMetadata{{SessionID: sessionID, RoomID: testRoomID, UserID: testUserID}}
			},
		},
		{
			name: "new root",
			prepare: func(_ *stubCatalogForResolve, repo *stubMetadataRepoForResolve, _ *types.MessageContext) {
				repo.nextSeqVal = 1
			},
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			catalog := &publicationCountingCatalog{stubCatalogForResolve: &stubCatalogForResolve{}}
			repo := &stubMetadataRepoForResolve{}
			guard := &publicationGuardStub{err: guardErr}
			meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
			test.prepare(catalog.stubCatalogForResolve, repo, meta)

			controller := Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo, ReplyOutbox: guard}}
			if err := controller.ResolveActiveSession(t.Context(), meta); !errors.Is(err, guardErr) {
				t.Fatalf("ResolveActiveSession() error = %v, want guard error", err)
			}

			if len(guard.checked) != 1 || guard.checked[0] == "" {
				t.Fatalf("guard checks = %v, want one nonempty session ID", guard.checked)
			}

			if catalog.creates != 0 || catalog.sets != 0 || repo.upsertCalled || meta.ActiveSessionID != "" {
				t.Fatalf("guard failure published session: creates=%d sets=%d upsert=%v active=%q",
					catalog.creates, catalog.sets, repo.upsertCalled, meta.ActiveSessionID)
			}
		})
	}
}

func TestSessionPublicationGuardAllowsNormalThreadRestore(t *testing.T) {
	const sessionID = "SID-NORMAL-RESTORE"

	catalog := &publicationCountingCatalog{stubCatalogForResolve: &stubCatalogForResolve{}}
	repo := &stubMetadataRepoForResolve{byThread: &session.SessionMetadata{
		SessionID: sessionID, RoomID: testRoomID, UserID: testUserID, ThreadID: "thread-normal",
	}}
	guard := &publicationGuardStub{}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: "thread-normal"}

	controller := Controller{Deps: Deps{Catalog: catalog, MetadataRepo: repo, ReplyOutbox: guard}}
	if err := controller.ResolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("ResolveActiveSession() error = %v", err)
	}

	if catalog.creates != 0 || catalog.sets != 1 || catalog.setActiveID != sessionID || meta.ActiveSessionID != sessionID ||
		len(guard.checked) != 1 || guard.checked[0] != sessionID {
		t.Fatalf("normal restore: creates=%d sets=%d published=%q active=%q guard=%v",
			catalog.creates, catalog.sets, catalog.setActiveID, meta.ActiveSessionID, guard.checked)
	}
}
