package chatstats

import (
	"context"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type Scope struct {
	RoomID   string
	UserID   string
	ThreadID string
}

type Analytics interface {
	QueryRecentMessages(ctx context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error)
	QueryMemberStats(ctx context.Context, req iris.QueryMemberStatsRequest) (*iris.StatsResponse, error)
	GetMembers(ctx context.Context, chatID int64) (*iris.MemberListResponse, error)
	GetRoomUserEventsBefore(ctx context.Context, chatID, userID int64, limit int, before int64) ([]iris.RoomEventRecord, error)
}

type CursorStore interface {
	Load(ctx context.Context, scope Scope) (int64, bool, error)
	Store(ctx context.Context, scope Scope, cursor int64) error
	// Rebase는 Iris 메시지 시퀀스 회귀가 확인된 범위의 커서를 새 기준점으로 교체한다.
	Rebase(ctx context.Context, scope Scope, cursor int64) error
}

type TaskQueue interface {
	TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult
}

type Generator interface {
	Complete(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error)
}

type PromptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type Metrics interface {
	ObserveBotGenerationFailure()
}

type ProfileHistoryLookup interface {
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]profile.NicknameHistoryEntry, error)
}

type Deps struct {
	Analytics       Analytics
	Cursors         CursorStore
	SummaryPool     TaskQueue
	Generator       Generator
	Guard           PromptGuard
	Messages        *messageprovider.Provider
	Prompts         *prompt.Store
	Metrics         Metrics
	Logger          *slog.Logger
	ProfileHistory  ProfileHistoryLookup
	ChatModel       string
	JobTimeout      time.Duration
	MaxQueueAge     time.Duration
	AcquirePaidWork func(ctx context.Context, meta *types.MessageContext) (func(), bool)

	SendReplyWithPolicy           func(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool
	SendChatAnalyticsError        func(ctx context.Context, meta *types.MessageContext, detail string)
	HandleAnswerBlocked           func(ctx context.Context, meta *types.MessageContext, err error)
	ValidateGeneratedAnswer       func(answer string) error
	NewGenerationContext          func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	MentionTargetsWithPromptNames func(prompt string, targets []types.IncomingMentionTarget) []types.IncomingMentionTarget
}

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

func ScopeFromMeta(meta *types.MessageContext) Scope {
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

func minRoomEventID(records []iris.RoomEventRecord) int64 {
	var minID int64

	for i := range records {
		if records[i].ID > 0 && (minID == 0 || records[i].ID < minID) {
			minID = records[i].ID
		}
	}

	return minID
}
