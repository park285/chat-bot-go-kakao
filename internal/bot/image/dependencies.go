package image

import (
	"context"
	"log/slog"
	"slices"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type MessageMeta = bottypes.MessageContext

type ImageDownloadResult struct {
	Data     []byte
	MIMEType string
}

type ReplyPolicy = bottypes.ReplyPolicy

type LockScope = bottypes.LockScope

const (
	LockScopeAsk   = bottypes.LockScopeAsk
	LockScopeImage = bottypes.LockScopeImage
)

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
}

type Metrics interface {
	ObserveBotAskAccepted()
}

type DrawBridge interface {
	HandleIncomingDrawImageEdit(ctx context.Context, meta *MessageMeta, imageURL, prompt string, observeAccepted bool)
	LoadPreviousDrawState(ctx context.Context, meta *MessageMeta, prompt string) (hasState bool)
	HandleDrawImageCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand)
}

type AnswerBridge interface {
	RunImageAnswerPipeline(ctx context.Context, meta *MessageMeta, prompt string, imageData []byte, mimeType string)
	SupportsVision() bool
}

//nolint:interfacebloat // 이미지 명령 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	RejectIfBanned(meta *MessageMeta) bool
	ObserveIgnoredCommand()
	SendReplyWithPolicy(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	ResolveActiveSessionUnderLock(ctx context.Context, meta *MessageMeta) bool
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	AcquireUserLock(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	ImageLockTimeout() time.Duration
	EnqueueCommandJob(ctx context.Context, meta *MessageMeta, task func(jobCtx context.Context)) bool
	HandleGuardFailure(ctx context.Context, meta *MessageMeta, err error)
	EnsureSafeFrom(input, source string) error
	DownloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	LogImageDownloadFailure(userID string, err error, imageURL string)
}

type Deps struct {
	Runtime Runtime

	PendingImages  PendingRepository
	ObservedImages ObservedRepository
	Sessions       SessionStore
	Metrics        Metrics
	Messages       *messageprovider.Provider
	Logger         *slog.Logger
	Draw           DrawBridge
	Answer         AnswerBridge
}

type Controller struct {
	Deps Deps
}

func sessionHasPriorUserQuestion(sessionState session.Session) bool {
	for _, turn := range slices.Backward(sessionState.Turns) {
		if len(turn.Content) == 0 {
			continue
		}

		if turn.Role == "user" || turn.Role == "User" || turn.Role == "USER" {
			return true
		}
	}

	return false
}
