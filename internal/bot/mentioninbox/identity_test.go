package mentioninbox

import (
	"regexp"
	"testing"
)

var irisSafeRequestIDPattern = regexp.MustCompile(`^[A-Za-z0-9._:-]{8,160}$`)

func TestClaimIdentityIsDeterministicAndIrisSafe(t *testing.T) {
	first := ClaimID("1", "user", "2")
	second := ClaimID("1", "user", "2")
	other := ClaimID("1", "user", "3")

	if first != second || first == other {
		t.Fatalf("ClaimID() values = %q, %q, %q", first, second, other)
	}

	requestID := ClientRequestID(first)
	if matched := irisSafeRequestIDPattern.MatchString(requestID); !matched {
		t.Fatalf("ClientRequestID() = %q, want Iris-safe identifier", requestID)
	}

	if requestID != "chatbotgo:mentions:"+first[:32] {
		t.Fatalf("ClientRequestID() = %q, want deterministic 32-hex prefix", requestID)
	}
}
