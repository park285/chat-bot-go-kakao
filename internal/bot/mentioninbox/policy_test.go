package mentioninbox

import "testing"

func TestPolicyNormalizedPreservesZeroRecentWindow(t *testing.T) {
	policy := Policy{RecentWindow: 0}.normalized()

	if policy.recentWindow != 0 {
		t.Fatalf("recentWindow = %v, want 0", policy.recentWindow)
	}
}

func TestPolicyNormalizedClampsNegativeRecentWindow(t *testing.T) {
	policy := Policy{RecentWindow: -1}.normalized()

	if policy.recentWindow != 0 {
		t.Fatalf("recentWindow = %v, want 0", policy.recentWindow)
	}
}
