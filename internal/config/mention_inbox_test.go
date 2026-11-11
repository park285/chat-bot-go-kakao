package config

import (
	"strings"
	"testing"
	"time"
)

func TestApplyBotMentionInboxEnvConfigDefaultsEnabledForAllUsers(t *testing.T) {
	for _, key := range []string{
		"MENTION_INBOX_ENABLED",
		"MENTION_INBOX_DISABLED_ROOM_IDS",
		"MENTION_INBOX_DISABLED_USER_IDS",
		"MENTION_INBOX_RECENT_WINDOW",
		"MENTION_INBOX_RETENTION",
		"MENTION_INBOX_PRUNE_INTERVAL",
		"MENTION_INBOX_PRUNE_BATCH_SIZE",
	} {
		t.Setenv(key, "")
	}

	cfg := &Config{}
	if err := applyBotMentionInboxEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotMentionInboxEnvConfig() error = %v", err)
	}

	if !cfg.MentionInboxEnabled {
		t.Fatal("MentionInboxEnabled = false, want true")
	}

	if len(cfg.MentionInboxDisabledRoomIDs) != 0 || len(cfg.MentionInboxDisabledUserIDs) != 0 {
		t.Fatalf("disabled overrides = rooms %v users %v, want empty", cfg.MentionInboxDisabledRoomIDs, cfg.MentionInboxDisabledUserIDs)
	}

	if cfg.MentionInboxRecentWindow != 10*time.Minute || cfg.MentionInboxRetention != 30*24*time.Hour || cfg.MentionInboxPruneInterval != 24*time.Hour || cfg.MentionInboxPruneBatchSize != 500 {
		t.Fatalf("mention inbox defaults = recent window %v retention %v interval %v batch %d", cfg.MentionInboxRecentWindow, cfg.MentionInboxRetention, cfg.MentionInboxPruneInterval, cfg.MentionInboxPruneBatchSize)
	}
}

func TestApplyBotMentionInboxEnvConfigLoadsRoomAndUserOptOuts(t *testing.T) {
	t.Setenv("MENTION_INBOX_DISABLED_ROOM_IDS", "123,456")
	t.Setenv("MENTION_INBOX_DISABLED_USER_IDS", "789,101112")

	cfg := &Config{}
	if err := applyBotMentionInboxEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotMentionInboxEnvConfig() error = %v", err)
	}

	if got := strings.Join(cfg.MentionInboxDisabledRoomIDs, ","); got != "123,456" {
		t.Fatalf("MentionInboxDisabledRoomIDs = %q, want %q", got, "123,456")
	}

	if got := strings.Join(cfg.MentionInboxDisabledUserIDs, ","); got != "789,101112" {
		t.Fatalf("MentionInboxDisabledUserIDs = %q, want %q", got, "789,101112")
	}
}

func TestApplyBotMentionInboxEnvConfigLoadsStrictFileBackedOptOuts(t *testing.T) {
	roomFile := writeSecretFile(t, t.TempDir(), "disabled-rooms", "123,456\n", 0o600)
	userFile := writeSecretFile(t, t.TempDir(), "disabled-users", "789,101112\n", 0o600)
	t.Setenv("MENTION_INBOX_DISABLED_ROOM_IDS", "")
	t.Setenv("MENTION_INBOX_DISABLED_ROOM_IDS_FILE", roomFile)
	t.Setenv("MENTION_INBOX_DISABLED_USER_IDS", "")
	t.Setenv("MENTION_INBOX_DISABLED_USER_IDS_FILE", userFile)

	cfg := &Config{}
	if err := applyBotMentionInboxEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotMentionInboxEnvConfig() error = %v", err)
	}

	if got := strings.Join(cfg.MentionInboxDisabledRoomIDs, ","); got != "123,456" {
		t.Fatalf("MentionInboxDisabledRoomIDs = %q, want %q", got, "123,456")
	}

	if got := strings.Join(cfg.MentionInboxDisabledUserIDs, ","); got != "789,101112" {
		t.Fatalf("MentionInboxDisabledUserIDs = %q, want %q", got, "789,101112")
	}
}

