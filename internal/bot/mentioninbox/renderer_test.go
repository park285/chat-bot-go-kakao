package mentioninbox

import (
	"strings"
	"testing"
	"time"
	"unicode/utf8"
)

func TestRenderDigestUsesCanonicalNameAndTenMinuteInclusiveBoundary(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	claim := Claim{ReturnedAt: returnedAt, RemainingCount: 12}
	items := []Item{{
		RoomID:             "18398338829933617",
		SourceMessageID:    "3885416235981082626",
		SenderUserID:       "sender-1",
		SenderNameSnapshot: "old name",
		MentionedAt:        returnedAt.Add(-10 * time.Minute),
	}}

	body, err := RenderDigest(claim, items, map[string]string{"sender-1": "민수_[관리자]\n악성"})
	if err != nil {
		t.Fatalf("RenderDigest() error = %v", err)
	}

	for _, want := range []string{
		"**놓친 멘션 1건**",
		"민수\\_\\[관리자\\] 악성",
		"10분 전",
		"아직 12건이 남아 있습니다.",
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("RenderDigest() body = %q, want substring %q", body, want)
		}
	}

	if strings.Contains(body, "old name") {
		t.Fatalf("RenderDigest() body = %q, canonical name should win over snapshot", body)
	}
}

func TestRenderDigestFallsBackToSnapshotAndUnknownUser(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	items := []Item{
		{RoomID: "1", SourceMessageID: "2", SenderUserID: "a", SenderNameSnapshot: "영희", MentionedAt: returnedAt.Add(-time.Hour)},
		{RoomID: "1", SourceMessageID: "3", SenderUserID: "b", MentionedAt: returnedAt.Add(-25 * time.Hour)},
	}

	body, err := RenderDigest(Claim{ReturnedAt: returnedAt}, items, nil)
	if err != nil {
		t.Fatalf("RenderDigest() error = %v", err)
	}

	for _, want := range []string{"영희", "1시간 전", "알 수 없는 사용자", "1일 전"} {
		if !strings.Contains(body, want) {
			t.Fatalf("RenderDigest() body = %q, want substring %q", body, want)
		}
	}
}

func TestRenderDigestStaysBelowInternalMarkdownLimitAtMaximumItemCount(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	items := make([]Item, 0, MaxClaimItems)

	for range MaxClaimItems {
		items = append(items, Item{
			RoomID:             "18398338829933617",
			SourceMessageID:    "3885416235981082626",
			SenderUserID:       "sender",
			SenderNameSnapshot: strings.Repeat("가", 500),
			MentionedAt:        returnedAt.Add(-time.Hour),
		})
	}

	body, err := RenderDigest(Claim{ReturnedAt: returnedAt}, items, nil)
	if err != nil {
		t.Fatalf("RenderDigest() error = %v", err)
	}

	if got := utf8.RuneCountInString(body); got > MaxMarkdownRunes {
		t.Fatalf("RenderDigest() rune count = %d, want <= %d", got, MaxMarkdownRunes)
	}
}

func TestRenderDigestRejectsInvalidStoredMessageIdentity(t *testing.T) {
	_, err := RenderDigest(Claim{ReturnedAt: time.Now()}, []Item{{
		RoomID:          "not-a-room",
		SourceMessageID: "2",
		MentionedAt:     time.Now().Add(-time.Hour),
	}}, nil)
	if err == nil {
		t.Fatal("RenderDigest() error = nil, want validation failure")
	}
}
