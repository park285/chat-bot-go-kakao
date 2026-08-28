package config

import (
	"fmt"
	"os"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

const defaultMentionInboxRecentWindow = 10 * time.Minute

func applyBotMentionInboxEnvConfig(cfg *Config) error {
	for _, retired := range []string{"MENTION_INBOX_TARGET_USER_IDS", "MENTION_INBOX_TARGET_USER_IDS_FILE"} {
		if _, configured := os.LookupEnv(retired); configured {
			return fmt.Errorf("%s is retired; use explicit disabled room/user policy", retired)
		}
	}

	enabled, err := envutil.BoolE("MENTION_INBOX_ENABLED", true)
	if err != nil {
		return fmt.Errorf("load MENTION_INBOX_ENABLED: %w", err)
	}

	recentWindow, err := mentionInboxDurationEnv("MENTION_INBOX_RECENT_WINDOW", defaultMentionInboxRecentWindow)
	if err != nil {
		return fmt.Errorf("load MENTION_INBOX_RECENT_WINDOW: %w", err)
	}

	retention, err := mentionInboxDurationEnv("MENTION_INBOX_RETENTION", 30*24*time.Hour)
	if err != nil {
		return fmt.Errorf("load MENTION_INBOX_RETENTION: %w", err)
	}

	pruneInterval, err := mentionInboxDurationEnv("MENTION_INBOX_PRUNE_INTERVAL", 24*time.Hour)
	if err != nil {
		return fmt.Errorf("load MENTION_INBOX_PRUNE_INTERVAL: %w", err)
	}

	pruneBatchSize, err := envutil.IntE("MENTION_INBOX_PRUNE_BATCH_SIZE", 500)
	if err != nil {
		return fmt.Errorf("load MENTION_INBOX_PRUNE_BATCH_SIZE: %w", err)
	}

	disabledRoomIDsRaw, err := envutil.StringOrSecretFile("MENTION_INBOX_DISABLED_ROOM_IDS", "")
	if err != nil {
		return fmt.Errorf("load MENTION_INBOX_DISABLED_ROOM_IDS: %w", err)
	}

	disabledUserIDsRaw, err := envutil.StringOrSecretFile("MENTION_INBOX_DISABLED_USER_IDS", "")
	if err != nil {
		return fmt.Errorf("load MENTION_INBOX_DISABLED_USER_IDS: %w", err)
	}

	cfg.MentionInboxEnabled = enabled
	cfg.MentionInboxDisabledRoomIDs = parseMentionInboxIDList(disabledRoomIDsRaw)
	cfg.MentionInboxDisabledUserIDs = parseMentionInboxIDList(disabledUserIDsRaw)
	cfg.MentionInboxRecentWindow = recentWindow
	cfg.MentionInboxRetention = retention
	cfg.MentionInboxPruneInterval = pruneInterval
	cfg.MentionInboxPruneBatchSize = pruneBatchSize

	return nil
}

func mentionInboxDurationEnv(key string, defaultValue time.Duration) (time.Duration, error) {
	raw := strings.TrimSpace(os.Getenv(key))
	if raw == "" {
		return defaultValue, nil
	}

	value, err := time.ParseDuration(raw)
	if err != nil {
		return 0, fmt.Errorf("invalid duration env %s: %w", key, err)
	}

	return value, nil
}

func parseMentionInboxIDList(raw string) []string {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return nil
	}

	parts := strings.Split(raw, ",")
	for index := range parts {
		parts[index] = strings.TrimSpace(parts[index])
	}

	return parts
}
