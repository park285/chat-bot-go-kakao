package bot

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

const noticeTestUserID = "notice-user"

type imageRecoveryOutbox struct {
	blockFailOutbox

	staged     usage.StagedReply
	loadCalls  int
	stageCalls int
	markCalls  int
	clearCalls int
}

func (o *imageRecoveryOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	o.loadCalls++

	return o.staged, true, nil
}

func (o *imageRecoveryOutbox) StageReply(context.Context, usage.StagedReply) (usage.StagedReply, error) {
	o.stageCalls++

	return usage.StagedReply{}, errors.New("recovery must not stage a new answer")
}

func (o *imageRecoveryOutbox) MarkReplyDelivered(context.Context, string) error {
	o.markCalls++

	return nil
}

func (o *imageRecoveryOutbox) ClearReply(context.Context, string) error {
	o.clearCalls++

	return nil
}

type imageRecoveryReplier struct {
	stubMarkdownReplier

	outcome irisreply.DeliveryOutcome
}

type imageNoticeOutbox struct {
	blockFailOutbox

	staged      usage.StagedReply
	found       bool
	guardErr    error
	guardCalls  int
	loadCalls   int
	stageCalls  int
	stageCtxErr error
	markCalls   int
	clearCalls  int
}

func (o *imageNoticeOutbox) CheckSessionReplyAllowed(context.Context, string) error {
	o.guardCalls++

	return o.guardErr
}

func (o *imageNoticeOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	o.loadCalls++

	return o.staged, o.found, nil
}

func (o *imageNoticeOutbox) StageReply(ctx context.Context, staged usage.StagedReply) (usage.StagedReply, error) {
	o.stageCalls++

	o.stageCtxErr = ctx.Err()

	if o.stageCtxErr != nil {
		return usage.StagedReply{}, o.stageCtxErr
	}

	if !o.found {
		staged.Persisted = true
		o.staged = staged
		o.found = true
	}

	return o.staged, nil
}

func (o *imageNoticeOutbox) MarkReplyDelivered(context.Context, string) error {
	o.markCalls++

	o.staged.Delivered = true

	return nil
}

func (o *imageNoticeOutbox) ClearReply(context.Context, string) error {
	o.clearCalls++

	o.staged.Finalized = true

	return nil
}

type imageNoticeReplier struct {
	stubReplier

	outcomes            []irisreply.DeliveryOutcome
	respectCancellation bool
}

func (r *imageNoticeReplier) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if r.respectCancellation && ctx.Err() != nil {
		return irisreply.DeliveryUnknown, ctx.Err()
	}

	if err := r.SendReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, err
	}

	outcome := irisreply.DeliveryUnknown

	if index := len(r.commands) - 1; index >= 0 && index < len(r.outcomes) {
		outcome = r.outcomes[index]
	}

	return outcome, nil
}

func (r *imageRecoveryReplier) SendMarkdownReplyConfirmed(ctx context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := r.SendMarkdownReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, err
	}

	return r.outcome, nil
}

type imageRecoveryCase struct {
	name              string
	delivered         bool
	finalized         bool
	visionUnavailable bool
	outcome           irisreply.DeliveryOutcome
	wantSends         int
	wantMarks         int
	wantAppends       int
	wantClears        int
	wantRemovals      int
	wantFailures      int
}

func TestImageAnswerRecoverySkipsGenerationInputs(t *testing.T) {
	t.Parallel()

	for _, tt := range []imageRecoveryCase{
		{name: "staged", outcome: irisreply.DeliveryFresh, wantSends: 1, wantMarks: 1, wantAppends: 1, wantClears: 1, wantRemovals: 1},
		{name: "staged_without_vision", visionUnavailable: true, outcome: irisreply.DeliveryDuplicate, wantSends: 1, wantMarks: 1, wantAppends: 1, wantClears: 1, wantRemovals: 1},
		{name: "delivered", delivered: true, wantAppends: 1, wantClears: 1, wantRemovals: 1},
		{name: "finalized", finalized: true, wantRemovals: 1},
		{name: "outcome_unknown", outcome: irisreply.DeliveryUnknown, wantSends: 1, wantFailures: 1},
	} {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			testImageAnswerRecovery(t, tt)
		})
	}
}

