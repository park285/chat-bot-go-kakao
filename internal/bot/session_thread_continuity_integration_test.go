package bot

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

// 독립 root A/B를 분리하고 같은 root 재처리는 원래 metadata를 복원한다.
func TestQuestionChatLogRootsIsolateAndReplayThroughPostgresIntegration(t *testing.T) {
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
	catalog := &continuityCatalog{createdSessionIDs: []string{questionDBSessionA, "session-b-1", "session-after-load"}}
	controller := sessioncmd.Controller{Deps: sessioncmd.Deps{Catalog: catalog, MetadataRepo: repo}}

	for i, threadID := range []string{questionRootA, "root-b", questionRootA} {
		meta := messageContextFromIncoming(&types.IncomingMessage{
			RoomID: questionDBRoomID, UserID: captureTestUserID, ChatLogID: threadID, RoomType: "OM",
		})

		if err := controller.ResolveQuestionSession(ctx, meta); err != nil {
			t.Fatalf("ResolveActiveSession(%s) error = %v", threadID, err)
		}

		wantID := []string{questionDBSessionA, "session-b-1", questionDBSessionA}[i]
		if meta.ActiveSessionID != wantID || meta.SessionOriginThreadID != threadID {
			t.Fatalf("resolved %s = session:%q origin:%q, want %s/%s",
				threadID, meta.ActiveSessionID, meta.SessionOriginThreadID, wantID, threadID)
		}
	}

	if catalog.createIndex != 2 {
		t.Fatalf("created sessions = %d, want 2", catalog.createIndex)
	}

	assertQuestionLoadedThreadBoundary(t, controller, repo, catalog)
}

