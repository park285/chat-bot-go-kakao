package bot

import (
	"fmt"
	"math"
	"sort"
	"strconv"
	"strings"
	"time"
)

type chatStatsNicknameHistoryGroup struct {
	root      string
	timestamp int64
	changes   []NicknameHistoryEntry
}

func renderMentionChatStats(stats chatStatsResult) string {
	var b strings.Builder

	fmt.Fprintf(&b, "📊 %s님의 채팅 통계 📊\n\n", stats.nickname)
	b.WriteString("════════ 일반 통계 ════════\n\n")
	b.WriteString("🔹 오늘 기록\n")
	fmt.Fprintf(&b, "  💬 채팅: %s회\n", formatChatStatsInt(stats.today.messageCount))
	fmt.Fprintf(&b, "  🅰️ 글자: %s자\n", formatChatStatsInt(stats.today.charCount))
	fmt.Fprintf(&b, "  📁 파일: %s개\n\n", formatChatStatsInt(stats.today.fileCount))
	b.WriteString("🔹 전체 기록\n")
	fmt.Fprintf(&b, "  💬 총 채팅: %s회\n", formatChatStatsInt(stats.total.messageCount))
	fmt.Fprintf(&b, "  🔤 누적 글자: %s자\n", formatChatStatsInt(stats.total.charCount))
	fmt.Fprintf(&b, "  🅰️ 평균 글자: %.1f자\n", chatStatsAverageChars(stats.total))
	fmt.Fprintf(&b, "  📁 첨부 파일: %s개\n\n\n", formatChatStatsInt(stats.total.fileCount))

	b.WriteString("════════ 시간대별 통계 ════════\n\n")
	renderChatStatsHourly(&b, stats.hourly)

	b.WriteString("\n\n════════ 요일별 통계 ════════\n\n")
	renderChatStatsWeekday(&b, stats.weekday)

	b.WriteString("\n\n════════ 닉네임 이력 ════════\n\n")
	renderChatStatsNicknameHistory(&b, stats.history)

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
		fmt.Fprintf(b, "%02d시  |  %s  (%s회)", hour, chatStatsBar(count, maxCount), formatChatStatsInt(count))
		wrote = true
		lastGroup = group
	}
}

func chatStatsHourGroup(hour int) int {
	switch {
	case hour <= 2:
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
		fmt.Fprintf(b, "%s  |  %s  (%s회)", name, chatStatsBar(weekday[i], maxCount), formatChatStatsInt(weekday[i]))
	}
}

func renderChatStatsNicknameHistory(b *strings.Builder, history []NicknameHistoryEntry) {
	groups := chatStatsNicknameHistoryGroups(history)
	if len(groups) == 0 {
		b.WriteString("변경 이력이 없습니다.")

		return
	}

	for i, group := range groups {
		if i > 0 {
			b.WriteByte('\n')
		}

		fmt.Fprintf(b, "• %s", nicknameHistoryDisplayValue(group.root, "(이전 없음)"))
		if group.timestamp > 0 {
			fmt.Fprintf(b, " (%s)", chatStatsHistoryTimestamp(group.timestamp))
		}

		for _, entry := range group.changes {
			fmt.Fprintf(
				b,
				"\n    ↳ %s (%s)",
				nicknameHistoryDisplayValue(entry.NewNickname, "(현재 없음)"),
				chatStatsHistoryTimestamp(entry.Timestamp),
			)
		}
	}
}

func chatStatsNicknameHistoryGroups(history []NicknameHistoryEntry) []chatStatsNicknameHistoryGroup {
	entries := append([]NicknameHistoryEntry(nil), history...)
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

func sortNicknameHistoryAscending(history []NicknameHistoryEntry) {
	sort.SliceStable(history, func(i, j int) bool {
		return normalizeEventTimestamp(history[i].Timestamp) < normalizeEventTimestamp(history[j].Timestamp)
	})
}

func chatStatsHistoryTimestamp(timestamp int64) string {
	if timestamp <= 0 {
		return "시간 정보 없음"
	}

	return time.Unix(normalizeEventTimestamp(timestamp), 0).In(chatStatsTimeZone).Format("2006-01-02 15:04")
}

func chatStatsAverageChars(total chatStatsPeriodCounters) float64 {
	if total.messageCount == 0 {
		return 0
	}

	return float64(total.charCount) / float64(total.messageCount)
}

func chatStatsBar(count, maxCount int) string {
	if maxCount <= 0 || count <= 0 {
		return strings.Repeat("　", chatStatsBarWidth)
	}

	totalUnits := chatStatsBarWidth * 8
	filledUnits := int(math.Round(float64(count) * float64(totalUnits) / float64(maxCount)))
	if filledUnits == 0 {
		filledUnits = 1
	}
	if filledUnits > totalUnits {
		filledUnits = totalUnits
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

	return bar + strings.Repeat("　", chatStatsBarWidth-usedCells)
}

func maxChatStatsCount(values []int) int {
	maxValue := 0
	for _, value := range values {
		if value > maxValue {
			maxValue = value
		}
	}

	return maxValue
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
