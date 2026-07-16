package mentioninbox

import (
	"strings"
	"time"
)

type Policy struct {
	Enabled       bool
	TargetUserIDs []string
	BannedUserIDs []string
	BannedRoomIDs []string
	RecentWindow  time.Duration
	Retention     time.Duration
	ClaimLimit    int
}

type normalizedPolicy struct {
	enabled       bool
	targetUserIDs map[string]struct{}
	bannedUserIDs map[string]struct{}
	bannedRoomIDs map[string]struct{}
	recentWindow  time.Duration
	retention     time.Duration
	claimLimit    int
}

func (policy Policy) normalized() normalizedPolicy {
	recentWindow := policy.RecentWindow
	if recentWindow <= 0 {
		recentWindow = DefaultRecentWindow
	}

	retention := policy.Retention
	if retention <= 0 {
		retention = DefaultRetention
	}

	claimLimit := policy.ClaimLimit
	if claimLimit <= 0 || claimLimit > MaxClaimItems {
		claimLimit = MaxClaimItems
	}

	return normalizedPolicy{
		enabled:       policy.Enabled,
		targetUserIDs: normalizedSet(policy.TargetUserIDs),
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

func (policy normalizedPolicy) target(userID string) bool {
	_, ok := policy.targetUserIDs[strings.TrimSpace(userID)]

	return ok
}

func (policy normalizedPolicy) bannedUser(userID string) bool {
	_, ok := policy.bannedUserIDs[strings.TrimSpace(userID)]

	return ok
}

func (policy normalizedPolicy) bannedRoom(roomID string) bool {
	_, ok := policy.bannedRoomIDs[strings.TrimSpace(roomID)]

	return ok
}
