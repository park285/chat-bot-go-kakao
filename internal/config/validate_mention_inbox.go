package config

import (
	"strconv"
	"strings"
)

type mentionInboxIDValidation struct {
	hasBlankOrDuplicate bool
	hasNonCanonical     bool
}

func (c *Config) validateBotMentionInbox() []string {
	if c == nil {
		return nil
	}

	problems := make([]string, 0, 6)

	for _, ids := range []struct {
		key     string
		values  []string
		bitSize int
	}{
		{key: "MENTION_INBOX_DISABLED_ROOM_IDS", values: c.MentionInboxDisabledRoomIDs, bitSize: 63},
		{key: "MENTION_INBOX_DISABLED_USER_IDS", values: c.MentionInboxDisabledUserIDs, bitSize: 64},
	} {
		validation := validateMentionInboxIDs(ids.values, ids.bitSize)
		if validation.hasBlankOrDuplicate {
			problems = append(problems, ids.key+" must not contain blank or duplicate entries")
		}

		if validation.hasNonCanonical {
			problems = append(problems, ids.key+" must contain canonical positive decimal IDs")
		}
	}

	if !c.MentionInboxEnabled {
		return problems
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

func validateMentionInboxIDs(rawIDs []string, bitSize int) mentionInboxIDValidation {
	result := mentionInboxIDValidation{}
	seen := make(map[string]struct{}, len(rawIDs))

	for _, rawID := range rawIDs {
		id := strings.TrimSpace(rawID)
		if id == "" {
			result.hasBlankOrDuplicate = true

			continue
		}

		value, err := strconv.ParseUint(id, 10, bitSize)
		if err != nil || value == 0 || strconv.FormatUint(value, 10) != id {
			result.hasNonCanonical = true

			continue
		}

		if _, duplicate := seen[id]; duplicate {
			result.hasBlankOrDuplicate = true

			continue
		}

		seen[id] = struct{}{}
	}

	return result
}
