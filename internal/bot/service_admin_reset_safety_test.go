package bot

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

func TestServiceBlocksUnsafeFinalPromptBundle(t *testing.T) {
	t.Parallel()

	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: memcapture.Context{PersonalHits: []memcapture.Hit{{ID: "m1", Score: 0.8}}, PersonalRecords: []memcapture.Record{{ID: "m1", Title: "Title", Summary: testBetaModel, Importance: 0.5, CreatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)}}}}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, memoryClient, &stubPublisher{}, generator, replier, pairGuard{first: "alpha", second: testBetaModel}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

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
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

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
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	threadID := " " + captureTestThreadID + " "
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID, ThreadID: &threadID}})

	if sessions.resetCalls != 1 || sessions.resetRoom != captureTestRoomID || sessions.resetThread != captureTestThreadID || sessions.resetUser != captureTestUserID || generator.calls != 0 {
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
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.resetCalls != 1 {
		t.Fatalf("sessions.resetCalls = %d, want 1", sessions.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "session_reset_failed" {
		t.Fatalf("replier.messages = %#v", replier.messages)
	}
}

func TestServiceResetMemoryClearsSessionAndLongTermMemoryWithoutGenerator(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	memoryClient := &stubMemoryContextClient{}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, memoryClient, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋 메모리", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.resetCalls != 1 || sessions.resetRoom != captureTestRoomID || sessions.resetUser != captureTestUserID || generator.calls != 0 {
		t.Fatalf("sessions=%#v generator=%d", sessions, generator.calls)
	}

	if memoryClient.resetCalls != 1 || memoryClient.resetRoom != captureTestRoomID || memoryClient.resetUser != captureTestUserID {
		t.Fatalf("memory reset = %#v", memoryClient)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "reset_memory_done" {
		t.Fatalf("replier.messages = %#v", replier.messages)
	}
}

func TestServiceResetMemoryFailureUsesFailureTemplate(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	memoryClient := &stubMemoryContextClient{resetErr: errors.New("boom")}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, memoryClient, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋 메모리", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.resetCalls != 1 {
		t.Fatalf("sessions.resetCalls = %d, want 1", sessions.resetCalls)
	}

	if memoryClient.resetCalls != 1 {
		t.Fatalf("memoryClient.resetCalls = %d, want 1", memoryClient.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "memory_reset_failed" {
		t.Fatalf("replier.messages = %#v", replier.messages)
	}
}

func TestServiceResetMemoryStopsWhenSessionResetFails(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{resetErr: errors.New("boom")}
	memoryClient := &stubMemoryContextClient{}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, memoryClient, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋 메모리", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if memoryClient.resetCalls != 0 {
		t.Fatalf("memoryClient.resetCalls = %d, want 0", memoryClient.resetCalls)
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
			svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, replier, allowGuard{}, nil, withAdminOptions(Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}}))

			handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 상태", Room: tc.room, JSON: &webhook.MessageJSON{UserID: tc.user}})

			assertNoReplies(t, replier.messages)
		})
	}
}

func TestServiceAdminStatusUsesConfiguredDependencySnapshot(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, replier, allowGuard{}, nil, withAdminOptions(Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}}))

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
	opts := withAdminOptions(Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	opts.Admin.Audit = auditStub

	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, replier, allowGuard{}, nil, opts)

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
	opts := withAdminOptions(Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	opts.Admin.Audit = auditStub

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, replier, allowGuard{}, nil, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 감사 limit=5", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testViewerID}})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "관리자 감사") || !strings.Contains(replier.messages[0], "session_reset") {
		t.Fatalf("messages = %#v", replier.messages)
	}
}

func TestServiceAdminMemoryCommandsUseMemoryManager(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	memoryManager := &stubAdminMemory{
		listResp: AdminMemoryListResult{
			ScopeKey: "user::user-1",
			Items: []AdminMemoryItem{{
				ID:          "m1",
				Title:       "title",
				Summary:     "summary",
				BodyPreview: "preview",
				Importance:  0.8,
			}},
		},
		migrateResp: AdminMemoryMigrationResult{FromScope: "room-1::user-1", ToScope: "user::user-1", Processed: 2, Deleted: 1},
		dlqItems:    []AdminDLQItem{{ID: "dlq-1", Attempts: 2, PromptPreview: "prompt"}},
	}
	opts := withAdminOptions(Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	opts.Admin.Memory = memoryManager

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, replier, allowGuard{}, nil, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 메모리 userId=user-1 limit=3", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testViewerID}})
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 메모리삭제 id=m1", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testOperatorID}})
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 메모리이관 roomId=room-1 userId=user-1", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: "admin-1"}})
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 dlq limit=3", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testOperatorID}})
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!관리자 dlq재시도 id=dlq-1", Room: testAdminRoom, JSON: &webhook.MessageJSON{UserID: testOperatorID}})

	if memoryManager.lastID != "dlq-1" || memoryManager.lastAdminUser != testOperatorID {
		t.Fatalf("memoryManager = %#v", memoryManager)
	}

	if len(replier.messages) != 5 {
		t.Fatalf("messages = %#v", replier.messages)
	}

	if !strings.Contains(replier.messages[0], "관리자 메모리") || !strings.Contains(replier.messages[1], "메모리 삭제 완료") || !strings.Contains(replier.messages[2], "메모리 이관 완료") || !strings.Contains(replier.messages[3], "DLQ 조회") || !strings.Contains(replier.messages[4], "DLQ 재시도 요청 완료") {
		t.Fatalf("messages = %#v", replier.messages)
	}
}
