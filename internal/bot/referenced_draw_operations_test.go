package bot

import (
	"context"
	"errors"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type routingDrawOperations struct {
	mu     sync.Mutex
	states map[string]quota.DrawState
}

func installRoutingDrawOperations(svc *Service) {
	svc.controllers.draw.Deps.Operations = &routingDrawOperations{states: make(map[string]quota.DrawState)}
}

func (r *routingDrawOperations) ReserveDraw(_ context.Context, meta *types.MessageContext, _ bool, _ time.Duration) (quota.DrawOperation, error) {
	if meta.CanonicalMessageID == "" {
		return quota.DrawOperation{}, errors.New("routing fixture requires canonical message identity")
	}

	r.mu.Lock()
	defer r.mu.Unlock()

	state, exists := r.states[meta.CanonicalMessageID]
	if !exists {
		state = quota.DrawReserved
		r.states[meta.CanonicalMessageID] = state
	}

	return quota.DrawOperation{MessageID: meta.CanonicalMessageID, ClaimToken: meta.CanonicalMessageID, State: state, Remaining: -1, New: !exists}, nil
}

func (r *routingDrawOperations) StartDraw(_ context.Context, op quota.DrawOperation) error {
	r.mu.Lock()
	defer r.mu.Unlock()

	if r.states[op.MessageID] != quota.DrawReserved {
		return quota.ErrDrawClaimLost
	}

	r.states[op.MessageID] = quota.DrawProviderStarted

	return nil
}

func (r *routingDrawOperations) CheckDraw(_ context.Context, op quota.DrawOperation) error {
	r.mu.Lock()
	defer r.mu.Unlock()

	if r.states[op.MessageID] != quota.DrawProviderStarted {
		return quota.ErrDrawClaimLost
	}

	return nil
}

func (r *routingDrawOperations) FinishDraw(_ context.Context, op quota.DrawOperation, state quota.DrawState) error {
	r.mu.Lock()
	defer r.mu.Unlock()

	current := r.states[op.MessageID]
	if current != quota.DrawProviderStarted && (current != quota.DrawReserved || state != quota.DrawReleased) {
		return quota.ErrDrawClaimLost
	}

	r.states[op.MessageID] = state

	return nil
}
