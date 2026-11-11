//nolint:wsl_v5 // test fixture와 assertion을 인접하게 둔다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"io"
	"slices"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgconn"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type confirmedFileReplyStub struct {
	stubReplier

	command types.FileReplyCommand
	payload []byte
	outcome irisreply.DeliveryOutcome
	err     error
}

type confirmedMarkdownReplyStub struct {
	stubReplier

	command types.MarkdownReplyCommand
	outcome irisreply.DeliveryOutcome
}

func (s *confirmedMarkdownReplyStub) SendMarkdownReply(context.Context, types.MarkdownReplyCommand) error {
	return nil
}

func (s *confirmedMarkdownReplyStub) SendMarkdownReplyConfirmed(_ context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	s.command = command

	return s.outcome, nil
}

func (s *confirmedFileReplyStub) SendFileReplyConfirmed(_ context.Context, command types.FileReplyCommand) (irisreply.DeliveryOutcome, error) {
	s.command = command
	if command.ReaderAt != nil && command.ByteLength >= 0 {
		payload, err := io.ReadAll(io.NewSectionReader(command.ReaderAt, 0, command.ByteLength))
		if err != nil {
			return irisreply.DeliveryUnknown, fmt.Errorf("read file reply payload: %w", err)
		}

		s.payload = payload
	}

	return s.outcome, s.err
}

type blockFailOutbox struct{}

func (blockFailOutbox) Get(context.Context, string) (usage.DailyUsage, error) {
	return usage.DailyUsage{}, nil
}
func (blockFailOutbox) PruneBefore(context.Context, time.Time, int) (int64, error) { return 0, nil }
func (blockFailOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	return usage.StagedReply{}, false, nil
}

func (blockFailOutbox) StageReply(context.Context, usage.StagedReply) (usage.StagedReply, error) {
	return usage.StagedReply{}, nil
}
func (blockFailOutbox) MarkReplyDelivered(context.Context, string) error { return nil }
func (blockFailOutbox) ClearReply(context.Context, string) error         { return nil }
func (blockFailOutbox) BlockReply(context.Context, string) error {
	return errors.New("database unavailable")
}

type snapshotOutbox struct {
	blockFailOutbox

	staged usage.StagedReply
}

type deletingSessionOutbox struct {
	blockFailOutbox

	guardErr   error
	loadCalls  int
	stageCalls int
}

func (o *deletingSessionOutbox) CheckSessionReplyAllowed(context.Context, string) error {
	return o.guardErr
}

func (o *deletingSessionOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	o.loadCalls++

	return usage.StagedReply{}, false, nil
}

func (o *deletingSessionOutbox) StageReply(context.Context, usage.StagedReply) (usage.StagedReply, error) {
	o.stageCalls++

	return usage.StagedReply{}, nil
}

func (s *snapshotOutbox) StageReply(_ context.Context, staged usage.StagedReply) (usage.StagedReply, error) {
	s.staged = staged

	return staged, nil
}

func TestSendAnswerConfirmedUsesRequiredMarkdownReplier(t *testing.T) {
	replier := &stubMarkdownReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		MarkdownReplier: replier,
	})

	outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, &types.MessageContext{
		RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "message:confirmed-required",
	}, contracts.StagedReply{RoomID: captureTestRoomID, ClientRequestID: "confirmed-required", ReplyText: testActionAnswer}, false)

	if !sent || outcome != contracts.DeliveryFresh {
		t.Fatalf("sendStagedAnswerConfirmed() = %v, %v, want fresh/true", outcome, sent)
	}
	if len(replier.messages) != 1 || replier.messages[0] != testActionAnswer {
		t.Fatalf("confirmed markdown replies = %#v, want answer", replier.messages)
	}
}

