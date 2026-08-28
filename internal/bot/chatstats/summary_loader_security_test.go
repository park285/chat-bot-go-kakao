package chatstats

import (
	"testing"
	"time"
)

func TestChatSummaryRecentMessagesRequestBoundsHistoryWindow(t *testing.T) {
	t.Parallel()

	before := time.Now().Unix()
	req := buildChatSummaryRecentMessagesRequest(1, Scope{}, chatSummaryPageCursor{}, 10)
	after := time.Now().Unix()

	if req.SinceCreatedAt == nil || req.UntilCreatedAt == nil {
		t.Fatalf("history bounds = (%v, %v), want both set", req.SinceCreatedAt, req.UntilCreatedAt)
	}

	if *req.UntilCreatedAt < before || *req.UntilCreatedAt > after {
		t.Fatalf("UntilCreatedAt = %d, want between %d and %d", *req.UntilCreatedAt, before, after)
	}

	if got := *req.UntilCreatedAt - *req.SinceCreatedAt; got != int64(chatSummaryMaxLookback/time.Second) {
		t.Fatalf("history window = %d seconds, want %s", got, chatSummaryMaxLookback)
	}
}
