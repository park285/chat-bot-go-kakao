package image

import (
	"strings"
	"testing"
)

func TestPendingLookupScopes_PrefixesAndEscapesKeys(t *testing.T) {
	t.Parallel()

	keys := PendingLookupScopes(&MessageMeta{
		RoomID:           "room:1",
		UserID:           "user 1",
		ObservedThreadID: "thread/1",
	})

	if len(keys) != 2 {
		t.Fatalf("len(keys) = %d, want thread + anchor scopes", len(keys))
	}

	got := keys[0]
	if !strings.HasPrefix(got, PendingKeyPrefix) {
		t.Fatalf("key = %q, want prefix %q", got, PendingKeyPrefix)
	}

	for _, raw := range []string{"room:1", "thread/1", "user 1"} {
		if strings.Contains(got, raw) {
			t.Fatalf("key = %q, contains raw segment %q", got, raw)
		}
	}

	for _, want := range []string{"room%3A1", "thread%2F1", "user+1"} {
		if !strings.Contains(got, want) {
			t.Fatalf("key = %q, want encoded segment %q", got, want)
		}
	}
}
