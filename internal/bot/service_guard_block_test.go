package bot

import (
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
	promptguard "github.com/park285/shared-go/pkg/promptguard"
)

type contextBlockedGuard struct{}

func (contextBlockedGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{Decision: promptguard.DecisionBlock}, &promptguard.BlockedError{
		Score:     1.9,
		Threshold: 1.0,
		Families:  []string{"jailbreak", "policy_bypass"},
		Rules:     []string{"jailbreak_terms_ko", "policy_bypass_ko"},
		Source:    string(req.Source),
		Decision:  promptguard.DecisionBlock,
	}
}

func TestServiceGuardBlockRecordsDedicatedMetric(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, contextBlockedGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 (blocked before generation)", generator.calls)
	}

	if metrics.guardBlocked != 1 {
		t.Fatalf("guardBlocked = %d, want 1", metrics.guardBlocked)
	}

	if metrics.safetyBlocked != 1 {
		t.Fatalf("safetyBlocked = %d, want 1", metrics.safetyBlocked)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "safety_blocked" {
		t.Fatalf("messages = %#v, want [safety_blocked]", replier.messages)
	}
}
