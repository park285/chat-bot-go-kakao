package security

import (
	"strings"
	"testing"
)

func TestBlockedErrorError(t *testing.T) {
	t.Parallel()

	err := (&BlockedError{Score: 0.8, Threshold: 0.65}).Error()
	if !strings.Contains(err, "score=0.80") || !strings.Contains(err, "threshold=0.65") {
		t.Fatalf("Error() = %q", err)
	}
}
