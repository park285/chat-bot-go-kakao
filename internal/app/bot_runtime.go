package app

import (
	"context"
	"database/sql"
	"log/slog"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	memoryhttp "github.com/kapu/chat-bot-go-kakao/internal/memory/http"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type builtBotRuntime struct {
	Handler      iris.MessageHandler
	Service      *bot.Service
	IrisClient   *iris.H2CClient
	MemoryClient *memoryhttp.Client
}

//nolint:interfacebloat // App wiring keeps bot memory and user chat settings on one boundary client.
type botMemoryContextContract interface {
	LoadContext(ctx context.Context, roomID, threadID, userID, query string) (memcapture.Context, error)
	ResetMemory(ctx context.Context, roomID, userID string) error
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
	GetChatSettings(ctx context.Context, userID string) (bot.UserChatSettings, error)
	SetChatSettings(ctx context.Context, userID string, patch bot.UserChatSettingsPatch) (bot.UserChatSettings, error)
}

type botBuildInput struct {
	Cfg                        *config.Config
	Logger                     *slog.Logger
	Metrics                    *observability.Metrics
	ValkeyClient               valkey.Client
	SessionStore               *session.Store
	Catalog                    *session.ValkeySessionCatalog // nil이면 세션 관리 비활성화
	MetadataRepo               *session.PGMetadataRepo       // nil이면 메타데이터 비활성화
	MsgProvider                *messageprovider.Provider
	PromptStore                *prompt.Store
	UserTemplateStore          *prompt.UserTemplateStore
	QuotaDB                    *sql.DB
	LawProvider                *lawbot.Provider
	LawSystemPrompt            string
	LawStructuredSystemPrompt  string
	LawKeywordExtractionPrompt string
	LawNoResultsMsg            string
}

type boundaryClients struct {
	Guard          *security.Guard
	CLIProxyClient *cliproxy.Client
	IrisClient     *iris.H2CClient
	MemoryClient   *memoryhttp.Client
	Publisher      interface {
		Publish(context.Context, *memcapture.CaptureRequest) error
	}
	ContextClient   botMemoryContextContract
	HangangReporter *hangang.Reporter
}

type replyRuntime struct {
	ReplySender interface {
		SendReply(context.Context, bot.ReplyCommand) error
	}
	ImageReplier interface {
		SendImageReply(context.Context, bot.ImageReplyCommand) error
	}
	MarkdownReplier interface {
		SendMarkdownReply(context.Context, bot.MarkdownReplyCommand) error
	}
}

type imageRuntime struct {
	ImageCreator   imageCreatorIface
	QuotaEnforcer  *quota.Enforcer
	PendingStore   *botimage.ValkeyPendingStore
	ObservedStore  *botimage.ValkeyObservedStore
	DrawStateStore *draw.ValkeyDrawStateStore
	UserLocker     *userlock.ValkeyLocker
}

type simStores struct {
	StateStore      *simstate.Store
	SessionStore    *simstate.SessionStore
	CheckpointStore *simstate.Store
	HistoryStore    *simstate.HistoryStore
}

type botCoreDeps struct {
	Boundary boundaryClients
	Reply    replyRuntime
	Image    imageRuntime
	Admin    *bot.AdminOptions
	Sim      simStores
}
