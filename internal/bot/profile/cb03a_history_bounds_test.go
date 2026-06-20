package profile

import "testing"

func TestCB03aNicknameHistoryDefaultLimitIsNonZero_7a9e2b35(t *testing.T) {
	t.Parallel()

	ctrl := Controller{Deps: Deps{}}

	if got := ctrl.nicknameHistoryDisplayLimit("room-x", "user-x"); got != defaultNicknameHistoryDisplayLimit {
		t.Fatalf("unconfigured room limit = %d, want %d (no unbounded fetchAll)", got, defaultNicknameHistoryDisplayLimit)
	}

	if got := ctrl.nicknameHistoryDisplayLimit("", ""); got <= 0 {
		t.Fatalf("empty room/user limit = %d, want > 0", got)
	}
}

func TestCB03aZeroConfiguredLimitFallsBackToDefault_2491228c(t *testing.T) {
	t.Parallel()

	ctrl := Controller{Deps: Deps{
		NicknameHistoryDisplayLimits: map[string]map[string]int{
			"room-1": {"user-1": 0},
		},
	}}

	if got := ctrl.nicknameHistoryDisplayLimit("room-1", "user-1"); got != defaultNicknameHistoryDisplayLimit {
		t.Fatalf("zero-configured limit = %d, want default %d (not unbounded)", got, defaultNicknameHistoryDisplayLimit)
	}
}

func TestCB03aNicknameHistoryLimitsNonZeroNeverFetchAll_7a9e2b35(t *testing.T) {
	t.Parallel()

	limits := nicknameHistoryLimits(defaultNicknameHistoryDisplayLimit)
	if limits.fetchAll {
		t.Fatal("bounded limit must not trigger fetchAll")
	}

	if limits.resultLimit != defaultNicknameHistoryDisplayLimit {
		t.Fatalf("resultLimit = %d, want %d", limits.resultLimit, defaultNicknameHistoryDisplayLimit)
	}
}
