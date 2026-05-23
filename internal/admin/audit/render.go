package audit

import (
	"fmt"
	"strings"
)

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
