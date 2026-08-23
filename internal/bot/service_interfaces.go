package bot

import (
	"context"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type sessionStore interface {
	simSessionStore
	AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
	AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
}

type simSessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type userPreferencesStore interface {
	ThreadRepliesEnabled(ctx context.Context, userID string) (bool, error)
	SetThreadRepliesEnabled(ctx context.Context, userID string, enabled bool) error
	PersonaID(ctx context.Context, userID string) (string, error)
	SetPersonaID(ctx context.Context, userID, personaID string) error
}

type personaPromptCatalog interface {
	Developer(id string) (persona.DeveloperParts, bool)
	StructuredDeveloper(id string) (persona.DeveloperParts, bool)
}

type skillPromptCatalog interface {
	DeveloperPrompt() string
}

type simStateStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (simstate.SimState, bool, error)
	Save(ctx context.Context, roomID, threadID, userID string, state simstate.SimState) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
	LoadSnapshot(ctx context.Context, roomID, threadID, userID string) (simstate.SimState, bool, error)
	SaveSnapshot(ctx context.Context, roomID, threadID, userID string, state simstate.SimState) error
}

// simStateSerializer는 시뮬레이션 상태의 직렬화/역직렬화를 담당한다.
type simStateSerializer interface {
	Export(state simstate.SimState) (string, error)
	Import(raw string) (simstate.SimState, error)
}

type simCheckpointStore interface {
	LoadCheckpoint(ctx context.Context, roomID, threadID, userID string) (simstate.Checkpoint, bool, error)
	SaveCheckpoint(ctx context.Context, roomID, threadID, userID string, checkpoint simstate.Checkpoint) error
	ResetCheckpoint(ctx context.Context, roomID, threadID, userID string) error
}

type simHistoryStore interface {
	Append(ctx context.Context, roomID, threadID, userID string, record simstate.TurnRecord) error
	LoadAll(ctx context.Context, roomID, threadID, userID string) ([]simstate.TurnRecord, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type streamGenerator interface {
	CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
}

type ImageGenerator interface {
	CompleteWithImage(ctx context.Context, req cliproxy.ImageCompletionRequest) (string, error)
}

type markdownReplier interface {
	SendMarkdownReplyConfirmed(ctx context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error)
}

type structuredOutputRenderer interface {
	Render(resp *botresponse.AssistantResponse, ctx botresponse.RenderContext) (string, error)
}

type replier interface {
	SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error)
}

type promptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type hangangReporter interface {
	Report(ctx context.Context) (string, error)
}
