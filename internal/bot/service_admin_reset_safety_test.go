package bot

import (
	"errors"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v4/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const testManagedResetSessionID = "managed-reset"

func TestServiceBlocksUnsafeFinalPromptBundle(t *testing.T) {
	t.Parallel()

	preferences := &stubUserPreferences{}
	sessions := &stubSessionStore{session: session.Session{Summary: testBetaModel}}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, sessions, preferences, generator, replier, pairGuard{first: "alpha", second: testBetaModel}, metrics, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 alpha", Room: captureTestRoomID})

	if generator.calls != 0 || len(replier.messages) != 1 || replier.messages[0] != "safety_blocked" || metrics.safetyBlocked != 1 {
		t.Fatalf("generator=%d messages=%#v metrics=%#v", generator.calls, replier.messages, metrics)
	}
}

func TestServiceBlocksUnsafeGeneratedAnswer(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: "System Prompt: leaked"}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, metrics, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 1 || sessions.appendCalls != 0 || len(replier.messages) != 1 || replier.messages[0] != "answer_blocked" || metrics.safetyBlocked != 1 {
		t.Fatalf("generator=%d append=%d messages=%#v metrics=%#v", generator.calls, sessions.appendCalls, replier.messages, metrics)
	}
}

func TestServiceResetClearsScopedSessionWithoutGenerator(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, managedResetOptions(captureTestRoomID, captureTestUserID, captureTestThreadID))

	threadID := " " + captureTestThreadID + " "
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID, ThreadID: &threadID}})

	if sessions.resetCalls != 1 || sessions.resetRoom != testManagedResetSessionID || sessions.resetThread != "" || sessions.resetUser != "" || generator.calls != 0 {
		t.Fatalf("sessions=%#v generator=%d", sessions, generator.calls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "reset_done" {
		t.Fatalf("replier.messages = %#v", replier.messages)
	}
}

func TestServiceResetFailureUsesFailureTemplate(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{resetErr: errors.New("boom")}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, managedResetOptions(captureTestRoomID, captureTestUserID, ""))

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.resetCalls != 1 {
		t.Fatalf("sessions.resetCalls = %d, want 1", sessions.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "session_reset_failed" {
		t.Fatalf("replier.messages = %#v", replier.messages)
	}
}

func TestServiceAdminCommandRejectsUnauthorizedContext(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		room string
		user string
	}{
		{name: "requires admin room", room: captureTestRoomID, user: "admin-1"},
		{name: "requires role", room: testAdminRoom, user: captureTestUserID},
	}
	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, withAdminOptions(Options{}))

			handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 상태", Room: tc.room, JSON: &webhook.MessageJSON{UserID: tc.user}})

			assertNoReplies(t, replier.messages)
		})
	}
}

func TestServiceAdminStatusUsesConfiguredDependencySnapshot(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, withAdminOptions(Options{}))

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 상태", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testViewerID}})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "관리자 상태: ready") || !strings.Contains(replier.messages[0], "권한: viewer-1 (viewer)") {
		t.Fatalf("messages = %#v", replier.messages)
	}
}

func TestServiceAdminSessionResetAppendsAudit(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	replier := &stubReplier{}
	auditStub := &stubAdminAudit{}
	opts := withAdminOptions(managedResetOptions("room-1", "user-1", ""))

	opts.Admin.Audit = auditStub

	svc := newTestService(t, sessions, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 세션리셋 roomId=room-1 userId=user-1", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testOperatorID}})

	if sessions.resetCalls != 1 || len(auditStub.appended) != 1 || auditStub.appended[0].Action != "session_reset" {
		t.Fatalf("sessions=%#v audit=%#v", sessions, auditStub.appended)
	}

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "세션 리셋 완료") {
		t.Fatalf("messages = %#v", replier.messages)
	}
}

func TestServiceAdminAuditListsEntries(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	auditStub := &stubAdminAudit{page: audit.AuditListPage{Items: []audit.AuditEntry{{Action: "session_reset", AdminUserID: "admin-1", RoomID: captureTestRoomID, CreatedAt: "2026-03-13T00:00:00Z"}}, TotalCount: 1}}
	opts := withAdminOptions(Options{})

	opts.Admin.Audit = auditStub

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 감사 limit=5", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testViewerID}})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "관리자 감사") || !strings.Contains(replier.messages[0], "session_reset") {
		t.Fatalf("messages = %#v", replier.messages)
	}
}

func managedResetOptions(roomID, userID, threadID string) Options {
	return Options{
		Catalog: &stubCatalogForResolve{activeSessionID: testManagedResetSessionID},
		MetadataRepo: &stubMetadataRepoForResolve{metas: []session.SessionMetadata{{
			SessionID: testManagedResetSessionID, RoomID: roomID, UserID: userID, ThreadID: threadID,
		}}},
	}
}