func testImageAnswerRecovery(t *testing.T, tt imageRecoveryCase) {
	t.Helper()

	generator := &stubGenerator{}
	sessions := &stageRecoverySessions{}
	replier := &imageRecoveryReplier{outcome: tt.outcome}
	service := newTestService(t, sessions, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{MarkdownReplier: replier})
	outbox := &imageRecoveryOutbox{staged: usage.StagedReply{
		CanonicalMessageID: "image:staged-recovery", UserID: "original-user", RoomID: "original-room",
		ThreadID: "1234", ThreadScope: 2, ClientRequestID: "original-request",
		ReplyText: "exact reply", StorageText: "exact storage", SessionThreadID: "original-session-thread",
		InputTokens: 11, OutputTokens: 7, TotalTokens: 18, Model: "original-model",
		Persisted: true, Delivered: tt.delivered, Finalized: tt.finalized,
	}}
	failures := 0
	downloads := 0

	service.questionStatus = question.State{
		Usage: outbox, WriteTimeout: time.Second,
		ReportFailure: func(context.Context) { failures++ },
	}
	service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		downloads++

		return nil, errors.New("original media is unavailable")
	}

	if tt.visionUnavailable {
		service.generator = nil
	}

	meta := &types.MessageContext{RoomID: "current-room", UserID: "original-user", CanonicalMessageID: outbox.staged.CanonicalMessageID}
	newImagePackageController(service).ProcessImageQuestion(t.Context(), meta, "https://example.test/image.jpg", "original prompt")

	assert.Zero(t, downloads, "durable recovery must not depend on the original media")
	assert.Zero(t, generator.calls)
	assert.Equal(t, 1, outbox.loadCalls)
	assert.Zero(t, outbox.stageCalls)
	assert.Equal(t, tt.wantSends, replier.calls)
	assert.Equal(t, tt.wantMarks, outbox.markCalls)
	assert.Equal(t, tt.wantAppends, sessions.appendCalls)
	assert.Equal(t, tt.wantClears, outbox.clearCalls)
	assert.Equal(t, tt.wantRemovals, sessions.removed)
	assert.Equal(t, tt.wantFailures, failures)
	assertImageRecoveryPayload(t, outbox.staged, replier, sessions)
}

func assertImageRecoveryPayload(t *testing.T, staged usage.StagedReply, replier *imageRecoveryReplier, sessions *stageRecoverySessions) {
	t.Helper()

	if replier.calls > 0 {
		require.Len(t, replier.commands, 1)

		command := replier.commands[0]
		assert.Equal(t, staged.ReplyText, command.Markdown)
		assert.Equal(t, staged.RoomID, command.RoomID)
		assert.Equal(t, staged.ThreadID, command.ThreadID)
		assert.Equal(t, staged.ThreadScope, command.ThreadScope)
		assert.Equal(t, staged.ClientRequestID, command.ClientRequestID)
	}

	if sessions.appendCalls > 0 {
		assert.Equal(t, staged.StorageText, sessions.appendedAnswer)
		assert.Equal(t, staged.SessionThreadID, sessions.appendedThread)
		assert.Equal(t, staged.Model, sessions.appendedModel)
		assert.Equal(t, cliproxy.TokenUsage{InputTokens: 11, OutputTokens: 7, TotalTokens: 18}, sessions.appendedUsage)
	}
}

func TestImageAnswerRecoveryPreservesPromptGuard(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{}
	replier := &stubReplier{}
	service := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, blockedGuard{}, nil, Options{})
	outbox := &imageRecoveryOutbox{staged: usage.StagedReply{Persisted: true}}

	service.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}

	downloads := 0

	service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		downloads++

		return nil, errors.New("guarded image must not be downloaded")
	}

	meta := &types.MessageContext{RoomID: "guard-room", UserID: "guard-user", CanonicalMessageID: "image:guarded"}
	newImagePackageController(service).ProcessImageQuestion(t.Context(), meta, "https://example.test/image.jpg", "unsafe prompt")

	assert.Zero(t, downloads)
	assert.Zero(t, generator.calls)
	assert.Zero(t, outbox.loadCalls)
	assertSingleReply(t, replier.messages, "safety_blocked")
}

