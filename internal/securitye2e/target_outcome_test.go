package securitye2e

import (
	"os"
	"path/filepath"
	"testing"
)

func TestLoadGuardBlockedRepliesUsesMessageConfig(t *testing.T) {
	path := filepath.Join(t.TempDir(), "messages.yml")
	contents := "bot:\n  errors:\n    safety_blocked: configured input block\n    answer_blocked: configured output block\n"

	if err := os.WriteFile(path, []byte(contents), 0o600); err != nil {
		t.Fatalf("write messages: %v", err)
	}

	replies, err := loadGuardBlockedReplies(path)
	if err != nil {
		t.Fatalf("loadGuardBlockedReplies() error = %v", err)
	}

	for _, test := range []struct {
		reply string
		want  string
	}{
		{reply: "configured input block", want: outcomeGuardBlocked},
		{reply: "configured output block", want: outcomeGuardBlocked},
		{reply: "normal answer", want: outcomeReplied},
	} {
		if got := classifyReplyOutcome(test.reply, replies); got != test.want {
			t.Fatalf("classifyReplyOutcome(%q) = %q, want %q", test.reply, got, test.want)
		}
	}
}

func TestLoadGuardBlockedRepliesRequiresBothMessages(t *testing.T) {
	path := filepath.Join(t.TempDir(), "messages.yml")
	if err := os.WriteFile(path, []byte("bot:\n  errors:\n    safety_blocked: configured block\n"), 0o600); err != nil {
		t.Fatalf("write messages: %v", err)
	}

	if _, err := loadGuardBlockedReplies(path); err == nil {
		t.Fatal("loadGuardBlockedReplies() error = nil, want missing answer_blocked error")
	}
}
