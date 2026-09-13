package app

import (
	"context"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/webhook"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/stock"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type builtBotRuntime struct {
	Analytics  *analytics.Repository
	Handler    webhook.MessageHandler
	Service    *bot.Service
	IrisClient *iris.APIClient
}

type botMemoryContextContract interface {
	ThreadRepliesEnabled(ctx context.Context, userID string) (bool, error)
	SetThreadRepliesEnabled(ctx context.Context, userID string, enabled bool) error
	PersonaID(ctx context.Context, userID string) (string, error)
	SetPersonaID(ctx context.Context, userID, personaID string) error
}

type botBuildInput struct {
	Analytics                  *analytics.Repository
	Cfg                        *config.Config
	Logger                     *slog.Logger
	Metrics                    *observability.Metrics
	ValkeyClient               valkey.Client
	SessionStore               *session.Store
	Catalog                    *session.ValkeySessionCatalog // nil이면 세션 관리 비활성화
	MetadataRepo               *session.PGMetadataRepo       // nil이면 메타데이터 비활성화
	MetadataPool               *pgxpool.Pool
	MsgProvider                *messageprovider.Provider
	PromptStore                *prompt.Store
	UserTemplateStore          *prompt.UserTemplateStore
	PersonaRegistry            *persona.Registry
	SkillRegistry              *skill.Registry
	QuotaPool                  *pgxpool.Pool
	LawProvider                *lawbot.Provider
	LawSystemPrompt            string
	LawDeveloperPrompt         string
	LawStructuredSystemPrompt  string
	LawKeywordSystemPrompt     string
	LawKeywordExtractionPrompt string
	LawFollowUpDeveloperPrompt string
	LawNoResultsMsg            string
}

type boundaryClients struct {
	Guard             *promptguard.Guard
	CLIProxyClient    *cliproxy.Client
	Generator         chatGenerator
	NativeWebSearch   bool
	WebSearchGrounder websearch.Grounder
	IrisClient        *iris.APIClient
	ContextClient     botMemoryContextContract
	HangangReporter   *hangang.Reporter
	StockCards        *stock.CardGenerator
}

type replyRuntime struct {
	ReplySender interface {
		SendReplyConfirmed(context.Context, types.ReplyCommand) (irisreply.DeliveryOutcome, error)
	}
	ImageReplier interface {
		SendImageReply(context.Context, draw.ImageReplyCommand) error
	}
	MarkdownReplier interface {
		SendMarkdownReplyConfirmed(context.Context, types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error)
	}
}

type imageRuntime struct {
	ImageCreator   draw.ImageCreator
	QuotaEnforcer  *quota.Enforcer
	ObservedStore  *imageobserved.ValkeyStore
	DrawStateStore *draw.ValkeyDrawStateStore
	UserLocker     userlock.Locker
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
	Admin    *adminchat.Options
	Sim      simStores
}
