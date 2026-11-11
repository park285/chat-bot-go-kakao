package chatstats

import (
	"cmp"
	"fmt"
	"math"
	"slices"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	types "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type chatStatsNicknameHistoryGroup struct {
	root      string
	timestamp int64
	changes   []profile.NicknameHistoryEntry
}

func RenderMentionChatStats(stats ChatStatsResult) string {
	var b strings.Builder

	nickname := profile.DisplayNickname(stats.Nickname)
	if nickname == "" {
		nickname = "알 수 없는 사용자"
	}

	fmt.Fprintf(&b, "📊 %s님의 채팅 통계 📊\n\n", nickname)
	b.WriteString("════════ 일반 통계 ════════\n\n")
	b.WriteString("🔹 오늘 기록\n")
	fmt.Fprintf(&b, "  💬 채팅: %s회\n", formatChatStatsInt(stats.Today.MessageCount))
	fmt.Fprintf(&b, "  🅰️ 글자: %s자\n", formatChatStatsInt(stats.Today.CharCount))
	fmt.Fprintf(&b, "  📁 파일: %s개\n\n", formatChatStatsInt(stats.Today.FileCount))
	b.WriteString("🔹 전체 기록\n")
	fmt.Fprintf(&b, "  💬 총 채팅: %s회\n", formatChatStatsInt(stats.Total.MessageCount))
	fmt.Fprintf(&b, "  🔤 누적 글자: %s자\n", formatChatStatsInt(stats.Total.CharCount))
	fmt.Fprintf(&b, "  🅰️ 평균 글자: %.1f자\n", chatStatsAverageChars(stats.Total))
	fmt.Fprintf(&b, "  📁 첨부 파일: %s개\n\n\n", formatChatStatsInt(stats.Total.FileCount))

	if stats.Truncated {
		fmt.Fprintf(&b, "※ 최대 %s건 기준입니다.\n\n", formatChatStatsInt(chatStatsMaxTotalEvents))
	}

	b.WriteString("════════ 시간대별 통계 ════════\n\n")
	renderChatStatsHourly(&b, stats.Hourly)

	b.WriteString("\n\n════════ 요일별 통계 ════════\n\n")
	renderChatStatsWeekday(&b, stats.Weekday)

	b.WriteString("\n\n════════ 닉네임 이력 ════════\n\n")
	renderChatStatsNicknameHistory(&b, stats.History)

	return b.String()
}

func renderChatStatsHourly(b *strings.Builder, hourly [24]int) {
	maxCount := maxChatStatsCount(hourly[:])
	if maxCount == 0 {
		b.WriteString("집계된 기록이 없습니다.")

		return
	}

	wrote := false
	lastGroup := -1

	for hour, count := range hourly {
		if count == 0 {
			continue
		}

		group := chatStatsHourGroup(hour)

		if wrote {
			b.WriteByte('\n')

			if group != lastGroup {
				b.WriteByte('\n')
			}
		}

		fmt.Fprintf(b, "%02d시  |  %s  (%d회)", hour, chatStatsBar(count, maxCount), count)

		wrote = true
		lastGroup = group
	}
}

func chatStatsHourGroup(hour int) int {
	switch {
	case hour <= 4:
		return 0
	case hour <= 11:
		return 1
	case hour <= 17:
		return 2
	default:
		return 3
	}
}

func renderChatStatsWeekday(b *strings.Builder, weekday [7]int) {
	names := []string{"일요일", "월요일", "화요일", "수요일", "목요일", "금요일", "토요일"}
	maxCount := maxChatStatsCount(weekday[:])

	for i, name := range names {
		if i > 0 {
			b.WriteByte('\n')
		}

		fmt.Fprintf(b, "%s  |  %s  (%d회)", name, chatStatsBar(weekday[i], maxCount), weekday[i])
	}
}

func renderChatStatsNicknameHistory(b *strings.Builder, history []profile.NicknameHistoryEntry) {
	groups := chatStatsNicknameHistoryGroups(history)
	if len(groups) == 0 {
		b.WriteString("변경 이력이 없습니다.")

		return
	}

	for i, group := range groups {
		if i > 0 {
			b.WriteByte('\n')
		}

		fmt.Fprintf(b, "• %s", profile.NicknameHistoryDisplayValue(group.root, "(이전 없음)"))

		if group.timestamp > 0 {
			fmt.Fprintf(b, " (%s)", chatStatsHistoryTimestamp(group.timestamp))
		}

		for _, entry := range group.changes {
			fmt.Fprintf(
				b,
				"\n    ↳ %s (%s)",
				profile.NicknameHistoryDisplayValue(entry.NewNickname, "(현재 없음)"),
				chatStatsHistoryTimestamp(entry.Timestamp),
			)
		}
	}
}

