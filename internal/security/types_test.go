package security

import (
	"strings"
	"testing"
)

func TestEvaluationMaliciousUsesDecisionWhenPresent(t *testing.T) {
	t.Parallel()

	if !(&Evaluation{Decision: DecisionBlock}).Malicious() {
		t.Fatal("DecisionBlock should be malicious")
	}

	if (&Evaluation{Decision: DecisionReview}).Malicious() {
		t.Fatal("DecisionReview should not be malicious")
	}

	if !(&Evaluation{Score: 0.8, Threshold: 0.65}).Malicious() {
		t.Fatal("legacy score/threshold should still be malicious")
	}
}

func TestBlockedErrorError(t *testing.T) {
	t.Parallel()

	err := (&BlockedError{Score: 0.8, Threshold: 1.0}).Error()
	if !strings.Contains(err, "score=0.80") || !strings.Contains(err, "threshold=1.00") {
		t.Fatalf("Error() = %q", err)
	}
}
