package draw

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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

func isOpenChat(meta *types.MessageContext) bool {
	if meta == nil {
		return false
	}

	roomType := strings.TrimSpace(meta.RoomType)
	if roomType != "" && strings.HasPrefix(strings.ToUpper(roomType), "O") {
		return true
	}

	return strings.TrimSpace(meta.RoomLinkID) != ""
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

type TaskQueue interface {
	TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult
}

type Metrics interface {
	ObserveBotAskAccepted()
	ObserveBotGenerationFailure()
	ObserveDrawAccepted()
	ObserveDrawQueueFull()
}

type QuotaExceeded struct {
	Used  int
	Limit int
}

type QuotaReservation struct {
	Remaining int
	UsedDate  time.Time
}

//nolint:interfacebloat // 그림 명령 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	DownloadDrawImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error)
	ReserveQuota(ctx context.Context, userID string) (QuotaReservation, *QuotaExceeded, bool, error)
	ReleaseQuota(ctx context.Context, userID string, reservation QuotaReservation) bool
	QuotaLimit() int
	NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool)
	AskLockTimeout() time.Duration
	ImageLockTimeout() time.Duration
	DrawLockTimeout() time.Duration
	RejectIfBanned(meta *types.MessageContext) bool
	SkipThreadedImageIfGraftNotReady(meta *types.MessageContext) bool
	ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool
	ObserveIgnoredCommand()
	SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool
	NotifyDrawQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string)
	SendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string)
	HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error)
	FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string)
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
	DrawPool        TaskQueue
	DrawStates      StateRepository
	AcquirePaidWork func(ctx context.Context, meta *types.MessageContext) (func(), bool)
	JobTimeout      time.Duration
	MaxQueueAge     time.Duration
}

type Controller struct {
	Deps Deps
}