func TestApplyBotMentionInboxEnvConfigRejectsUnreadableOptOutFile(t *testing.T) {
	t.Setenv("MENTION_INBOX_DISABLED_ROOM_IDS", "")
	t.Setenv("MENTION_INBOX_DISABLED_ROOM_IDS_FILE", t.TempDir()+"/missing")

	err := applyBotMentionInboxEnvConfig(&Config{})
	if err == nil || !strings.Contains(err.Error(), "MENTION_INBOX_DISABLED_ROOM_IDS") {
		t.Fatalf("applyBotMentionInboxEnvConfig() error = %v, want strict file failure", err)
	}
}

func TestValidateBotMentionInboxAcceptsCanonicalRoomAndUserOptOuts(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:         true,
		MentionInboxDisabledRoomIDs: []string{"123"},
		MentionInboxDisabledUserIDs: []string{"456"},
		MentionInboxRetention:       30 * 24 * time.Hour,
		MentionInboxPruneInterval:   time.Hour,
		MentionInboxPruneBatchSize:  500,
	}

	if problems := cfg.validateBotMentionInbox(); len(problems) != 0 {
		t.Fatalf("validateBotMentionInbox() = %v, want no problems", problems)
	}
}

func TestValidateBotMentionInboxRejectsPruneSettingsWhenDisabled(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:        false,
		MentionInboxRetention:      0,
		MentionInboxPruneInterval:  0,
		MentionInboxPruneBatchSize: 10001,
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")

	for _, key := range []string{"MENTION_INBOX_RETENTION", "MENTION_INBOX_PRUNE_INTERVAL", "MENTION_INBOX_PRUNE_BATCH_SIZE"} {
		if !strings.Contains(problems, key) {
			t.Fatalf("validateBotMentionInbox() = %q, want %s failure while disabled", problems, key)
		}
	}
}

func TestApplyBotMentionInboxEnvConfigAllowsZeroRecentWindow(t *testing.T) {
	t.Setenv("MENTION_INBOX_RECENT_WINDOW", "0s")

	cfg := &Config{}
	if err := applyBotMentionInboxEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotMentionInboxEnvConfig() error = %v", err)
	}

	if cfg.MentionInboxRecentWindow != 0 {
		t.Fatalf("MentionInboxRecentWindow = %v, want 0", cfg.MentionInboxRecentWindow)
	}
}

func TestApplyBotMentionInboxEnvConfigRejectsInvalidEnabledValue(t *testing.T) {
	t.Setenv("MENTION_INBOX_ENABLED", "flase")

	if err := applyBotMentionInboxEnvConfig(&Config{}); err == nil {
		t.Fatal("applyBotMentionInboxEnvConfig() error = nil, want invalid bool failure")
	}
}

func TestApplyBotMentionInboxEnvConfigPreservesInvalidListEntriesForValidation(t *testing.T) {
	t.Setenv("MENTION_INBOX_DISABLED_USER_IDS", "123,,123")

	cfg := &Config{}
	if err := applyBotMentionInboxEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotMentionInboxEnvConfig() error = %v", err)
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")
	if !strings.Contains(problems, "blank or duplicate") {
		t.Fatalf("validateBotMentionInbox() = %q, want blank/duplicate failure", problems)
	}
}

func TestApplyBotMentionInboxEnvConfigRejectsInvalidNumericSettings(t *testing.T) {
	for _, test := range []struct {
		key   string
		value string
	}{
		{key: "MENTION_INBOX_RECENT_WINDOW", value: "soon"},
		{key: "MENTION_INBOX_RETENTION", value: "later"},
		{key: "MENTION_INBOX_PRUNE_INTERVAL", value: "daily"},
		{key: "MENTION_INBOX_PRUNE_BATCH_SIZE", value: "many"},
	} {
		t.Run(test.key, func(t *testing.T) {
			t.Setenv(test.key, test.value)

			if err := applyBotMentionInboxEnvConfig(&Config{}); err == nil {
				t.Fatalf("applyBotMentionInboxEnvConfig() error = nil for %s", test.key)
			}
		})
	}
}

func TestValidateBotMentionInboxRequiresBoundedRetention(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:        true,
		MentionInboxRecentWindow:   10 * time.Minute,
		MentionInboxRetention:      5 * time.Minute,
		MentionInboxPruneInterval:  time.Hour,
		MentionInboxPruneBatchSize: 500,
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")

	for _, want := range []string{"at least MENTION_INBOX_RECENT_WINDOW"} {
		if !strings.Contains(problems, want) {
			t.Fatalf("validateBotMentionInbox() = %q, want %q", problems, want)
		}
	}
}