func TestSendStagedAnswerConfirmedSendsArtifactThroughConfirmedFileCapability(t *testing.T) {
	fileReply := &confirmedFileReplyStub{outcome: irisreply.DeliveryDuplicate}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, fileReply, allowGuard{}, nil, Options{})
	prepared := &artifact.Prepared{
		Format: artifact.FormatTXT, FileName: "notes.txt", ContentType: "text/plain", Content: []byte("hello"),
	}
	staged := contracts.StagedReply{
		RoomID: captureTestRoomID, ThreadID: captureTestThreadID,
		ClientRequestID: "artifact-request-1", Artifact: prepared,
	}

	outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, nil, staged, false)
	if !sent || outcome != contracts.DeliveryDuplicate {
		t.Fatalf("sendStagedAnswerConfirmed() = %v, %v, want duplicate/true", outcome, sent)
	}
	if got := string(fileReply.payload); got != "hello" {
		t.Fatalf("file payload = %q, want hello", got)
	}
	if fileReply.command.FileName != "notes.txt" || fileReply.command.ContentType != "text/plain" || fileReply.command.ClientRequestID != "artifact-request-1" {
		t.Fatalf("file command = %#v", fileReply.command)
	}
}

func TestSendStagedAnswerConfirmedCarriesMentionOnMarkdownReply(t *testing.T) {
	replier := &confirmedMarkdownReplyStub{outcome: irisreply.DeliveryFresh}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{
		MarkdownReplier: replier,
	})
	meta := &types.MessageContext{UserID: "12345", SenderName: testCanonicalMentionNickname, RoomType: "OM"}
	staged := contracts.StagedReply{
		RoomID: captureTestRoomID, ClientRequestID: "mention-request-1",
		ReplyText: "@" + testCanonicalMentionNickname + "\n\nanswer",
	}

	outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, true)
	if !sent || outcome != contracts.DeliveryFresh {
		t.Fatalf("sendStagedAnswerConfirmed() = %v, %v, want fresh/true", outcome, sent)
	}
	if replier.command.Mention == nil || replier.command.Mention.UserID != 12345 || replier.command.Mention.Nickname != testCanonicalMentionNickname {
		t.Fatalf("markdown mention = %#v, want persisted canonical target", replier.command.Mention)
	}
	if replier.command.Markdown != staged.ReplyText {
		t.Fatalf("markdown payload = %q, want exact staged payload %q", replier.command.Markdown, staged.ReplyText)
	}
	if !replier.command.OpenChat {
		t.Fatal("markdown command OpenChat = false, want true for open chat context")
	}
}

func TestLoadQuestionReplyChecksNoticeBeforePendingSessionDeletion(t *testing.T) {
	outbox := &deletingSessionOutbox{guardErr: usage.ErrSessionDeletionInProgress}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
	svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}

	_, found, err := loadQuestionReply(t.Context(), svc, &types.MessageContext{
		CanonicalMessageID: "message:pending-delete", ActiveSessionID: "session-pending-delete", UserID: "user-pending-delete",
	})
	if !errors.Is(err, usage.ErrSessionDeletionInProgress) || found {
		t.Fatalf("loadQuestionReply() found=%v error=%v, want pending deletion failure", found, err)
	}
	if outbox.loadCalls != 1 {
		t.Fatalf("LoadReply() calls = %d, want notice lookup before session guard", outbox.loadCalls)
	}
}

func TestSessionDeletionGuardTerminatesQuestionBeforeGeneration(t *testing.T) {
	for _, test := range []struct {
		name      string
		guardErr  error
		wantReply string
	}{
		{name: "deleting", guardErr: usage.ErrSessionDeletionInProgress, wantReply: "delete_retry_required"},
		{name: "deleted", guardErr: usage.ErrSessionDeleted, wantReply: "deleted_active"},
	} {
		t.Run(test.name, func(t *testing.T) {
			outbox := &deletingSessionOutbox{guardErr: test.guardErr}
			generator := &stubGenerator{reply: "must not generate", usage: ai.TokenUsage{TotalTokens: 99}}
			replier := &stubReplier{}
			retryReports, permanentReports := 0, 0
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
			svc.questionStatus = question.State{
				Usage: outbox, WriteTimeout: time.Second,
				ReportFailure:   func(context.Context) { retryReports++ },
				ReportPermanent: func(context.Context) { permanentReports++ },
			}
			meta := &types.MessageContext{
				CanonicalMessageID: "message:" + test.name, ActiveSessionID: "session:" + test.name,
				RoomID: captureTestRoomID, UserID: captureTestUserID,
			}

			(answerpipeline.Controller{Deps: answerDepsVal(svc)}).HandleAsk(t.Context(), meta, "stale session question")

			if generator.calls != 0 || outbox.loadCalls != 1 || outbox.stageCalls != 0 {
				t.Fatalf("calls generator=%d load=%d stage=%d, want generation/persistence skipped", generator.calls, outbox.loadCalls, outbox.stageCalls)
			}
			if retryReports != 0 || permanentReports != 1 {
				t.Fatalf("processing reports retry=%d permanent=%d, want 0/1", retryReports, permanentReports)
			}
			assertSingleReply(t, replier.messages, test.wantReply)
		})
	}
}

