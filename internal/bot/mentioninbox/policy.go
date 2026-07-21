package mentioninbox

import (
	"strings"
	"time"
)

type Policy struct {
	Enabled         bool
	DisabledRoomIDs []string
	DisabledUserIDs []string
	BannedUserIDs   []string
	BannedRoomIDs   []string
	RecentWindow    time.Duration
	Retention       time.Duration
	ClaimLimit      int
}

type normalizedPolicy struct {
	access        AccessPolicy
	bannedUserIDs map[string]struct{}
	bannedRoomIDs map[string]struct{}
	recentWindow  time.Duration
	retention     time.Duration
	claimLimit    int
}

type AccessPolicy struct {
	enabled         bool
	disabledRoomIDs map[string]struct{}
	disabledUserIDs map[string]struct{}
}

func NewAccessPolicy(enabled bool, disabledRoomIDs, disabledUserIDs []string) AccessPolicy {
	return AccessPolicy{
		enabled:         enabled,
		disabledRoomIDs: normalizedSet(disabledRoomIDs),
		disabledUserIDs: normalizedSet(disabledUserIDs),
	}
}

func (policy AccessPolicy) Allows(roomID, userID string) bool {
	return policy.BlockedScope(roomID, userID) == ""
}

func (policy AccessPolicy) BlockedScope(roomID, userID string) string {
	if !policy.enabled {
		return PolicyScopeGlobal
	}

	if _, disabled := policy.disabledRoomIDs[strings.TrimSpace(roomID)]; disabled {
		return PolicyScopeRoom
	}

	if _, disabled := policy.disabledUserIDs[strings.TrimSpace(userID)]; disabled {
		return PolicyScopeUser
	}

	return ""
}

func (policy Policy) normalized() normalizedPolicy {
	recentWindow := max(policy.RecentWindow, 0)

	retention := policy.Retention
	if retention <= 0 {
		retention = DefaultRetention
	}

	claimLimit := policy.ClaimLimit
	if claimLimit <= 0 || claimLimit > MaxClaimItems {
		claimLimit = MaxClaimItems
	}

	return normalizedPolicy{
		access:        NewAccessPolicy(policy.Enabled, policy.DisabledRoomIDs, policy.DisabledUserIDs),
		bannedUserIDs: normalizedSet(policy.BannedUserIDs),
		bannedRoomIDs: normalizedSet(policy.BannedRoomIDs),
		recentWindow:  recentWindow,
		retention:     retention,
		claimLimit:    claimLimit,
	}
}

func normalizedSet(values []string) map[string]struct{} {
	if len(values) == 0 {
		return nil
	}

	result := make(map[string]struct{}, len(values))
	for _, value := range values {
		value = strings.TrimSpace(value)
		if value == "" {
			continue
		}

		result[value] = struct{}{}
	}

	if len(result) == 0 {
		return nil
	}

	return result
}

func (policy AccessPolicy) disabledRoom(roomID string) bool {
	_, disabled := policy.disabledRoomIDs[strings.TrimSpace(roomID)]

	return disabled
}

func (policy normalizedPolicy) bannedUser(userID string) bool {
	_, ok := policy.bannedUserIDs[strings.TrimSpace(userID)]

	return ok
}

func (policy normalizedPolicy) bannedRoom(roomID string) bool {
	_, ok := policy.bannedRoomIDs[strings.TrimSpace(roomID)]

	return ok
}
