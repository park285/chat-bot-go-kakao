package memoryv2

import (
	"fmt"
	"strings"
)

func RecentKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}:recent", sid)
}

// LegacyRecentKey is the pre-memory-v2 transcript list. Catalog
// lifecycle operations retain it so delete, pin, and unpin cannot
// orphan private conversation data created before the key migration.
func LegacyRecentKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}", sid)
}

func RecentMetaKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}:recent_meta", sid)
}

func StateKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}:state", sid)
}

func MetaKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}:meta", sid)
}

func SegmentsKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}:segments", sid)
}

func AppliedExchangesKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}:applied_exchanges", sid)
}

func SessionBundleKeys(sid string) []string {
	return []string{
		RecentKey(sid),
		RecentMetaKey(sid),
		StateKey(sid),
		MetaKey(sid),
		SegmentsKey(sid),
		AppliedExchangesKey(sid),
	}
}

func PinnedKey(sid string) string {
	return fmt.Sprintf("chatbot:session-pinned:{%s}", sid)
}

func ActiveSessionKey(roomID, userID string) string {
	return fmt.Sprintf("chatbot:active-session:{%s}:%s", strings.TrimSpace(roomID), strings.TrimSpace(userID))
}

func SessionIndexKey(roomID, userID string) string {
	return fmt.Sprintf("chatbot:session-index:{%s}:%s", strings.TrimSpace(roomID), strings.TrimSpace(userID))
}
