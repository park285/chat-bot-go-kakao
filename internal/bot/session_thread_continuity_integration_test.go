package bot

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestChatLogGraftsShareRoomUserSessionRootThroughPostgresIntegration(t *testing.T) {
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	ctx := t.Context()

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	pool, err := pgxpool.New(ctx, tempDSN)
	if err != nil {
		t.Fatalf("pgxpool.New() error = %v", err)
	}

	t.Cleanup(pool.Close)

	repo := session.NewPGMetadataRepo(pool)
	catalog := &continuityCatalog{createdSessionIDs: []string{"session-a-1"}}
	controller := sessioncmd.Controller{Deps: sessioncmd.Deps{Catalog: catalog, MetadataRepo: repo}}

	for _, threadID := range []string{"root-a", "root-b"} {
		meta := messageContextFromIncoming(&types.IncomingMessage{
			RoomID: "room-shared", UserID: "user-a", ChatLogID: threadID, RoomType: "OM",
		})

		if err := controller.ResolveActiveSession(ctx, meta); err != nil {
			t.Fatalf("ResolveActiveSession(%s) error = %v", threadID, err)
		}

		if meta.ActiveSessionID != "session-a-1" || meta.SessionThreadKey() != "" {
			t.Fatalf("resolved %s = session:%q thread:%q, want shared room/user root",
				threadID, meta.ActiveSessionID, meta.SessionThreadKey())
		}
	}
}

func TestOpenChatChatLogGraftCannotRebindExactThreadAndQ2RestoresOwnerThroughPostgresIntegration(t *testing.T) {
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	ctx := t.Context()

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	pool, poolErr := pgxpool.New(ctx, tempDSN)
	if poolErr != nil {
		t.Fatalf("pgxpool.New() error = %v", poolErr)
	}

	t.Cleanup(pool.Close)

	metadataRepo := session.NewPGMetadataRepo(pool)

	const (
		roomID  = "room-open-continuity"
		userID  = "user-open-continuity"
		rootID  = "session-root"
		otherID = "session-other"
		threadT = "thread-answer-a1"
	)

	seedContinuitySessions(t, metadataRepo, roomID, userID, rootID, otherID, threadT)

	catalog := &continuityCatalog{activeSessionID: otherID}
	controller := sessioncmd.Controller{Deps: sessioncmd.Deps{Catalog: catalog, MetadataRepo: metadataRepo}}
	q1 := resolveContinuityQ1(t, controller, roomID, userID, otherID, threadT)

	usageRepo := usage.NewRepository(db)
	service := &Service{
		serviceCoreDeps: &serviceCoreDeps{},
		questionStatus: questionStatusDeps{
			usage: usageRepo, writeTimeout: time.Second,
		},
	}

	assertContinuityA1BindingConflict(t, service, q1)

	catalog.activeSessionID = otherID
	resolveContinuityQ2(t, controller, catalog, roomID, userID, rootID, threadT)

	if err := metadataRepo.Delete(ctx, rootID); err != nil {
		t.Fatalf("Delete(root metadata) error = %v", err)
	}

	if _, err := metadataRepo.ResolveThread(ctx, roomID, userID, threadT); !errors.Is(err, session.ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(T) after root delete error = %v, want not found", err)
	}
}

func seedContinuitySessions(
	t *testing.T,
	repo *session.PGMetadataRepo,
	roomID string,
	userID string,
	rootID string,
	otherID string,
	threadID string,
) {
	t.Helper()

	for _, metadata := range []*session.SessionMetadata{
		{SessionID: rootID, RoomID: roomID, UserID: userID, ThreadID: threadID, Seq: 1},
		{SessionID: otherID, RoomID: roomID, UserID: userID, ThreadID: "other-thread", Seq: 2},
	} {
		if err := repo.Upsert(t.Context(), metadata); err != nil {
			t.Fatalf("Upsert(%s) error = %v", metadata.SessionID, err)
		}
	}
}

