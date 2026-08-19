package bot

import (
	"context"
	"sync"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

type mentionInboxClaimLocks struct {
	mu      sync.Mutex
	entries map[string]*mentionInboxClaimLock
}

type mentionInboxClaimLock struct {
	mu    sync.Mutex
	users int
}

func (delivery *mentionInboxDelivery) handleLockedClaim(
	ctx context.Context,
	claimID string,
	roomID string,
	userID string,
	openChat bool,
) (bool, bool) {
	unlock := delivery.claimLocks.lock(claimID)
	defer unlock()

	claim, found, err := delivery.repository.LoadActiveClaim(ctx, roomID, userID)
	if err != nil {
		return false, delivery.failDigest(ctx, mentioninbox.Claim{ID: claimID}, 0, err, "mention_digest_load_failed")
	}

	if !found {
		return false, true
	}

	if claim.ID != claimID {
		return true, true
	}

	return false, delivery.handleClaim(ctx, claim, roomID, userID, openChat)
}

func (locks *mentionInboxClaimLocks) lock(claimID string) func() {
	locks.mu.Lock()

	if locks.entries == nil {
		locks.entries = make(map[string]*mentionInboxClaimLock)
	}

	entry := locks.entries[claimID]
	if entry == nil {
		entry = &mentionInboxClaimLock{}
		locks.entries[claimID] = entry
	}

	entry.users++
	locks.mu.Unlock()

	entry.mu.Lock()

	return func() {
		entry.mu.Unlock()

		locks.mu.Lock()

		entry.users--

		if entry.users == 0 {
			delete(locks.entries, claimID)
		}

		locks.mu.Unlock()
	}
}