func assertQuestionLoadedThreadBoundary(t *testing.T, controller sessioncmd.Controller, repo *session.PGMetadataRepo, catalog *continuityCatalog) {
	t.Helper()

	ctx := t.Context()
	if _, bindErr := repo.BindThread(ctx, session.ThreadBinding{RoomID: questionDBRoomID, UserID: captureTestUserID, ThreadID: "load-command", SessionID: questionDBSessionA}); bindErr != nil {
		t.Fatal(bindErr)
	}

	for _, threadID := range []string{questionRootA, "load-command"} {
		catalog.activeSessionID = "session-b-1"

		meta := messageContextFromIncoming(&types.IncomingMessage{RoomID: questionDBRoomID, UserID: captureTestUserID, ThreadID: threadID})

		if err := controller.ResolveQuestionSession(ctx, meta); err != nil || meta.ActiveSessionID != questionDBSessionA {
			t.Fatalf("follow-up %s session=%q error=%v", threadID, meta.ActiveSessionID, err)
		}
	}

	afterLoad := messageContextFromIncoming(&types.IncomingMessage{RoomID: questionDBRoomID, UserID: captureTestUserID, ChatLogID: "root-after-load"})
	if err := controller.ResolveQuestionSession(ctx, afterLoad); err != nil || afterLoad.ActiveSessionID != "session-after-load" {
		t.Fatalf("root after load session=%q error=%v", afterLoad.ActiveSessionID, err)
	}

	for _, owner := range [][2]string{{"other-room", captureTestUserID}, {questionDBRoomID, "other-user"}} {
		for _, threadID := range []string{questionRootA, "load-command"} {
			if _, err := repo.ResolveThread(ctx, owner[0], owner[1], threadID); !errors.Is(err, session.ErrMetadataNotFound) {
				t.Fatalf("cross-owner lookup %v/%s error=%v", owner, threadID, err)
			}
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
	q1 := legacyContinuityQ1(roomID, userID, otherID, threadT)

	usageRepo := usage.NewRepository(db)
	service := &Service{
		serviceCoreDeps: &serviceCoreDeps{},
		questionStatus: question.State{
			Usage: usageRepo, WriteTimeout: time.Second,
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

// 기존에 공유된 root 세션의 staged reply도 다른 exact owner를 덮어쓸 수 없다.
func legacyContinuityQ1(
	roomID string,
	userID string,
	expectedSessionID string,
	threadID string,
) *types.MessageContext {
	q1 := messageContextFromIncoming(&types.IncomingMessage{
		RoomID: roomID, UserID: userID, ChatLogID: threadID, RoomType: "OM",
		CanonicalMessageID: "message:q1",
	})

	q1.ActiveSessionID = expectedSessionID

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

	if err := controller.ResolveQuestionSession(t.Context(), q2); err != nil {
		t.Fatalf("ResolveActiveSession(Q2) error = %v", err)
	}

	if q2.ActiveSessionID != rootID || catalog.activeSessionID != rootID {
		t.Fatalf("Q2 restored session = meta:%q pointer:%q, want root %q", q2.ActiveSessionID, catalog.activeSessionID, rootID)
	}

	if keys := q2.SessionKeyArgs(); keys.RoomID != rootID || keys.ThreadID != "" || keys.UserID != "" {
		t.Fatalf("Q2 history keys = %#v, want managed session root key", keys)
	}
}

func TestRootOpenedReplyThreadFollowUpReusesSessionThroughPostgresIntegration(t *testing.T) {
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

	const (
		roomID      = "room-root-opened"
		userID      = "user-root-opened"
		rootID      = "session-root-opened"
		originID    = "origin-from-earlier"
		replyThread = "thread-opened-from-root"
	)

	metadataRepo := session.NewPGMetadataRepo(pool)
	seedRootOpenedSession(t, metadataRepo, roomID, userID, rootID, originID)

	catalog := &continuityCatalog{activeSessionID: rootID}
	controller := sessioncmd.Controller{Deps: sessioncmd.Deps{Catalog: catalog, MetadataRepo: metadataRepo}}
	q1 := legacyRootOpenedQ1(roomID, userID, rootID, originID, replyThread)
	stageRootOpenedA1(t, db, q1)
	assertRootOpenedImplicitBinding(t, metadataRepo, roomID, userID, replyThread, rootID)
	resolveRootOpenedQ2(t, controller, catalog, roomID, userID, rootID, replyThread)
}

func seedRootOpenedSession(
	t *testing.T,
	repo *session.PGMetadataRepo,
	roomID, userID, rootID, originID string,
) {
	t.Helper()

	if err := repo.Upsert(t.Context(), &session.SessionMetadata{
		SessionID: rootID, RoomID: roomID, UserID: userID, ThreadID: originID, Seq: 1,
	}); err != nil {
		t.Fatalf("Upsert(root) error = %v", err)
	}
}

// 배포 전에 origin 밖의 root에서 생성된 답변도 기존 implicit alias로 이어갈 수 있어야 한다.
func legacyRootOpenedQ1(
	roomID, userID, rootID, originID, replyThread string,
) *types.MessageContext {
	q1 := messageContextFromIncoming(&types.IncomingMessage{
		RoomID: roomID, UserID: userID, ChatLogID: replyThread, RoomType: "OM",
		CanonicalMessageID: "message:root-q1",
	})

	q1.ActiveSessionID = rootID
	q1.SessionOriginThreadID = originID

	return q1
}

func stageRootOpenedA1(t *testing.T, db *pgxpool.Pool, q1 *types.MessageContext) {
	t.Helper()

	service := &Service{
		serviceCoreDeps: &serviceCoreDeps{},
		questionStatus: question.State{
			Usage: usage.NewRepository(db), WriteTimeout: time.Second,
		},
	}
	if _, err := stageQuestionReply(
		t.Context(), service, q1, usage.StagedReply{ReplyText: "A1", StorageText: "A1 stored"},
	); err != nil {
		t.Fatalf("stageQuestionReply(A1) error = %v", err)
	}
}

func assertRootOpenedImplicitBinding(
	t *testing.T,
	repo *session.PGMetadataRepo,
	roomID, userID, replyThread, rootID string,
) {
	t.Helper()

	resolution, err := repo.ResolveThread(t.Context(), roomID, userID, replyThread)
	if err != nil || resolution.Metadata.SessionID != rootID || resolution.Source != session.ThreadResolutionImplicitReply {
		t.Fatalf("ResolveThread(reply) = %#v, %v, want implicit root", resolution, err)
	}
}

func resolveRootOpenedQ2(
	t *testing.T,
	controller sessioncmd.Controller,
	catalog *continuityCatalog,
	roomID, userID, rootID, replyThread string,
) {
	t.Helper()

	q2 := messageContextFromIncoming(&types.IncomingMessage{
		RoomID: roomID, UserID: userID, ThreadID: replyThread, ThreadScope: 3,
		CanonicalMessageID: "message:root-q2",
	})
	if err := controller.ResolveQuestionSession(t.Context(), q2); err != nil {
		t.Fatalf("ResolveActiveSession(Q2) error = %v", err)
	}

	if q2.ActiveSessionID != rootID || catalog.activeSessionID != rootID {
		t.Fatalf("Q2 restored session = meta:%q pointer:%q, want root %q", q2.ActiveSessionID, catalog.activeSessionID, rootID)
	}

	if catalog.createIndex != 0 {
		t.Fatalf("CreateSession calls = %d, want 0 for root-opened thread continuation", catalog.createIndex)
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
