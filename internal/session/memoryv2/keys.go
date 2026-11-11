package memoryv2

import (
	"fmt"
	"strings"
)

const sessionIndexKeyPrefix = "chatbot:session-index:"

// SessionIndexScanPattern은 SessionIndexKey가 만드는 모든 키와 맞는 SCAN MATCH 패턴이다.
const SessionIndexScanPattern = sessionIndexKeyPrefix + "*"

func RecentKey(sid string) string {
	return fmt.Sprintf("chatbot:session:{%s}:recent", sid)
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
	return fmt.Sprintf(sessionIndexKeyPrefix+"{%s}:%s", strings.TrimSpace(roomID), strings.TrimSpace(userID))
}

// IsSessionIndexKey는 key가 SessionIndexKey가 만들 수 있는 형식인지 판정한다.
func IsSessionIndexKey(key string) bool {
	rest, ok := strings.CutPrefix(key, sessionIndexKeyPrefix+"{")
	if !ok {
		return false
	}

	roomID, userID, ok := strings.Cut(rest, "}:")

	return ok && roomID != "" && userID != "" && key == SessionIndexKey(roomID, userID)
}
