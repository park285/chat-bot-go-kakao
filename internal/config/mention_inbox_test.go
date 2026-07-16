package config

import (
	"strings"
	"testing"
	"time"
)

func TestApplyBotMentionInboxEnvConfigDefaultsDisabled(t *testing.T) {
	for _, key := range []string{
		"MENTION_INBOX_ENABLED",
		"MENTION_INBOX_TARGET_USER_IDS",
		"MENTION_INBOX_RETENTION",
		"MENTION_INBOX_PRUNE_INTERVAL",
		"MENTION_INBOX_PRUNE_BATCH_SIZE",
	} {
		t.Setenv(key, "")
	}

	cfg := &Config{}
	applyBotMentionInboxEnvConfig(cfg)

	if cfg.MentionInboxEnabled {
		t.Fatal("MentionInboxEnabled = true, want false")
	}

	if cfg.MentionInboxRetention != 30*24*time.Hour || cfg.MentionInboxPruneInterval != 24*time.Hour || cfg.MentionInboxPruneBatchSize != 500 {
		t.Fatalf("mention inbox defaults = retention %v interval %v batch %d", cfg.MentionInboxRetention, cfg.MentionInboxPruneInterval, cfg.MentionInboxPruneBatchSize)
	}
}

func TestValidateBotMentionInboxRequiresTargetsAndBoundedRetention(t *testing.T) {
	cfg := &Config{
		MentionInboxConfig: MentionInboxConfig{
			MentionInboxEnabled:        true,
			MentionInboxRetention:      5 * time.Minute,
			MentionInboxPruneInterval:  time.Hour,
			MentionInboxPruneBatchSize: 500,
		},
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")

	for _, want := range []string{"TARGET_USER_IDS", "at least 10m"} {
		if !strings.Contains(problems, want) {
			t.Fatalf("validateBotMentionInbox() = %q, want %q", problems, want)
		}
	}
}

func TestValidateBotMentionInboxAcceptsConfiguredTarget(t *testing.T) {
	cfg := &Config{
		MentionInboxConfig: MentionInboxConfig{
			MentionInboxEnabled:        true,
			MentionInboxTargetUserIDs:  []string{"123"},
			MentionInboxRetention:      30 * 24 * time.Hour,
			MentionInboxPruneInterval:  time.Hour,
			MentionInboxPruneBatchSize: 500,
		},
	}

	if problems := cfg.validateBotMentionInbox(); len(problems) != 0 {
		t.Fatalf("validateBotMentionInbox() = %v, want no problems", problems)
	}
}

func TestValidateBotMentionInboxRejectsDuplicateAndBlankTargets(t *testing.T) {
	cfg := &Config{
		MentionInboxConfig: MentionInboxConfig{
			MentionInboxEnabled:        true,
			MentionInboxTargetUserIDs:  []string{"123", " 123 ", " "},
			MentionInboxRetention:      30 * 24 * time.Hour,
			MentionInboxPruneInterval:  time.Hour,
			MentionInboxPruneBatchSize: 500,
		},
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")
	if !strings.Contains(problems, "blank or duplicate") {
		t.Fatalf("validateBotMentionInbox() = %q, want duplicate/blank target failure", problems)
	}
}

func TestValidateBotMentionInboxRejectsNonCanonicalTargetIDs(t *testing.T) {
	for _, target := range []string{"target", "00123", "0", "18446744073709551616"} {
		t.Run(target, func(t *testing.T) {
			cfg := &Config{
				MentionInboxConfig: MentionInboxConfig{
					MentionInboxEnabled:        true,
					MentionInboxTargetUserIDs:  []string{target},
					MentionInboxRetention:      30 * 24 * time.Hour,
					MentionInboxPruneInterval:  time.Hour,
					MentionInboxPruneBatchSize: 500,
				},
			}

			problems := strings.Join(cfg.validateBotMentionInbox(), "; ")
			if !strings.Contains(problems, "canonical positive decimal user IDs") {
				t.Fatalf("validateBotMentionInbox() = %q, want canonical target ID failure", problems)
			}
		})
	}
}

func TestValidateBotMentionInboxIgnoresTargetSettingsWhenDisabled(t *testing.T) {
	cfg := &Config{
		MentionInboxConfig: MentionInboxConfig{
			MentionInboxEnabled:        false,
			MentionInboxTargetUserIDs:  []string{"", ""},
			MentionInboxRetention:      0,
			MentionInboxPruneInterval:  0,
			MentionInboxPruneBatchSize: 0,
		},
	}

	if problems := cfg.validateBotMentionInbox(); len(problems) != 0 {
		t.Fatalf("validateBotMentionInbox() = %v, want disabled no-op", problems)
	}
}
