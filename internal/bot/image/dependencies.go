package image

import (
	"context"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type Metrics interface {
	ObserveBotAskAccepted()
}

type DrawBridge interface {
	HandleIncomingDrawImageEdit(ctx context.Context, meta *types.MessageContext, imageURL, prompt string, observeAccepted bool)
	HandleIncomingDrawImageEditSource(ctx context.Context, meta *types.MessageContext, source media.ImageSource, prompt string, observeAccepted bool)
	HandleIncomingThreadReferencedDrawImage(ctx context.Context, meta *types.MessageContext, imageURL, prompt string)
	HandleIncomingThreadReferencedDrawImageSource(ctx context.Context, meta *types.MessageContext, source media.ImageSource, prompt string)
}

type DrawStateBridge interface {
	LoadPreviousDrawState(ctx context.Context, meta *types.MessageContext) (hasState bool)
	HandleDrawImageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand)
}

type AnswerImagesPreparation struct {
	Images    []types.ImageDownloadResult
	ReplyText string
	Ready     bool
}

// PrepareAnswerImages는 신규 생성 입력이나 durable outbox에 저장할 실패 안내 본문을 반환한다.
type PrepareAnswerImages func(context.Context) AnswerImagesPreparation

type AnswerBridge interface {
	// RunImageAnswerPipeline은 저장된 답변을 우선 복원하고, 없을 때만 prepare를 실행한다.
	RunImageAnswerPipeline(ctx context.Context, meta *types.MessageContext, prompt string, prepare PrepareAnswerImages)
	SupportsVision() bool
}

//nolint:interfacebloat // 이미지 명령 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	RejectIfBanned(meta *types.MessageContext) bool
	ObserveIgnoredCommand()
	SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool
	NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string)
	ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool)
	ImageLockTimeout() time.Duration
	EnqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), task func(jobCtx context.Context)) bool
	HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error)
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
	DownloadImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error)
	LogImageDownloadFailure(userID string, err error, imageURL string)
}

type Deps struct {
	Runtime Runtime

	ObservedImages observed.Repository
	MediaAssembler *media.Assembler
	Metrics        Metrics
	Messages       *messageprovider.Provider
	Logger         *slog.Logger
	Draw           DrawBridge
	DrawState      DrawStateBridge
	Answer         AnswerBridge
}

type Controller struct {
	Deps Deps
}
