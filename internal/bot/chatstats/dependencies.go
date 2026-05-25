package chatstats

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type MessageMeta struct {
	RoomID           string
	ThreadID         string
	UserID           string
	SenderName       string
	ChatLogID        string
	RoomType         string
	RoomLinkID       string
	ObservedThreadID string
	ThreadScope      int
	Mentions         []MentionTarget
	sessionModel     string
}

func NewMessageMeta() *MessageMeta { return &MessageMeta{} }

func (m *MessageMeta) SetSessionModel(model string) { m.sessionModel = model }

func (m *MessageMeta) SessionModel() string {
	if m == nil {
		return ""
	}

	return m.sessionModel
}

type MentionTarget struct {
	UserID   string
	Nickname string
	At       []int
	Len      int
}

type NicknameHistoryEntry struct {
	OldNickname string
	NewNickname string
	Timestamp   int64
}

type Scope struct {
	RoomID   string
	UserID   string
	ThreadID string
}

type ReplyPolicy struct {
	FailureLog string
}

type Analytics interface {
	QueryRecentMessages(ctx context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error)
	QueryMemberStats(ctx context.Context, req iris.QueryMemberStatsRequest) (*iris.StatsResponse, error)
	GetMembers(ctx context.Context, chatID int64) (*iris.MemberListResponse, error)
	GetRoomUserEvents(ctx context.Context, chatID, userID int64, limit int, after int64) ([]iris.RoomEventRecord, error)
}

type CursorStore interface {
	Load(ctx context.Context, scope Scope) (int64, bool, error)
	Store(ctx context.Context, scope Scope, cursor int64) error
}

type TaskQueue interface {
	TrySubmit(task func()) bool
}

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type Metrics interface {
	ObserveBotGenerationFailure()
}

type NicknameHistoryLookup interface {
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type ProfileHistoryLookup interface {
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type Dependencies struct {
	Analytics         Analytics
	Cursors           CursorStore
	SummaryPool       TaskQueue
	Generator         Generator
	Messages          *messageprovider.Provider
	Prompts           *prompt.Store
	Metrics           Metrics
	Logger            *slog.Logger
	NicknameHistory   NicknameHistoryLookup
	ProfileHistory    ProfileHistoryLookup
	GenerationTimeout time.Duration

	RejectIfBanned                func(meta *MessageMeta) bool
	SendReplyWithPolicy           func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	SendChatAnalyticsError        func(ctx context.Context, meta *MessageMeta, detail string)
	HandleAnswerBlocked           func(ctx context.Context, meta *MessageMeta, err error)
	ValidateGeneratedAnswer       func(answer string) error
	NewGenerationContext          func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	MentionTargetsWithPromptNames func(prompt string, targets []MentionTarget) []MentionTarget
}

type Controller struct {
	analytics         Analytics
	cursors           CursorStore
	summaryPool       TaskQueue
	generator         Generator
	messages          *messageprovider.Provider
	prompts           *prompt.Store
	metrics           Metrics
	logger            *slog.Logger
	nicknameHistory   NicknameHistoryLookup
	profileHistory    ProfileHistoryLookup
	generationTimeout time.Duration

	rejectIfBanned                func(meta *MessageMeta) bool
	sendReplyWithPolicy           func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	sendChatAnalyticsError        func(ctx context.Context, meta *MessageMeta, detail string)
	handleAnswerBlocked           func(ctx context.Context, meta *MessageMeta, err error)
	validateGeneratedAnswer       func(answer string) error
	newGenerationContext          func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	mentionTargetsWithPromptNames func(prompt string, targets []MentionTarget) []MentionTarget
}

func NewController(deps Dependencies) Controller {
	return Controller{
		analytics:                     deps.Analytics,
		cursors:                       deps.Cursors,
		summaryPool:                   deps.SummaryPool,
		generator:                     deps.Generator,
		messages:                      deps.Messages,
		prompts:                       deps.Prompts,
		metrics:                       deps.Metrics,
		logger:                        deps.Logger,
		nicknameHistory:               deps.NicknameHistory,
		profileHistory:                deps.ProfileHistory,
		generationTimeout:             deps.GenerationTimeout,
		rejectIfBanned:                deps.RejectIfBanned,
		sendReplyWithPolicy:           deps.SendReplyWithPolicy,
		sendChatAnalyticsError:        deps.SendChatAnalyticsError,
		handleAnswerBlocked:           deps.HandleAnswerBlocked,
		validateGeneratedAnswer:       deps.ValidateGeneratedAnswer,
		newGenerationContext:          deps.NewGenerationContext,
		mentionTargetsWithPromptNames: deps.MentionTargetsWithPromptNames,
	}
}

func NormalizeScope(scope Scope) Scope {
	return Scope{
		RoomID:   strings.TrimSpace(scope.RoomID),
		UserID:   strings.TrimSpace(scope.UserID),
		ThreadID: strings.TrimSpace(scope.ThreadID),
	}
}

func ScopeFromMeta(meta *MessageMeta) Scope {
	if meta == nil {
		return Scope{}
	}

	scope := Scope{
		RoomID:   strings.TrimSpace(meta.RoomID),
		UserID:   strings.TrimSpace(meta.UserID),
		ThreadID: "",
	}

	if meta.ThreadScope > 1 {
		scope.ThreadID = strings.TrimSpace(meta.ObservedThreadID)
	}

	return NormalizeScope(scope)
}

func nicknameHistoryDisplayValue(value, placeholder string) string {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return placeholder
	}

	return trimmed
}

func normalizeEventTimestamp(timestamp int64) int64 {
	const millisecondEpochThreshold = int64(1_000_000_000_000)

	if timestamp >= millisecondEpochThreshold || timestamp <= -millisecondEpochThreshold {
		return timestamp / 1000
	}

	return timestamp
}

func latestNicknameFromHistory(history []NicknameHistoryEntry) string {
	if len(history) == 0 {
		return ""
	}

	if nickname := strings.TrimSpace(history[0].NewNickname); nickname != "" {
		return nickname
	}

	return strings.TrimSpace(history[0].OldNickname)
}

func maxRoomEventID(records []iris.RoomEventRecord) int64 {
	var maxID int64

	for i := range records {
		if records[i].ID > maxID {
			maxID = records[i].ID
		}
	}

	return maxID
}

func truncatedHash(input string) string {
	const maxHexChars = 32

	sum := sha256.Sum256([]byte(input))
	h := hex.EncodeToString(sum[:])

	if len(h) <= maxHexChars {
		return h
	}

	return h[:maxHexChars]
}
