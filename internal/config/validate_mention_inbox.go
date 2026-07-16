package config

import (
	"strconv"
	"strings"
	"time"
)

const mentionInboxRecentWindow = 10 * time.Minute

func (c *Config) validateBotMentionInbox() []string {
	if c == nil || !c.MentionInboxEnabled {
		return nil
	}

	problems := make([]string, 0, 5)
	seen := make(map[string]struct{}, len(c.MentionInboxTargetUserIDs))
	validTargets := 0
	invalidTargets := false
	nonCanonicalTargets := false

	for _, rawTarget := range c.MentionInboxTargetUserIDs {
		target := strings.TrimSpace(rawTarget)
		if target == "" {
			invalidTargets = true
			continue
		}

		value, err := strconv.ParseUint(target, 10, 64)
		if err != nil || value == 0 || strconv.FormatUint(value, 10) != target {
			nonCanonicalTargets = true
			continue
		}

		if _, duplicate := seen[target]; duplicate {
			invalidTargets = true
			continue
		}

		seen[target] = struct{}{}
		validTargets++
	}

	if validTargets == 0 {
		problems = append(problems, "MENTION_INBOX_TARGET_USER_IDS must contain at least one user when MENTION_INBOX_ENABLED=true")
	} else if invalidTargets {
		problems = append(problems, "MENTION_INBOX_TARGET_USER_IDS must not contain blank or duplicate entries")
	}

	if nonCanonicalTargets {
		problems = append(problems, "MENTION_INBOX_TARGET_USER_IDS must contain canonical positive decimal user IDs")
	}

	if c.MentionInboxRetention < mentionInboxRecentWindow {
		problems = append(problems, "MENTION_INBOX_RETENTION must be at least 10m when mention inbox is enabled")
	}

	if c.MentionInboxPruneInterval <= 0 {
		problems = append(problems, "MENTION_INBOX_PRUNE_INTERVAL must be > 0 when mention inbox is enabled")
	}

	if c.MentionInboxPruneBatchSize < 1 || c.MentionInboxPruneBatchSize > 10000 {
		problems = append(problems, "MENTION_INBOX_PRUNE_BATCH_SIZE must be between 1 and 10000 when mention inbox is enabled")
	}

	return problems
}
