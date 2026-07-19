package mentioninbox

import (
	"strings"
	"testing"
	"time"
	"unicode"
)

func TestRenderDigestStripsBidiControlsAndUsesUnknownPlaceholder(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 19, 12, 0, 0, 0, time.UTC)
	canonicalNames := map[string]string{"a": "민\u202e수", "b": "\u202d"}
	items := []Item{
		{RoomID: "1", SourceMessageID: "2", SenderUserID: "a", MentionedAt: returnedAt.Add(-time.Minute)},
		{RoomID: "1", SourceMessageID: "3", SenderUserID: "b", MentionedAt: returnedAt.Add(-time.Minute)},
	}

	body, err := RenderDigest(Claim{ReturnedAt: returnedAt}, items, canonicalNames)
	if err != nil {
		t.Fatalf("RenderDigest() error = %v", err)
	}

	for _, character := range body {
		if unicode.Is(unicode.Bidi_Control, character) {
			t.Fatalf("body contains Bidi_Control %U: %q", character, body)
		}
	}

	if !strings.Contains(body, "민수") || !strings.Contains(body, "알 수 없는 사용자") {
		t.Fatalf("body = %q, want sanitized name and placeholder", body)
	}

	if canonicalNames["a"] != "민\u202e수" || canonicalNames["b"] != "\u202d" {
		t.Fatalf("canonicalNames mutated: %#v", canonicalNames)
	}
}
