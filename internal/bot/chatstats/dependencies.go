package chatstats

import (
	"context"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	promptguard "github.com/park285/shared-go/pkg/promptguard"
	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type MessageMeta = bottypes.MessageContext

type MentionTarget = bottypes.IncomingMentionTarget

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

type ReplyPolicy = bottypes.ReplyPolicy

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

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type PromptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type Metrics interface {
	ObserveBotGenerationFailure()
}

type ProfileHistoryLookup interface {
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type Deps struct {
	Analytics         Analytics
	Cursors           CursorStore
	SummaryPool       TaskQueue
	Generator         Generator
	Guard             PromptGuard
	Messages          *messageprovider.Provider
	Prompts           *prompt.Store
	Metrics           Metrics
	Logger            *slog.Logger
	ProfileHistory    ProfileHistoryLookup
	GenerationTimeout time.Duration
	JobTimeout        time.Duration
	MaxQueueAge       time.Duration
	AcquirePaidWork   func(ctx context.Context, meta *MessageMeta) (func(), bool)

	RejectIfBanned                func(meta *MessageMeta) bool
	SendReplyWithPolicy           func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	SendChatAnalyticsError        func(ctx context.Context, meta *MessageMeta, detail string)
	HandleAnswerBlocked           func(ctx context.Context, meta *MessageMeta, err error)
	ValidateGeneratedAnswer       func(answer string) error
	NewGenerationContext          func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	MentionTargetsWithPromptNames func(prompt string, targets []MentionTarget) []MentionTarget
}

type Dependencies = Deps

type Controller struct {
	Deps Deps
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
	trimmed := chatStatsDisplayName(value)
	if trimmed == "" {
		return placeholder
	}

	return trimmed
}

func chatStatsDisplayName(value string) string {
	return strings.TrimSpace(plaintext.StripBidiControls(value))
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
	return bottypes.TruncatedHash(input)
}
