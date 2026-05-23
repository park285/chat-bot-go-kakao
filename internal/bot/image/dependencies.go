package image

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type MessageMeta struct {
	RoomID             string
	ThreadID           string
	ActiveSessionID    string
	ActiveThreadID     string
	SessionModel       string
	SessionTemperature *float64
	ThreadScope        int
	ObservedThreadID   string
	ChatLogID          string
	RoomType           string
	RoomLinkID         string
	UserID             string
	SenderName         string
}

type sessionStoreKeys struct {
	roomID   string
	threadID string
	userID   string
}

func (m *MessageMeta) SessionKeyArgs() sessionStoreKeys {
	if m == nil {
		return sessionStoreKeys{}
	}

	if m.ActiveSessionID != "" {
		return sessionStoreKeys{roomID: m.ActiveSessionID}
	}

	return sessionStoreKeys{
		roomID:   m.RoomID,
		threadID: m.SessionThreadKey(),
		userID:   m.UserID,
	}
}

func (m *MessageMeta) SessionThreadKey() string {
	if m == nil {
		return ""
	}

	return m.ThreadID
}

type ImageDownloadResult struct {
	Data     []byte
	MIMEType string
}

type ReplyPolicy struct {
	FailureLog string
}

type LockScope string

const (
	LockScopeAsk   LockScope = "ask"
	LockScopeImage LockScope = "image"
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
}

type Dependencies struct {
	PendingImages  PendingRepository
	ObservedImages ObservedRepository
	Sessions       SessionStore
	Metrics        Metrics
	Messages       *messageprovider.Provider
	Logger         *slog.Logger
	Draw           DrawBridge
	Answer         AnswerBridge

	RejectIfBanned              func(meta *MessageMeta) bool
	ObserveIgnoredCommand       func()
	SendReplyWithPolicy         func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	ResolveActiveSessionUnderLock func(ctx context.Context, meta *MessageMeta) bool
	NewDependencyContext        func(ctx context.Context) (context.Context, context.CancelFunc)
	AcquireUserLock             func(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	ImageLockTimeout            func() time.Duration
	NewJobContext               func(ctx context.Context) context.Context
	EnqueueCommandJob           func(task func()) bool
	HandleGuardFailure          func(ctx context.Context, meta *MessageMeta, err error)
	EnsureSafeFrom              func(input, source string) error
	DownloadImage               func(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	LogImageDownloadFailure     func(userID string, err error, imageURL string)
}

type Controller struct {
	pendingImages  PendingRepository
	observedImages ObservedRepository
	sessions       SessionStore
	metrics        Metrics
	messages       *messageprovider.Provider
	logger         *slog.Logger
	draw           DrawBridge
	answer         AnswerBridge

	rejectIfBanned              func(meta *MessageMeta) bool
	observeIgnoredCommand       func()
	sendReplyWithPolicy         func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	resolveActiveSessionUnderLock func(ctx context.Context, meta *MessageMeta) bool
	newDependencyContext        func(ctx context.Context) (context.Context, context.CancelFunc)
	acquireUserLock             func(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	imageLockTimeout            func() time.Duration
	newJobContext               func(ctx context.Context) context.Context
	enqueueCommandJob           func(task func()) bool
	handleGuardFailure          func(ctx context.Context, meta *MessageMeta, err error)
	ensureSafeFrom              func(input, source string) error
	downloadImageFn             func(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	logImageDownloadFailure     func(userID string, err error, imageURL string)
}

func NewController(deps Dependencies) Controller {
	return Controller{
		pendingImages:               deps.PendingImages,
		observedImages:              deps.ObservedImages,
		sessions:                    deps.Sessions,
		metrics:                     deps.Metrics,
		messages:                    deps.Messages,
		logger:                      deps.Logger,
		draw:                        deps.Draw,
		answer:                      deps.Answer,
		rejectIfBanned:              deps.RejectIfBanned,
		observeIgnoredCommand:       deps.ObserveIgnoredCommand,
		sendReplyWithPolicy:         deps.SendReplyWithPolicy,
		resolveActiveSessionUnderLock: deps.ResolveActiveSessionUnderLock,
		newDependencyContext:        deps.NewDependencyContext,
		acquireUserLock:             deps.AcquireUserLock,
		imageLockTimeout:            deps.ImageLockTimeout,
		newJobContext:               deps.NewJobContext,
		enqueueCommandJob:           deps.EnqueueCommandJob,
		handleGuardFailure:          deps.HandleGuardFailure,
		ensureSafeFrom:              deps.EnsureSafeFrom,
		downloadImageFn:             deps.DownloadImage,
		logImageDownloadFailure:     deps.LogImageDownloadFailure,
	}
}

func (c Controller) dependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	if c.newDependencyContext == nil {
		return context.WithCancel(ctx)
	}

	return c.newDependencyContext(ctx)
}

func (c Controller) lockTimeout() time.Duration {
	if c.imageLockTimeout == nil {
		return 10 * time.Minute
	}

	return c.imageLockTimeout()
}

func sessionHasPriorUserQuestion(sessionState session.Session) bool {
	for i := len(sessionState.Turns) - 1; i >= 0; i-- {
		turn := sessionState.Turns[i]
		if len(turn.Content) == 0 {
			continue
		}

		if turn.Role == "user" || turn.Role == "User" || turn.Role == "USER" {
			return true
		}
	}

	return false
}

type completionRequest struct {
	Messages       []cliproxy.Message
	InputImages    []cliproxy.ImageGenerationInputImage
	CacheKey       string
	AllowWebSearch bool
	Model          string
}