func resolveContinuityQ1(
	t *testing.T,
	controller sessioncmd.Controller,
	roomID string,
	userID string,
	expectedSessionID string,
	threadID string,
) *types.MessageContext {
	t.Helper()

	q1 := messageContextFromIncoming(&types.IncomingMessage{
		RoomID: roomID, UserID: userID, ChatLogID: threadID, RoomType: "OM",
		CanonicalMessageID: "message:q1",
	})

	if q1.SessionThreadKey() != "" || !q1.ThreadFromChatLogGraft {
		t.Fatalf("Q1 graft = key:%q graft:%v, want room/user session root", q1.SessionThreadKey(), q1.ThreadFromChatLogGraft)
	}

	if err := controller.ResolveActiveSession(t.Context(), q1); err != nil {
		t.Fatalf("ResolveActiveSession(Q1) error = %v", err)
	}

	if q1.ActiveSessionID != expectedSessionID {
		t.Fatalf("Q1 active session = %q, want room/user active %q", q1.ActiveSessionID, expectedSessionID)
	}

	return q1
}

func assertContinuityA1BindingConflict(t *testing.T, service *Service, q1 *types.MessageContext) {
	t.Helper()

	_, err := stageQuestionReply(
		t.Context(), service, q1, usage.StagedReply{ReplyText: "A1", StorageText: "A1 stored"},
	)
	if !session.IsThreadBindingPermanentError(err) {
		t.Fatalf("stageQuestionReply(A1) error = %v, want permanent exact-owner conflict", err)
	}
}

func resolveContinuityQ2(
	t *testing.T,
	controller sessioncmd.Controller,
	catalog *continuityCatalog,
	roomID string,
	userID string,
	rootID string,
	threadID string,
) {
	t.Helper()

	q2 := messageContextFromIncoming(&types.IncomingMessage{
		RoomID: roomID, UserID: userID, ThreadID: threadID, ThreadScope: 2,
		CanonicalMessageID: "message:q2",
	})

	if err := controller.ResolveActiveSession(t.Context(), q2); err != nil {
		t.Fatalf("ResolveActiveSession(Q2) error = %v", err)
	}

	if q2.ActiveSessionID != rootID || catalog.activeSessionID != rootID {
		t.Fatalf("Q2 restored session = meta:%q pointer:%q, want root %q", q2.ActiveSessionID, catalog.activeSessionID, rootID)
	}

	if keys := q2.SessionKeyArgs(); keys.RoomID != rootID || keys.ThreadID != "" || keys.UserID != "" {
		t.Fatalf("Q2 history keys = %#v, want managed session root key", keys)
	}
}

type continuityCatalog struct {
	activeSessionID   string
	createdSessionIDs []string
	createIndex       int
}

func (catalog *continuityCatalog) CreateSession(context.Context, string, string, string) (session.SessionRef, error) {
	if catalog.createIndex >= len(catalog.createdSessionIDs) {
		return session.SessionRef{}, fmt.Errorf("continuity catalog session fixture exhausted at %d", catalog.createIndex)
	}

	sessionID := catalog.createdSessionIDs[catalog.createIndex]
	catalog.createIndex++

	catalog.activeSessionID = sessionID

	return session.SessionRef{SessionID: sessionID}, nil
}

func (catalog *continuityCatalog) DeleteSession(context.Context, string, string, string) error {
	return nil
}

func (catalog *continuityCatalog) ListSessions(context.Context, string, string, int) ([]session.SessionRef, error) {
	return nil, nil
}

func (catalog *continuityCatalog) GetActiveSession(context.Context, string, string) (string, error) {
	return catalog.activeSessionID, nil
}

func (catalog *continuityCatalog) SetActiveSession(_ context.Context, _, _, sessionID string) error {
	catalog.activeSessionID = sessionID

	return nil
}

func (catalog *continuityCatalog) PinSession(context.Context, string) error {
	return nil
}

func (catalog *continuityCatalog) UnpinSession(context.Context, string) error {
	return nil
}
