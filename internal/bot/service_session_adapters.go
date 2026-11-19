package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"

	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var errChatTargetLockRejected = errors.New("chat session target lock rejected")

func (r serviceRuntime) AcquireTargetLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope) (func(), error) {
	ttl := sessioncmd.CommandLockTimeout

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
		sessionMaxCount:    opts.SessionMaxCount,
		sessionMaxListSize: opts.SessionMaxListSize,
		sessionMaxPinned:   opts.SessionMaxPinned,
		defaultChatModel:   strings.TrimSpace(opts.DefaultChatModel),
	}
}

type sessionMetadataRepo interface {
	sessioncmd.MetadataRepo
	botanswer.SessionMetadataRepo
}