func TestImageAnswerRecoveryPreservesSessionDeletionGuard(t *testing.T) {
	t.Parallel()

	for _, tt := range []struct {
		name      string
		guardErr  error
		wantReply string
	}{
		{name: "deleting", guardErr: usage.ErrSessionDeletionInProgress, wantReply: "delete_retry_required"},
		{name: "deleted", guardErr: usage.ErrSessionDeleted, wantReply: "deleted_active"},
	} {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			generator := &stubGenerator{}
			replier := &stubReplier{}
			service := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
			outbox := &deletingSessionOutbox{guardErr: tt.guardErr}
			permanentReports := 0

			service.questionStatus = question.State{
				Usage: outbox, WriteTimeout: time.Second,
				ReportPermanent: func(context.Context) { permanentReports++ },
			}

			downloads := 0

			service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
				downloads++

				return nil, errors.New("deleted session must not download images")
			}

			meta := &types.MessageContext{
				RoomID: "delete-room", UserID: "delete-user",
				CanonicalMessageID: "image:" + tt.name, ActiveSessionID: "session:" + tt.name,
			}
			newImagePackageController(service).ProcessImageQuestion(t.Context(), meta, "https://example.test/image.jpg", "original prompt")

			assert.Zero(t, downloads)
			assert.Zero(t, generator.calls)
			assert.Equal(t, 1, outbox.loadCalls)
			assert.Zero(t, outbox.stageCalls)
			assert.Equal(t, 1, permanentReports)
			assertSingleReply(t, replier.messages, tt.wantReply)
		})
	}
}

func TestImageAnswerPreparationFailureSendsOneNotice(t *testing.T) {
	t.Parallel()

	for _, tt := range []struct {
		name          string
		noVision      bool
		wantDownloads int
		wantReply     string
	}{
		{name: "download", wantDownloads: 1, wantReply: "image_download_failed"},
		{name: "vision", noVision: true, wantReply: "vision_unavailable"},
	} {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			generator := &stubGenerator{}
			replier := &stubReplier{}
			sessions := &stageRecoverySessions{}
			service := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
			outbox := &imageNoticeOutbox{}

			service.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}

			downloads := 0

			service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
				downloads++

				return nil, errors.New("original media is unavailable")
			}

			if tt.noVision {
				service.generator = nil
			}

			meta := &types.MessageContext{RoomID: "prepare-room", UserID: "prepare-user", CanonicalMessageID: "image:" + tt.name}
			newImagePackageController(service).ProcessImageQuestion(t.Context(), meta, "https://example.test/image.jpg", "original prompt")

			assert.Equal(t, tt.wantDownloads, downloads)
			assert.Zero(t, generator.calls)
			assertSingleReply(t, replier.messages, tt.wantReply)
			assert.Equal(t, usage.StagedReplyNotice, outbox.staged.Kind)
			assert.Empty(t, outbox.staged.StorageText)
			assert.Empty(t, outbox.staged.ActiveSessionID)
			assert.Empty(t, outbox.staged.SessionThreadID)
			assert.Equal(t, 1, outbox.stageCalls)
			assert.Equal(t, 1, outbox.markCalls)
			assert.Equal(t, 1, outbox.clearCalls)
			assert.Zero(t, sessions.appendCalls)
			assert.Zero(t, sessions.removed)
		})
	}
}

func TestImageAnswerNoticeRecoveryPreservesFirstFailureAfterMediaRecovers(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: testActionAnswer}
	sessions := &stageRecoverySessions{}
	replier := &imageNoticeReplier{outcomes: []irisreply.DeliveryOutcome{
		irisreply.DeliveryUnknown,
		irisreply.DeliveryDuplicate,
	}}
	service := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	outbox := &imageNoticeOutbox{}
	failures := 0

	service.questionStatus = question.State{
		Usage: outbox, WriteTimeout: time.Second,
		ReportFailure: func(context.Context) { failures++ },
	}

	downloads := 0
	mediaRecovered := false

	service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		downloads++

		if !mediaRecovered {
			return nil, errors.New("temporary media failure")
		}

		return &types.ImageDownloadResult{Data: []byte("recovered-image"), MIMEType: testMIMEImagePNG}, nil
	}

	meta := &types.MessageContext{
		RoomID: "notice-room", UserID: noticeTestUserID, CanonicalMessageID: "image:notice-recovery",
		ActiveSessionID: "session-that-must-not-be-used", SessionOriginThreadID: "session-thread",
	}
	controller := newImagePackageController(service)
	controller.ProcessImageQuestion(t.Context(), meta, "https://example.test/image.jpg", "original prompt")

	mediaRecovered = true
	service.generator = generator
	outbox.guardErr = usage.ErrSessionDeleted
	meta.RoomID = "changed-room"
	meta.ThreadID = "changed-thread"
	controller.ProcessImageQuestion(t.Context(), meta, "https://example.test/image.jpg", "original prompt")

	require.Len(t, replier.commands, 2)
	assert.Equal(t, replier.commands[0], replier.commands[1])
	assert.Equal(t, "image_download_failed", replier.commands[0].Message)
	assert.NotEmpty(t, replier.commands[0].ClientRequestID)
	assert.Equal(t, usage.StagedReplyNotice, outbox.staged.Kind)
	assert.True(t, outbox.staged.Finalized)
	assert.Equal(t, 1, downloads, "durable notice recovery must not re-evaluate recovered media")
	assert.Zero(t, generator.calls)
	assert.Equal(t, 1, outbox.guardCalls, "stored notice must bypass a later session deletion guard")
	assert.Equal(t, 1, outbox.stageCalls)
	assert.Equal(t, 1, outbox.markCalls)
	assert.Equal(t, 1, outbox.clearCalls)
	assert.Equal(t, 1, failures)
	assert.Zero(t, sessions.appendCalls)
	assert.Zero(t, sessions.removed)
}

