package memoryv2

import "testing"

func TestSessionMemoryKeys(t *testing.T) {
	t.Parallel()

	if got := RecentKey("sid-1"); got != "chatbot:session:{sid-1}:recent" {
		t.Fatalf("RecentKey() = %q, want %q", got, "chatbot:session:{sid-1}:recent")
	}

	if got := RecentMetaKey("sid-1"); got != "chatbot:session:{sid-1}:recent_meta" {
		t.Fatalf("RecentMetaKey() = %q, want %q", got, "chatbot:session:{sid-1}:recent_meta")
	}

	if got := StateKey("sid-1"); got != "chatbot:session:{sid-1}:state" {
		t.Fatalf("StateKey() = %q, want %q", got, "chatbot:session:{sid-1}:state")
	}

	if got := MetaKey("sid-1"); got != "chatbot:session:{sid-1}:meta" {
		t.Fatalf("MetaKey() = %q, want %q", got, "chatbot:session:{sid-1}:meta")
	}

	if got := SegmentsKey("sid-1"); got != "chatbot:session:{sid-1}:segments" {
		t.Fatalf("SegmentsKey() = %q, want %q", got, "chatbot:session:{sid-1}:segments")
	}

	if got := AppliedExchangesKey("sid-1"); got != "chatbot:session:{sid-1}:applied_exchanges" {
		t.Fatalf("AppliedExchangesKey() = %q, want %q", got, "chatbot:session:{sid-1}:applied_exchanges")
	}

	if got := PinnedKey("sid-1"); got != "chatbot:session-pinned:{sid-1}" {
		t.Fatalf("PinnedKey() = %q, want %q", got, "chatbot:session-pinned:{sid-1}")
	}

	if got := ActiveSessionKey("room-1", "user-1"); got != "chatbot:active-session:{room-1}:user-1" {
		t.Fatalf("ActiveSessionKey() = %q, want %q", got, "chatbot:active-session:{room-1}:user-1")
	}

	if got := SessionIndexKey("room-1", "user-1"); got != "chatbot:session-index:{room-1}:user-1" {
		t.Fatalf("SessionIndexKey() = %q, want %q", got, "chatbot:session-index:{room-1}:user-1")
	}
}
