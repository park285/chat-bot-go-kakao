package config

import (
	"strconv"
	"strings"
)

type mentionInboxTargetValidation struct {
	validCount          int
	hasBlankOrDuplicate bool
	hasNonCanonical     bool
}

func (c *Config) validateBotMentionInbox() []string {
	if c == nil || !c.MentionInboxEnabled {
		return nil
	}

	problems := make([]string, 0, 5)
	targets := validateMentionInboxTargets(c.MentionInboxTargetUserIDs)

	if targets.validCount == 0 {
		problems = append(problems, "MENTION_INBOX_TARGET_USER_IDS must contain at least one user when MENTION_INBOX_ENABLED=true")
	} else if targets.hasBlankOrDuplicate {
		problems = append(problems, "MENTION_INBOX_TARGET_USER_IDS must not contain blank or duplicate entries")
	}

	if targets.hasNonCanonical {
		problems = append(problems, "MENTION_INBOX_TARGET_USER_IDS must contain canonical positive decimal user IDs")
	}

	if c.MentionInboxRecentWindow < 0 {
		problems = append(problems, "MENTION_INBOX_RECENT_WINDOW must be >= 0 when mention inbox is enabled")
	}

	if c.MentionInboxRetention <= 0 {
		problems = append(problems, "MENTION_INBOX_RETENTION must be > 0 when mention inbox is enabled")
	} else if c.MentionInboxRecentWindow >= 0 && c.MentionInboxRetention < c.MentionInboxRecentWindow {
		problems = append(problems, "MENTION_INBOX_RETENTION must be at least MENTION_INBOX_RECENT_WINDOW when mention inbox is enabled")
	}

	if c.MentionInboxPruneInterval <= 0 {
		problems = append(problems, "MENTION_INBOX_PRUNE_INTERVAL must be > 0 when mention inbox is enabled")
	}

	if c.MentionInboxPruneBatchSize < 1 || c.MentionInboxPruneBatchSize > 10000 {
		problems = append(problems, "MENTION_INBOX_PRUNE_BATCH_SIZE must be between 1 and 10000 when mention inbox is enabled")
	}

	return problems
}

func validateMentionInboxTargets(rawTargets []string) mentionInboxTargetValidation {
	result := mentionInboxTargetValidation{}
	seen := make(map[string]struct{}, len(rawTargets))

	for _, rawTarget := range rawTargets {
		target := strings.TrimSpace(rawTarget)
		if target == "" {
			result.hasBlankOrDuplicate = true

			continue
		}

		value, err := strconv.ParseUint(target, 10, 64)
		if err != nil || value == 0 || strconv.FormatUint(value, 10) != target {
			result.hasNonCanonical = true

			continue
		}

		if _, duplicate := seen[target]; duplicate {
			result.hasBlankOrDuplicate = true

			continue
		}

		seen[target] = struct{}{}
		result.validCount++
	}

	return result
}
