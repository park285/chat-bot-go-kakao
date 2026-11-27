package webhookinbox

import (
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestRepositoryValidatesRetentionBeforeRuntimeStarts(t *testing.T) {
	t.Parallel()

	pool := statedbtest.Open(t)
	if _, err := NewRepository(pool, InboxPolicy{Lease: time.Minute, TerminalRetention: time.Hour}, quota.InboxDrawReconciler{}); err == nil {
		t.Fatal("repository accepted retention shorter than the Iris admission retention")
	}

	if _, err := NewRepository(pool, InboxPolicy{Lease: time.Minute, TerminalRetention: iris.ReplyAdmissionRetention}, quota.InboxDrawReconciler{}); err == nil {
		t.Fatal("repository accepted retention equal to the Iris admission retention")
	}

	if _, err := NewRepository(pool, InboxPolicy{TerminalRetention: 8 * 24 * time.Hour}, quota.InboxDrawReconciler{}); err == nil {
		t.Fatal("repository accepted a missing claim lease")
	}

	if _, err := NewRepository(pool, testInboxPolicy, nil); err == nil {
		t.Fatal("NewRepository accepted a missing draw recovery reconciler")
	}

	if _, err := NewRepository(nil, testInboxPolicy, quota.InboxDrawReconciler{}); err == nil {
		t.Fatal("repository accepted a missing state database")
	}

	if _, err := NewRepository(pool, InboxPolicy{Lease: time.Minute, TerminalRetention: 8 * 24 * time.Hour}, quota.InboxDrawReconciler{}); err != nil {
		t.Fatalf("valid startup policy: %v", err)
	}
}
