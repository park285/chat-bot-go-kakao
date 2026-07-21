package app

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestMentionInboxPolicyPreservesConfiguredZeroRecentWindow(t *testing.T) {
	policy := mentionInboxPolicy(&config.Config{
		MentionInboxConfig: config.MentionInboxConfig{
			MentionInboxEnabled:       true,
			MentionInboxTargetUserIDs: []string{"123"},
			MentionInboxRecentWindow:  0,
		},
	})

	if policy.RecentWindow != 0 {
		t.Fatalf("RecentWindow = %v, want 0", policy.RecentWindow)
	}
}