func TestThreadBindingFailureIsPermanentAfterGeneration(t *testing.T) {
	retryReports, permanentReports := 0, 0
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{})
	svc.questionStatus = question.State{
		ReportFailure:   func(context.Context) { retryReports++ },
		ReportPermanent: func(context.Context) { permanentReports++ },
	}

	(serviceRuntime{Service: svc}).HandleQuestionReplyError(
		t.Context(),
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		fmt.Errorf("stage exact question reply: %w", session.ErrThreadBindingConflict),
	)

	if retryReports != 0 || permanentReports != 1 {
		t.Fatalf("processing reports retry=%d permanent=%d, want 0/1", retryReports, permanentReports)
	}
	assertSingleReply(t, replier.messages, testGenerationFailedMessage)
}

type threadBindingMetricsStub struct {
	stubMetrics

	codes []string
}

func (s *threadBindingMetricsStub) ObserveSessionThreadBindingFailure(code string) {
	s.codes = append(s.codes, code)
}

func TestHandleQuestionReplyErrorRecordsThreadBindingSQLState(t *testing.T) {
	for _, test := range []struct {
		name      string
		err       error
		wantCodes []string
	}{
		{
			name:      "conflict",
			err:       fmt.Errorf("stage exact question reply: %w", fmt.Errorf("%w: %w", session.ErrThreadBindingConflict, &pgconn.PgError{Code: "PTB01"})),
			wantCodes: []string{"PTB01"},
		},
		{
			name:      "owner_unavailable",
			err:       fmt.Errorf("bind session thread: %w", fmt.Errorf("%w: %w", session.ErrThreadBindingOwnerUnavailable, &pgconn.PgError{Code: "PTB02"})),
			wantCodes: []string{"PTB02"},
		},
		{
			name:      "non_thread_binding_error_not_recorded",
			err:       usage.ErrSessionDeleted,
			wantCodes: nil,
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			metrics := &threadBindingMetricsStub{}
			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, metrics, Options{})
			permanentReports := 0
			svc.questionStatus = question.State{
				Usage: blockFailOutbox{}, WriteTimeout: time.Second,
				ReportFailure:   func(context.Context) {},
				ReportPermanent: func(context.Context) { permanentReports++ },
			}

			(serviceRuntime{Service: svc}).HandleQuestionReplyError(
				t.Context(),
				&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
				test.err,
			)

			if !slices.Equal(metrics.codes, test.wantCodes) {
				t.Fatalf("thread binding failure codes = %#v, want %#v", metrics.codes, test.wantCodes)
			}
			if permanentReports != 1 {
				t.Fatalf("permanent reports = %d, want 1", permanentReports)
			}
		})
	}
}

func TestDeliveryConflictRetriesWhenBlockedStateCannotPersist(t *testing.T) {
	reports := 0
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
	svc.questionStatus = question.State{
		Usage: blockFailOutbox{}, WriteTimeout: time.Second,
		ReportFailure: func(context.Context) { reports++ },
	}

	(serviceRuntime{Service: svc}).ReportQuestionDeliveryConflict(t.Context(), &types.MessageContext{
		CanonicalMessageID: "message:block-fail", UserID: "user-1",
	})

	if reports != 1 {
		t.Fatalf("retry reports = %d, want 1", reports)
	}
}

