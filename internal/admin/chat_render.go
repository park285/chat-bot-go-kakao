package admin

import (
	"fmt"
	"slices"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func RenderStatusChat(principal Principal, deps DependencyStatus, problems []string, runtime *RuntimeSummary) string {
	status := "ready"

	if len(problems) > 0 {
		status = "degraded"
	}

	lines := []string{
		fmt.Sprintf("관리자 상태: %s", status),
		fmt.Sprintf("권한: %s (%s)", principal.UserID, principal.Role.String()),
		fmt.Sprintf("의존성: valkey=%t iris=%t memory=%t postgres=%t quotaDB=%t", deps.Valkey, deps.Iris, deps.MemoryService, deps.Postgres, deps.QuotaDB),
		fmt.Sprintf("런타임: guard=%t metrics=%t workers=%d queue=%d sessionMaxTurns=%d memoryTopK=%d memoryContextLimit=%d transport=%s", runtime.GuardEnabled, runtime.MetricsEnabled, runtime.WebhookWorkerCount, runtime.WebhookQueueSize, runtime.SessionMaxTurns, runtime.MemoryTopK, runtime.MemoryContextLimit, runtime.Transport),
	}

	if len(problems) == 0 {
		lines = append(lines, "문제: 없음")
	} else {
		lines = append(lines, "문제: "+strings.Join(sortedStrings(problems), ", "))
	}

	return strings.Join(lines, "\n")
}

func RenderAuditChat(page AuditListPage) string {
	capacity := 1 + len(page.Items)
	if page.NextCursor != "" {
		capacity++
	}

	lines := make([]string, 0, capacity)

	lines = append(lines, fmt.Sprintf("관리자 감사: returned=%d total=%d hasMore=%t", len(page.Items), page.TotalCount, page.HasMore))
	for i := range page.Items {
		item := &page.Items[i]

		lines = append(lines, fmt.Sprintf("%d. %s %s admin=%s room=%s thread=%s user=%s memory=%s", i+1, item.CreatedAt, item.Action, item.AdminUserID, item.RoomID, item.ThreadID, item.UserID, item.MemoryID))
	}

	if page.NextCursor != "" {
		lines = append(lines, "nextCursor="+page.NextCursor)
	}

	return strings.Join(lines, "\n")
}

func RenderSessionChat(roomID, threadID, userID string, sess session.Session, limit, offset int, since time.Time) string {
	filtered := make([]session.Turn, 0, len(sess.Turns))
	for _, turn := range sess.Turns {
		if !since.IsZero() && turn.CreatedAt.Before(since) {
			continue
		}

		filtered = append(filtered, turn)
	}

	if offset > len(filtered) {
		offset = len(filtered)
	}

	end := min(offset+limit, len(filtered))

	lines := make([]string, 0, 1+(end-offset))

	lines = append(lines, fmt.Sprintf("세션 조회: room=%s thread=%s user=%s returned=%d total=%d offset=%d limit=%d", roomID, threadID, userID, end-offset, len(filtered), offset, limit))
	for i, turn := range filtered[offset:end] {
		preview, truncated := PreviewText(turn.Content, 120)
		if truncated {
			preview += "..."
		}

		lines = append(lines, fmt.Sprintf("%d. %s %s: %s", i+1, turn.CreatedAt.Format(time.RFC3339), turn.Role, preview))
	}

	return strings.Join(lines, "\n")
}

func sortedStrings(items []string) []string {
	cloned := append([]string(nil), items...)
	slices.Sort(cloned)

	return cloned
}
