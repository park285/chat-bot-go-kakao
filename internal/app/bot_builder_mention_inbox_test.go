package app

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestMentionInboxPolicyPreservesConfiguredZeroRecentWindow(t *testing.T) {
	policy := mentionInboxPolicy(&config.Config{
		MentionInboxConfig: config.MentionInboxConfig{
			MentionInboxEnabled:      true,
			MentionInboxRecentWindow: 0,
		},
	})

	if policy.RecentWindow != 0 {
		t.Fatalf("RecentWindow = %v, want 0", policy.RecentWindow)
	}
}

func TestMentionInboxPolicyPreservesRoomAndUserOptOuts(t *testing.T) {
	policy := mentionInboxPolicy(&config.Config{
		MentionInboxConfig: config.MentionInboxConfig{
			MentionInboxEnabled:         true,
			MentionInboxDisabledRoomIDs: []string{"123"},
			MentionInboxDisabledUserIDs: []string{"456"},
		},
	})

	if len(policy.DisabledRoomIDs) != 1 || policy.DisabledRoomIDs[0] != "123" {
		t.Fatalf("DisabledRoomIDs = %v, want [123]", policy.DisabledRoomIDs)
	}

	if len(policy.DisabledUserIDs) != 1 || policy.DisabledUserIDs[0] != "456" {
		t.Fatalf("DisabledUserIDs = %v, want [456]", policy.DisabledUserIDs)
	}
}
