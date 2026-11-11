package sessioncmd

import (
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func formatDeleteResults(results []deleteResult, msgs *messageprovider.Provider) string {
	var sb strings.Builder

	for i, r := range results {
		if i > 0 {
			sb.WriteByte('\n')
		}

		if r.NotFound {
			sb.WriteString(msgs.Get("bot.session.errors.not_found"))

			continue
		}

		if r.Failed {
			sb.WriteString(msgs.Get("bot.session.errors.delete_retry_required"))

			continue
		}

		sb.WriteString(msgs.Get("bot.session.delete_done", messageprovider.P("Seq", r.Seq)))
	}

	return sb.String()
}

func formatSessionList(refs []session.SessionRef, metaMap map[string]sessionListMeta) string {
	var sb strings.Builder

	for _, ref := range refs {
		meta, hasMeta := metaMap[ref.SessionID]

		seq := 0
		preview := fallbackSessionPreview(ref.SessionID)

		if hasMeta {
			seq = meta.Seq
			if meta.Preview != "" {
				preview = truncatePreview(meta.Preview, 40)
			}
		}

		line := formatSessionLine(seq, preview, ref.LastActivity)
		sb.WriteString(line)
		sb.WriteByte('\n')
	}

	return strings.TrimRight(sb.String(), "\n")
}

func fallbackSessionPreview(sessionID string) string {
	trimmed := strings.TrimSpace(sessionID)
	if trimmed == "" {
		return "unknown"
	}

	return truncatePreview(trimmed, 8) + "…"
}

func formatSessionLine(seq int, preview string, lastActivity time.Time) string {
	dateStr := formatSessionDate(lastActivity)

	var sb strings.Builder

	fmt.Fprintf(&sb, "[%d] %s (%s)", seq, preview, dateStr)

	return sb.String()
}

func formatSessionDate(t time.Time) string {
	kst := t.In(types.KSTZone)

	return fmt.Sprintf("%02d-%02d %02d:%02d", kst.Month(), kst.Day(), kst.Hour(), kst.Minute())
}

func truncatePreview(s string, maxRunes int) string {
	runes := []rune(s)
	if len(runes) <= maxRunes {
		return s
	}

	return string(runes[:maxRunes]) + "…"
}
