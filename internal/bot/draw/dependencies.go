package draw

import (
	"context"
	"fmt"
	"log/slog"
	"reflect"
	"strings"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"
	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type DrawImageResult struct {
	Text      string
	ImageData []byte
	MIMEType  string
}

type DrawImageBlob struct {
	Data     []byte
	MIMEType string
}

type DrawImageEditRequest struct {
	Prompt            string
	SystemInstruction string
	BaseImage         DrawImageBlob
	PreviousPrompt    string
	FallbackPrompt    string
	EditCount         int
	Refresh           bool
}

type ImageReplyCommand struct {
	RoomID          string
	ImageData       []byte
	MIMEType        string
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
}

type ImageDownloadResult struct {
	Data     []byte
	MIMEType string
}

type MessageMeta = bottypes.MessageContext

func isOpenChat(meta *MessageMeta) bool {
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

type ReplySender interface {
	SendImageReply(ctx context.Context, command ImageReplyCommand) error
}

// OrderedImageReplySender는 각 command를 입력 순서대로 별도 이미지 답장으로 전송한다.
// 구현은 첫 실패에서 중단할 수 있으며, 성공한 prefix의 재시도 안전성은 command별
// 결정적 ClientRequestID에 의존한다.
type OrderedImageReplySender interface {
	SendImageReplies(ctx context.Context, commands []ImageReplyCommand) error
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
	TrySubmit(workerpool.JobSpec) bool
}

type resultTaskQueue interface {
	TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult
}

func trySubmitTask(queue TaskQueue, job workerpool.JobSpec) workerpool.ManagedSubmitResult {
	if resultQueue, ok := queue.(resultTaskQueue); ok {
		return resultQueue.TrySubmitResult(job)
	}

	return workerpool.ManagedSubmitResult{Accepted: queue.TrySubmit(job)}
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

type ReplyPolicy = bottypes.ReplyPolicy

type LockScope = bottypes.LockScope

const (
	LockScopeAsk   = bottypes.LockScopeAsk
	LockScopeImage = bottypes.LockScopeImage
	LockScopeDraw  = bottypes.LockScopeDraw
)

//nolint:interfacebloat // 그림 명령 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	DownloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	ReserveQuota(ctx context.Context, userID string) (QuotaReservation, *QuotaExceeded, bool, error)
	ReleaseQuota(ctx context.Context, userID string, reservation QuotaReservation) bool
	QuotaLimit() int
	NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	AcquireUserLock(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	AskLockTimeout() time.Duration
	ImageLockTimeout() time.Duration
	DrawLockTimeout() time.Duration
	RejectIfBanned(meta *MessageMeta) bool
	SkipThreadedImageIfGraftNotReady(meta *MessageMeta) bool
	ResolveActiveSessionUnderLock(ctx context.Context, meta *MessageMeta) bool
	ObserveIgnoredCommand()
	SendReplyWithPolicy(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	NotifyQueueFull(ctx context.Context, meta *MessageMeta, failureLog string)
	SendResponseMention(ctx context.Context, meta *MessageMeta, failureLog string)
	HandleGuardFailure(ctx context.Context, meta *MessageMeta, err error)
	FinalizeAnswer(ctx context.Context, meta *MessageMeta, promptText, answer string, usage cliproxy.TokenUsage, model string)
	LogImageDownloadFailure(userID string, err error, imageURL string)
	IsImageQuotaExemptRoom(meta *MessageMeta) bool
	IsImageQuotaExemptUser(meta *MessageMeta) bool
}

type Deps struct {
	Runtime Runtime

	Sessions        SessionStore
	ImageCreator    ImageCreator
	ImageReplier    ReplySender
	Guard           PromptGuard
	Messages        *messageprovider.Provider
	Prompts         *prompt.Store
	Metrics         Metrics
	Logger          *slog.Logger
	DrawPool        TaskQueue
	DrawStates      StateRepository
	AcquirePaidWork func(ctx context.Context, meta *MessageMeta) (func(), bool)
	JobTimeout      time.Duration
	MaxQueueAge     time.Duration
}

type Controller struct {
	Deps Deps
}

func isNilDependency(value any) bool {
	if value == nil {
		return true
	}

	rv := reflect.ValueOf(value)
	switch rv.Kind() {
	case reflect.Chan, reflect.Func, reflect.Interface, reflect.Map, reflect.Pointer, reflect.Slice:
		return rv.IsNil()
	default:
		return false
	}
}
