package draw

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type DrawImageResult struct {
	Text      string
	ImageData []byte
	MIMEType  string
}

type DrawImageLoader func(context.Context) (types.ImageDownloadResult, error)

type DrawImageEditRequest struct {
	Prompt            string
	SystemInstruction string
	BaseImage         types.ImageDownloadResult
	PreviousPrompt    string
	EditCount         int
	Refresh           bool
}

type ImageCreator interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*DrawImageResult, error)
}

type ImageEditor interface {
	GenerateImageEdit(ctx context.Context, req *DrawImageEditRequest) (*DrawImageResult, error)
}

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
}

type PromptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

func checkDrawGuard(guard PromptGuard, text string, source promptguard.Source, enforcement promptguard.Enforcement) error {
	if guard == nil {
		return promptguard.ErrGuardUnavailable
	}

	_, err := guard.Check(promptguard.CheckRequest{Text: text, Source: source, Enforcement: enforcement})
	if err != nil {
		return fmt.Errorf("check draw guard: %w", err)
	}

	return nil
}

type Metrics interface {
	ObserveBotAskAccepted()
	ObserveBotGenerationFailure()
	ObserveDrawAccepted()
	ObserveDrawQueueFull()
}

//nolint:interfacebloat // 그림 명령 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	types.PolicyReplier
	DownloadImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error)
	// ReportProcessingUnknown은 사용자가 그림 결과를 받았는지 알 수 없는 현재 inbox 처리를 재시도 대신 수동 검토로 넘긴다.
	ReportProcessingUnknown(ctx context.Context)
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool)
	ImageLockTimeout() time.Duration
	ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool
	ObserveIgnoredCommand()
	NotifyQueueFull(ctx context.Context, meta *types.MessageContext, messageKey, failureLog string)
	EnqueueDrawJob(ctx context.Context, meta *types.MessageContext, job types.ManagedChildJob) bool
	SendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string)
	HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error)
	FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage ai.TokenUsage, model string) bool
	LogImageDownloadFailure(userID string, err error, imageURL string)
	IsImageQuotaExemptRoom(meta *types.MessageContext) bool
	IsImageQuotaExemptUser(meta *types.MessageContext) bool
}

type Deps struct {
	Runtime Runtime

	Sessions        SessionStore
	ImageCreator    ImageCreator
	ImageReplier    types.ReplySender
	Guard           PromptGuard
	Messages        *messageprovider.Provider
	Prompts         *prompt.Store
	Metrics         Metrics
	Logger          *slog.Logger
	DrawStates      StateRepository
	Operations      quota.DrawOperations
	AcquirePaidWork func(ctx context.Context, meta *types.MessageContext) (func(), bool)
	JobTimeout      time.Duration
	MaxQueueAge     time.Duration
	// QuotaLease는 worker 예산을 덮는 영속 quota claim lease로, release가 소유하는 draw 잠금과는 분리된다.
	QuotaLease     time.Duration
	QuotaLimit     int
	AskLockTimeout time.Duration
}

type Controller struct {
	Deps Deps
}