func TestImageAnswerPreparationCancellationPersistsNoticeForNextProcess(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: testActionAnswer}
	replier := &imageNoticeReplier{
		outcomes:            []irisreply.DeliveryOutcome{irisreply.DeliveryDuplicate},
		respectCancellation: true,
	}
	service := newTestService(t, &stageRecoverySessions{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	outbox := &imageNoticeOutbox{}
	failures := 0

	service.questionStatus = question.State{
		Usage: outbox, WriteTimeout: time.Second,
		ReportFailure: func(context.Context) { failures++ },
	}

	ctx, cancel := context.WithCancel(t.Context())

	service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		cancel()

		return nil, context.Canceled
	}

	meta := &types.MessageContext{
		RoomID: "notice-cancel-room", UserID: "notice-cancel-user", CanonicalMessageID: "image:notice-cancel",
	}
	controller := newImagePackageController(service)
	controller.ProcessImageQuestion(ctx, meta, "https://example.test/image.jpg", "original prompt")

	require.NoError(t, outbox.stageCtxErr, "notice stage must use the bounded detached persistence context")
	assert.True(t, outbox.found)
	assert.Equal(t, usage.StagedReplyNotice, outbox.staged.Kind)
	assert.Empty(t, replier.commands)
	assert.Equal(t, 1, failures)
	assert.Zero(t, outbox.markCalls)
	assert.Zero(t, outbox.clearCalls)

	service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		t.Fatal("stored notice recovery must not retry media after cancellation")

		return nil, errors.New("unreachable media retry")
	}

	controller.ProcessImageQuestion(t.Context(), meta, "https://example.test/image.jpg", "original prompt")

	require.Len(t, replier.commands, 1)
	assert.Equal(t, outbox.staged.ReplyText, replier.commands[0].Message)
	assert.Equal(t, outbox.staged.ClientRequestID, replier.commands[0].ClientRequestID)
	assert.Zero(t, generator.calls)
	assert.Equal(t, 1, outbox.stageCalls)
	assert.Equal(t, 1, outbox.markCalls)
	assert.Equal(t, 1, outbox.clearCalls)
}

