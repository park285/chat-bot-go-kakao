package bot

import (
	"context"
	"errors"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// 참조 이미지 라우팅 테스트는 저장소 대신 실행 단계 전이를 검증하는 메모리 더블을 주입한다.
// 예약/claim/과금의 실제 PostgreSQL 계약은 quota의 통합 테스트가 검증한다.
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
