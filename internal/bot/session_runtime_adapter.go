package bot

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
)

type serviceSessionRuntime struct{ *Service }

func (r serviceSessionRuntime) SendSessionReply(ctx context.Context, meta *messageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func (r serviceSessionRuntime) AcquireSessionUserLock(ctx context.Context, meta *messageContext, scope sessioncmd.UserLockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
}

func (r serviceSessionRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *messageContext) bool {
	return r.resolveActiveSessionUnderLock(ctx, meta)
}

func (r serviceSessionRuntime) AcquireAskLockForMutation(ctx context.Context, meta *messageContext) func() {
	return r.acquireAskLockForMutation(ctx, meta)
}

func (s *Service) sessionCmdDeps() sessioncmd.Deps {
	s = ensureServiceNilGuards(s)

	return sessioncmd.Deps{
		Catalog:               s.catalog,
		MetadataRepo:          s.metadataRepo,
		Sessions:              s.sessions,
		Memory:                s.memory,
		Logger:                s.logger,
		Messages:              s.messages,
		SessionMaxListSize:    s.sessionMaxListSize,
		SessionMaxPinned:      s.sessionMaxPinned,
		SessionAllowedModels:  s.sessionAllowedModels,
		DefaultChatModel:      s.defaultChatModel,
		SessionTemperatureMin: s.sessionTemperatureMin,
		SessionTemperatureMax: s.sessionTemperatureMax,
		LongTermMemoryEnabled: s.longTermMemoryEnabled,
		Runtime:               serviceSessionRuntime{s},
	}
}
