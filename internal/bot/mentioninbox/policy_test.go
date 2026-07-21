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

func TestPolicyAllowsEveryUserByDefaultAndAppliesIndependentOptOuts(t *testing.T) {
	policy := Policy{
		Enabled:         true,
		DisabledRoomIDs: []string{"10"},
		DisabledUserIDs: []string{"20"},
	}.normalized()

	for _, test := range []struct {
		name   string
		roomID string
		userID string
		want   bool
	}{
		{name: "default on", roomID: "1", userID: "2", want: true},
		{name: "room off", roomID: "10", userID: "2", want: false},
		{name: "user off", roomID: "1", userID: "20", want: false},
		{name: "other user in enabled room", roomID: "1", userID: "21", want: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			if got := policy.access.Allows(test.roomID, test.userID); got != test.want {
				t.Fatalf("allows(%q, %q) = %t, want %t", test.roomID, test.userID, got, test.want)
			}
		})
	}
}

func TestAccessPolicyRejectsAllUsersWhenGloballyDisabled(t *testing.T) {
	policy := NewAccessPolicy(false, nil, nil)

	if policy.Allows("1", "2") {
		t.Fatal("Allows() = true, want false when mention inbox is globally disabled")
	}
}
