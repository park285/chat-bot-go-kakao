package draw

import (
	"context"
	"log/slog"
	"reflect"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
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
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
}

type ImageDownloadResult struct {
	Data     []byte
	MIMEType string
}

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

func (m *MessageMeta) sessionKeyArgs() sessionStoreKeys {
	if m.ActiveSessionID != "" {
		return sessionStoreKeys{roomID: m.ActiveSessionID}
	}

	return sessionStoreKeys{
		roomID:   m.RoomID,
		threadID: m.sessionThreadKey(),
		userID:   m.UserID,
	}
}

func (m *MessageMeta) sessionThreadKey() string {
	if m == nil {
		return ""
	}

	return strings.TrimSpace(m.ThreadID)
}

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

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
}

type PromptGuard interface {
	EnsureSafeFrom(input, source string) error
}

type TaskQueue interface {
	TrySubmit(task func()) bool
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

type ReplyPolicy struct {
	FailureLog string
}

type LockScope string

const (
	LockScopeAsk   LockScope = "ask"
	LockScopeImage LockScope = "image"
	LockScopeDraw  LockScope = "draw"
)

//nolint:dupl // Dependencies-Controller 구조체 쌍은 Go 의존성 주입 패턴의 고유한 중복이다.
type Dependencies struct {
	Sessions     SessionStore
	ImageCreator ImageCreator
	ImageReplier ReplySender
	Guard        PromptGuard
	Messages     *messageprovider.Provider
	Prompts      *prompt.Store
	Metrics      Metrics
	Logger       *slog.Logger
	DrawPool     TaskQueue
	DrawStates   StateRepository

	DownloadImage func(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	ReserveQuota  func(ctx context.Context, userID string) (int, *QuotaExceeded, bool, error)
	QuotaLimit    func() int

	NewGenerationContext func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	NewDependencyContext func(ctx context.Context) (context.Context, context.CancelFunc)
	AcquireUserLock      func(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	AskLockTimeout       func() time.Duration
	ImageLockTimeout     func() time.Duration

	RejectIfBanned                   func(meta *MessageMeta) bool
	SkipThreadedImageIfGraftNotReady func(meta *MessageMeta) bool
	ResolveActiveSessionUnderLock    func(ctx context.Context, meta *MessageMeta) bool
	ObserveIgnoredCommand            func()
	SendReplyWithPolicy              func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	SendResponseMention              func(ctx context.Context, meta *MessageMeta, failureLog string)
	HandleGuardFailure               func(ctx context.Context, meta *MessageMeta, err error)
	FinalizeAnswer                   func(ctx context.Context, meta *MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string)
	LogImageDownloadFailure          func(userID string, err error, imageURL string)
	IsImageQuotaExemptRoom           func(meta *MessageMeta) bool
	IsImageQuotaExemptUser           func(meta *MessageMeta) bool
}

//nolint:dupl // Dependencies-Controller 구조체 쌍은 Go 의존성 주입 패턴의 고유한 중복이다.
type Controller struct {
	sessions     SessionStore
	imageCreator ImageCreator
	imageReplier ReplySender
	guard        PromptGuard
	messages     *messageprovider.Provider
	prompts      *prompt.Store
	metrics      Metrics
	logger       *slog.Logger
	drawPool     TaskQueue
	drawStates   StateRepository

	downloadImageFn func(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	reserveQuota    func(ctx context.Context, userID string) (int, *QuotaExceeded, bool, error)
	quotaLimit      func() int

	newGenerationContext func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	newDependencyContext func(ctx context.Context) (context.Context, context.CancelFunc)
	acquireUserLock      func(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	askLockTimeout       func() time.Duration
	imageLockTimeout     func() time.Duration

	rejectIfBanned                   func(meta *MessageMeta) bool
	skipThreadedImageIfGraftNotReady func(meta *MessageMeta) bool
	resolveActiveSessionUnderLock    func(ctx context.Context, meta *MessageMeta) bool
	observeIgnoredCommand            func()
	sendReplyWithPolicy              func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	sendResponseMention              func(ctx context.Context, meta *MessageMeta, failureLog string)
	handleGuardFailure               func(ctx context.Context, meta *MessageMeta, err error)
	finalizeAnswer                   func(ctx context.Context, meta *MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string)
	logImageDownloadFailure          func(userID string, err error, imageURL string)
	isImageQuotaExemptRoom           func(meta *MessageMeta) bool
	isImageQuotaExemptUser           func(meta *MessageMeta) bool
}

func NewController(deps Dependencies) Controller {
	return Controller{
		sessions:                         deps.Sessions,
		imageCreator:                     deps.ImageCreator,
		imageReplier:                     deps.ImageReplier,
		guard:                            deps.Guard,
		messages:                         deps.Messages,
		prompts:                          deps.Prompts,
		metrics:                          deps.Metrics,
		logger:                           deps.Logger,
		drawPool:                         deps.DrawPool,
		drawStates:                       deps.DrawStates,
		downloadImageFn:                  deps.DownloadImage,
		reserveQuota:                     deps.ReserveQuota,
		quotaLimit:                       deps.QuotaLimit,
		newGenerationContext:             deps.NewGenerationContext,
		newDependencyContext:             deps.NewDependencyContext,
		acquireUserLock:                  deps.AcquireUserLock,
		askLockTimeout:                   deps.AskLockTimeout,
		imageLockTimeout:                 deps.ImageLockTimeout,
		rejectIfBanned:                   deps.RejectIfBanned,
		skipThreadedImageIfGraftNotReady: deps.SkipThreadedImageIfGraftNotReady,
		resolveActiveSessionUnderLock:    deps.ResolveActiveSessionUnderLock,
		observeIgnoredCommand:            deps.ObserveIgnoredCommand,
		sendReplyWithPolicy:              deps.SendReplyWithPolicy,
		sendResponseMention:              deps.SendResponseMention,
		handleGuardFailure:               deps.HandleGuardFailure,
		finalizeAnswer:                   deps.FinalizeAnswer,
		logImageDownloadFailure:          deps.LogImageDownloadFailure,
		isImageQuotaExemptRoom:           deps.IsImageQuotaExemptRoom,
		isImageQuotaExemptUser:           deps.IsImageQuotaExemptUser,
	}
}

func noopCancel() {}

func (s Controller) generationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if s.newGenerationContext == nil {
		return context.WithTimeout(ctx, timeout)
	}

	return s.newGenerationContext(ctx, timeout)
}

func (s Controller) dependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	if s.newDependencyContext == nil {
		return context.WithCancel(ctx)
	}

	return s.newDependencyContext(ctx)
}

func (s Controller) userLock(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool) {
	if s.acquireUserLock == nil {
		return noopCancel, true
	}

	return s.acquireUserLock(ctx, meta, scope, ttl)
}

func (s Controller) askTimeout() time.Duration {
	if s.askLockTimeout == nil {
		return drawImageTimeout
	}

	return s.askLockTimeout()
}

func (s Controller) imageTimeout() time.Duration {
	if s.imageLockTimeout == nil {
		return drawImageTimeout
	}

	return s.imageLockTimeout()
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
