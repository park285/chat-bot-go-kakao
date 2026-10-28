package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	answercontracts "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (r serviceRuntime) SendSessionReply(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceRuntime) AcquireSessionUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, scope, ttl)
}

// 채팅 /reset 경로의 잠금 거절이다. 점유·키·backend 오류는 acquireUserLock이 이미 기록하고 사용자에게
// 알렸으므로 원인을 다시 나누지 않고 거절만 전한다.
var errChatTargetLockRejected = errors.New("chat session target lock rejected")

func (r serviceRuntime) AcquireTargetLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope) (func(), error) {
	ttl := sessioncmd.SessionLockTimeout

	if scope == types.LockScopeAsk {
		ttl += userLockSlack
	}

	release, ok := r.acquireUserLock(ctx, meta, scope, ttl)
	if !ok {
		return nil, fmt.Errorf("%s lock: %w", scope, errChatTargetLockRejected)
	}

	return release, nil
}

func sessionCmdDeps(s *Service) sessioncmd.Deps {
	deps := sessioncmd.Deps{
		Catalog:            s.catalog,
		MetadataRepo:       s.metadataRepo,
		Sessions:           s.sessions,
		Logger:             s.logger,
		Messages:           s.messages,
		SessionMaxCount:    s.sessionMaxCount,
		SessionMaxListSize: s.sessionMaxListSize,
		SessionMaxPinned:   s.sessionMaxPinned,
		Runtime:            serviceRuntime{s},
	}

	if coordinator, ok := s.questionStatus.Usage.(sessioncmd.SessionReplyDeletionCoordinator); ok {
		deps.ReplyOutbox = coordinator
	}

	return deps
}

type serviceSessionDeps struct {
	catalog            sessioncmd.Catalog
	metadataRepo       sessionMetadataRepo
	sessionMaxCount    int
	sessionMaxListSize int
	sessionMaxPinned   int
	defaultChatModel   string
}

func newServiceSessionDeps(opts *Options) *serviceSessionDeps {
	return &serviceSessionDeps{
		catalog:            opts.Catalog,
		metadataRepo:       opts.MetadataRepo,
		sessionMaxCount:    defaultSessionMaxCount(opts.SessionMaxCount),
		sessionMaxListSize: defaultSessionMaxListSize(opts.SessionMaxListSize),
		sessionMaxPinned:   defaultSessionMaxPinned(opts.SessionMaxPinned),
		defaultChatModel:   strings.TrimSpace(opts.DefaultChatModel),
	}
}

// sessionMetadataRepo는 세션 명령과 답변 기록이 실제 사용하는 두 소비자 계약을 조립한다.
type sessionMetadataRepo interface {
	sessioncmd.MetadataRepo
	answercontracts.SessionMetadataRepo
}