// 식별자가 빠진 답변은 outbox 없이 보내는 대신 저장 단계에서 처리 실패로 끝난다.
func TestStageQuestionReplyRejectsMissingIdentity(t *testing.T) {
	for name, meta := range map[string]*types.MessageContext{
		"nil meta":          nil,
		"canonical missing": {UserID: captureTestUserID, RoomID: captureTestRoomID},
		"user missing":      {CanonicalMessageID: "message:no-user", RoomID: captureTestRoomID},
		"room missing":      {CanonicalMessageID: "message:no-room", UserID: captureTestUserID},
	} {
		t.Run(name, func(t *testing.T) {
			outbox := &snapshotOutbox{}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{UsageRepository: outbox})

			_, err := (serviceRuntime{Service: svc}).StageQuestionReply(t.Context(), meta, contracts.StagedReply{ReplyText: testActionAnswer, StorageText: "stored"})
			if !errors.Is(err, question.ErrReplyIdentityRequired) {
				t.Fatalf("StageQuestionReply() error = %v, want ErrReplyIdentityRequired", err)
			}
			if outbox.staged.ReplyText != "" {
				t.Fatalf("outbox staged = %#v, want no write", outbox.staged)
			}
		})
	}
}

func TestStageQuestionReplySnapshotsSessionDestination(t *testing.T) {
	outbox := &snapshotOutbox{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
	svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}
	meta := &types.MessageContext{
		CanonicalMessageID: "message:snapshot", UserID: "user-original", RoomID: "room-original", RoomType: "OM",
		ThreadID: "delivery-thread", ActiveSessionID: "session-original",
	}

	result, err := (serviceRuntime{Service: svc}).StageQuestionReply(t.Context(), meta, contracts.StagedReply{ReplyText: testActionAnswer, StorageText: "stored"})
	if err != nil {
		t.Fatalf("stageQuestionReply() error = %v", err)
	}

	if outbox.staged.ThreadID != "delivery-thread" || outbox.staged.SessionThreadID != "delivery-thread" {
		t.Fatalf("delivery/session threads = %q/%q, want independently staged delivery-thread", outbox.staged.ThreadID, outbox.staged.SessionThreadID)
	}
	if outbox.staged.ActiveSessionID != "session-original" {
		t.Fatalf("staged snapshot = %#v, want original session destination", outbox.staged)
	}
	converted := result
	if !outbox.staged.RichText || !converted.RichText || converted.CanonicalMessageID != "message:snapshot" || converted.ActiveSessionID != outbox.staged.ActiveSessionID || converted.SessionThreadID != outbox.staged.SessionThreadID {
		t.Fatalf("answer staged snapshot = %#v, want repository snapshot", converted)
	}
}

func TestStageQuestionReplyNoticeClearsGenerationEffectsAndPreservesKind(t *testing.T) {
	outbox := &snapshotOutbox{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
	svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}
	meta := &types.MessageContext{
		CanonicalMessageID: "message:notice-snapshot", UserID: noticeTestUserID, RoomID: "notice-room",
		ThreadID: "notice-thread", ActiveSessionID: "session-must-not-be-used",
	}
	const notice = "preparation failed"

	result, err := stageQuestionReply(t.Context(), svc, meta, usage.StagedReply{
		Kind: usage.StagedReplyNotice, ReplyText: notice,
	})
	if err != nil {
		t.Fatalf("stageQuestionReply(notice) error = %v", err)
	}

	if outbox.staged.Kind != usage.StagedReplyNotice || outbox.staged.ActiveSessionID != "" || outbox.staged.SessionThreadID != "" {
		t.Fatalf("staged notice = %#v, want explicit kind without session effects", outbox.staged)
	}
	if outbox.staged.ClientRequestID != irisreply.ClientRequestID(meta, "reply", 0) {
		t.Fatalf("notice request id = %q, want canonical reply id", outbox.staged.ClientRequestID)
	}
	converted := stagedReplyToAnswer(result)
	if converted.Kind != contracts.StagedReplyNotice || converted.ReplyText != notice {
		t.Fatalf("converted notice = %#v, want preserved kind and body", converted)
	}
}