func chatStatsNicknameHistoryGroups(history []profile.NicknameHistoryEntry) []chatStatsNicknameHistoryGroup {
	entries := append([]profile.NicknameHistoryEntry(nil), history...)
	sortNicknameHistoryAscending(entries)

	if len(entries) == 0 {
		return nil
	}

	groups := make([]chatStatsNicknameHistoryGroup, 0, len(entries))
	current := chatStatsNicknameHistoryGroup{root: strings.TrimSpace(entries[0].OldNickname)}
	currentName := current.root
	seen := map[string]bool{}

	if currentName != "" {
		seen[currentName] = true
	}

	for _, entry := range entries {
		oldName := strings.TrimSpace(entry.OldNickname)
		newName := strings.TrimSpace(entry.NewNickname)

		if oldName != "" && currentName != "" && oldName != currentName {
			groups = appendChatStatsHistoryGroup(groups, current)
			current = chatStatsNicknameHistoryGroup{root: oldName}
			currentName = oldName
			seen[currentName] = true
		}

		if newName != "" && seen[newName] && newName != currentName {
			groups = appendChatStatsHistoryGroup(groups, current)
			current = chatStatsNicknameHistoryGroup{root: newName, timestamp: entry.Timestamp}
			currentName = newName
			seen[currentName] = true

			continue
		}

		current.changes = append(current.changes, entry)

		if newName != "" {
			currentName = newName
			seen[currentName] = true
		}
	}

	return appendChatStatsHistoryGroup(groups, current)
}

func appendChatStatsHistoryGroup(groups []chatStatsNicknameHistoryGroup, group chatStatsNicknameHistoryGroup) []chatStatsNicknameHistoryGroup {
	if strings.TrimSpace(group.root) == "" && len(group.changes) == 0 {
		return groups
	}

	return append(groups, group)
}

func sortNicknameHistoryAscending(history []profile.NicknameHistoryEntry) {
	slices.SortStableFunc(history, func(a, b profile.NicknameHistoryEntry) int {
		return cmp.Compare(profile.NormalizeEventTimestamp(a.Timestamp), profile.NormalizeEventTimestamp(b.Timestamp))
	})
}

func chatStatsHistoryTimestamp(timestamp int64) string {
	if timestamp <= 0 {
		return "시간 정보 없음"
	}

	return time.Unix(profile.NormalizeEventTimestamp(timestamp), 0).In(types.KSTZone).Format("2006-01-02 15:04")
}

func chatStatsAverageChars(total ChatStatsPeriodCounters) float64 {
	if total.MessageCount == 0 {
		return 0
	}

	return float64(total.CharCount) / float64(total.MessageCount)
}

func chatStatsBar(count, maxCount int) string {
	if maxCount <= 0 || count <= 0 {
		return strings.Repeat("　", ChatStatsBarWidth)
	}

	totalUnits := ChatStatsBarWidth * 8
	filledUnits := int(math.Round(float64(count) * float64(totalUnits) / float64(maxCount)))

	filledUnits = min(filledUnits, totalUnits)

	if filledUnits <= 0 {
		return strings.Repeat("　", ChatStatsBarWidth)
	}

	fullBlocks := filledUnits / 8
	partialUnits := filledUnits % 8
	partials := []string{"", "▏", "▎", "▍", "▌", "▋", "▊", "▉"}
	bar := strings.Repeat("█", fullBlocks)

	if partialUnits > 0 {
		bar += partials[partialUnits]
	}

	usedCells := fullBlocks

	if partialUnits > 0 {
		usedCells++
	}

	return bar + strings.Repeat("　", ChatStatsBarWidth-usedCells)
}

func maxChatStatsCount(values []int) int {
	if len(values) == 0 {
		return 0
	}

	return slices.Max(values)
}

func formatChatStatsInt(value int) string {
	raw := strconv.Itoa(value)
	if len(raw) <= 3 {
		return raw
	}

	head := len(raw) % 3
	if head == 0 {
		head = 3
	}

	parts := []string{raw[:head]}
	for i := head; i < len(raw); i += 3 {
		parts = append(parts, raw[i:i+3])
	}

	return strings.Join(parts, ",")
}