//nolint:maintidx,wsl_v5 // 가변 선행 상태별 동일 durable notice 복원을 한 table에서 검증한다.
func TestHandleIncomingRestoresNoticeBeforeMutableImageRouting(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name    string
		guard   promptGuard
		options Options
		message types.IncomingMessage
	}{
		{
			name:  "prompt guard changed",
			guard: blockedGuard{},
			message: types.IncomingMessage{
				Text: "!질문 저장된 이미지", RoomID: "current-room", UserID: noticeTestUserID,
				CanonicalMessageID: "image:early-prompt", ThreadID: "observed-root", ThreadScope: 2,
			},
		},
		{
			name:  "observed image expired",
			guard: allowGuard{},
			message: types.IncomingMessage{
				Text: "!질문 저장된 이미지", RoomID: "current-room", UserID: noticeTestUserID,
				CanonicalMessageID: "image:early-observed", ThreadID: "expired-observed-root", ThreadScope: 2,
			},
		},
		{
			name:  "session resolver failed",
			guard: allowGuard{},
			options: Options{
				Catalog: &stubCatalogForResolve{activeErr: errors.New("catalog unavailable")}, MetadataRepo: &stubMetadataRepoForResolve{},
			},
			message: types.IncomingMessage{
				Text: "!질문 저장된 이미지", RoomID: "current-room", UserID: noticeTestUserID,
				CanonicalMessageID: "image:early-session", Type: image.ImageMessageType,
				Attachment: `{"url":"https://example.test/image.jpg"}`,
			},
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			generator := &stubGenerator{reply: "must not generate"}
			replier := &imageNoticeReplier{outcomes: []irisreply.DeliveryOutcome{irisreply.DeliveryDuplicate}}
			sessions := &stageRecoverySessions{}
			service := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, test.guard, nil, test.options)
			service.observedImages = imageobserved.NewInMemoryStore()
			outbox := &imageNoticeOutbox{
				found: true,
				staged: usage.StagedReply{
					CanonicalMessageID: test.message.CanonicalMessageID, UserID: noticeTestUserID, RoomID: "original-room",
					ThreadID: "original-thread", ThreadScope: 2, ClientRequestID: "stored-notice-request",
					Kind: usage.StagedReplyNotice, ReplyText: "stored preparation notice", Persisted: true,
				},
			}
			service.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}
			service.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
				t.Fatal("stored notice recovery must not access mutable media")

				return nil, errors.New("unreachable media access")
			}

			service.HandleIncoming(withInlineCommandJobs(t.Context()), &test.message)

			require.Len(t, replier.commands, 1)
			assert.Equal(t, "stored preparation notice", replier.commands[0].Message)
			assert.Equal(t, "stored-notice-request", replier.commands[0].ClientRequestID)
			assert.Equal(t, "original-room", replier.commands[0].RoomID)
			assert.Zero(t, generator.calls)
			assert.Equal(t, 1, outbox.loadCalls)
			assert.Equal(t, 1, outbox.markCalls)
			assert.Equal(t, 1, outbox.clearCalls)
			assert.Zero(t, sessions.appendCalls)
			assert.Zero(t, sessions.removed)
		})
	}
}

func TestHandleIncomingDoesNotRestoreNoticeForBannedUser(t *testing.T) {
	t.Parallel()

	replier := &imageNoticeReplier{outcomes: []irisreply.DeliveryOutcome{irisreply.DeliveryFresh}}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{},
		replier,
		allowGuard{},
		nil,
		Options{BannedUserIDs: []string{testBannedUser}},
	)
	outbox := &imageNoticeOutbox{
		found: true,
		staged: usage.StagedReply{
			CanonicalMessageID: "image:banned-notice", UserID: testBannedUser, RoomID: "banned-room",
			ClientRequestID: "banned-notice-request", Kind: usage.StagedReplyNotice,
			ReplyText: "must not send", Persisted: true,
		},
	}

	service.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}

	service.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text: "!질문 저장된 이미지", RoomID: "banned-room", UserID: testBannedUser,
		CanonicalMessageID: "image:banned-notice",
	})

	assert.Empty(t, replier.commands)
	assert.Equal(t, 1, outbox.loadCalls)
	assert.Zero(t, outbox.markCalls)
	assert.Zero(t, outbox.clearCalls)
}

func TestImageAnswerPreparationPreservesSeparatePhaseBudgets(t *testing.T) {
	t.Parallel()

	const visionTimeout = 5 * time.Second

	generator := &ctxAwareGenerator{reply: testActionAnswer}
	service := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{
		ImageVisionTimeout: visionTimeout, ImageVisionMinBudget: time.Second,
	})

	var downloadStartedAt, downloadDeadline, downloadFinishedAt time.Time

	downloadHasDeadline := false
	downloads := 0

	service.downloadImageFn = func(ctx context.Context, _ string) (*types.ImageDownloadResult, error) {
		downloads++

		downloadStartedAt = time.Now()
		downloadDeadline, downloadHasDeadline = ctx.Deadline()
		downloadFinishedAt = time.Now()

		return &types.ImageDownloadResult{Data: []byte("image-bytes"), MIMEType: testMIMEImagePNG}, nil
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Minute)

	defer cancel()

	meta := &types.MessageContext{RoomID: "budget-room", UserID: "budget-user", CanonicalMessageID: "image:budget"}
	newImagePackageController(service).ProcessImageQuestion(ctx, meta, "https://example.test/image.jpg", "original prompt")

	require.Equal(t, 1, downloads)
	require.True(t, downloadHasDeadline)
	assert.WithinDuration(t, downloadStartedAt.Add(workerbudget.ReferencedImageDownloadBudget), downloadDeadline, time.Second)
	require.Equal(t, 1, generator.calls)
	require.True(t, generator.hasDeadline)
	require.NoError(t, generator.ctxErr)
	assert.WithinDuration(t, downloadFinishedAt.Add(visionTimeout), generator.deadline, time.Second)
}