func TestValidateBotMentionInboxAcceptsDefaultAllUsers(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:        true,
		MentionInboxRetention:      30 * 24 * time.Hour,
		MentionInboxPruneInterval:  time.Hour,
		MentionInboxPruneBatchSize: 500,
	}

	if problems := cfg.validateBotMentionInbox(); len(problems) != 0 {
		t.Fatalf("validateBotMentionInbox() = %v, want no problems", problems)
	}
}

func TestValidateBotMentionInboxAcceptsZeroRecentWindow(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:        true,
		MentionInboxRecentWindow:   0,
		MentionInboxRetention:      30 * 24 * time.Hour,
		MentionInboxPruneInterval:  time.Hour,
		MentionInboxPruneBatchSize: 500,
	}

	if problems := cfg.validateBotMentionInbox(); len(problems) != 0 {
		t.Fatalf("validateBotMentionInbox() = %v, want no problems", problems)
	}
}

func TestValidateBotMentionInboxRejectsNegativeRecentWindow(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:        true,
		MentionInboxRecentWindow:   -time.Second,
		MentionInboxRetention:      30 * 24 * time.Hour,
		MentionInboxPruneInterval:  time.Hour,
		MentionInboxPruneBatchSize: 500,
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")
	if !strings.Contains(problems, "MENTION_INBOX_RECENT_WINDOW must be >= 0") {
		t.Fatalf("validateBotMentionInbox() = %q, want negative recent window failure", problems)
	}
}

func TestValidateBotMentionInboxRejectsDuplicateAndBlankOverrides(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:         true,
		MentionInboxDisabledUserIDs: []string{"123", " 123 ", " "},
		MentionInboxRetention:       30 * 24 * time.Hour,
		MentionInboxPruneInterval:   time.Hour,
		MentionInboxPruneBatchSize:  500,
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")
	if !strings.Contains(problems, "blank or duplicate") {
		t.Fatalf("validateBotMentionInbox() = %q, want duplicate/blank target failure", problems)
	}
}

func TestValidateBotMentionInboxRejectsNonCanonicalOverrideIDs(t *testing.T) {
	for _, id := range []string{"target", "00123", "0", "18446744073709551616"} {
		t.Run(id, func(t *testing.T) {
			cfg := &Config{
				MentionInboxEnabled:         true,
				MentionInboxDisabledRoomIDs: []string{id},
				MentionInboxRetention:       30 * 24 * time.Hour,
				MentionInboxPruneInterval:   time.Hour,
				MentionInboxPruneBatchSize:  500,
			}

			problems := strings.Join(cfg.validateBotMentionInbox(), "; ")
			if !strings.Contains(problems, "canonical positive decimal IDs") {
				t.Fatalf("validateBotMentionInbox() = %q, want canonical override ID failure", problems)
			}
		})
	}
}

func TestValidateBotMentionInboxRejectsRoomIDOutsideRuntimeRange(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:         true,
		MentionInboxDisabledRoomIDs: []string{"9223372036854775808"},
		MentionInboxRetention:       30 * 24 * time.Hour,
		MentionInboxPruneInterval:   time.Hour,
		MentionInboxPruneBatchSize:  500,
	}

	problems := strings.Join(cfg.validateBotMentionInbox(), "; ")
	if !strings.Contains(problems, "canonical positive decimal IDs") {
		t.Fatalf("validateBotMentionInbox() = %q, want runtime-range room ID failure", problems)
	}
}

func TestValidateBotMentionInboxRejectsInvalidOverridesWhenDisabled(t *testing.T) {
	cfg := &Config{
		MentionInboxEnabled:         false,
		MentionInboxDisabledUserIDs: []string{"", ""},
		MentionInboxRetention:       0,
		MentionInboxPruneInterval:   0,
		MentionInboxPruneBatchSize:  0,
	}

	if problems := strings.Join(cfg.validateBotMentionInbox(), "; "); !strings.Contains(problems, "blank or duplicate") {
		t.Fatalf("validateBotMentionInbox() = %q, want invalid override failure", problems)
	}
}
