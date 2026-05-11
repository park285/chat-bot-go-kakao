package bot

import (
	"strings"
	"testing"
	"time"
)

func TestRenderMentionChatStats_MatchesDetailedTemplate(t *testing.T) {
	t.Parallel()

	ts := func(year int, month time.Month, day, hour, minute int) int64 {
		return time.Date(year, month, day, hour, minute, 0, 0, chatStatsTimeZone).Unix()
	}

	stats := chatStatsResult{
		nickname: "밝은하늘을보라",
		today: chatStatsPeriodCounters{
			messageCount: 34,
			charCount:    193,
		},
		total: chatStatsPeriodCounters{
			messageCount: 3037,
			charCount:    99638,
			fileCount:    155,
		},
		hourly: [24]int{
			0:  155,
			1:  18,
			2:  1,
			8:  9,
			9:  33,
			10: 34,
			11: 65,
			12: 210,
			13: 139,
			14: 198,
			15: 263,
			16: 306,
			17: 251,
			18: 234,
			19: 146,
			20: 141,
			21: 175,
			22: 298,
			23: 361,
		},
		weekday: [7]int{521, 602, 369, 315, 286, 408, 536},
		history: []NicknameHistoryEntry{
			{OldNickname: "ty/입문자..", NewNickname: "토실토실 주구", Timestamp: ts(2026, time.February, 22, 17, 51)},
			{OldNickname: "토실토실 주구", NewNickname: "오늘은왠지구름이내편인것같다", Timestamp: ts(2026, time.February, 28, 22, 37)},
			{OldNickname: "오늘은왠지구름이내편인것같다", NewNickname: "주구1", Timestamp: ts(2026, time.April, 1, 12, 16)},
			{OldNickname: "주구1", NewNickname: "오늘은왠지구름이내편인것같다", Timestamp: ts(2026, time.April, 5, 13, 37)},
			{OldNickname: "오늘은왠지구름이내편인것같다", NewNickname: "초보", Timestamp: ts(2026, time.April, 18, 11, 38)},
			{OldNickname: "초보", NewNickname: "밝은하늘을보라", Timestamp: ts(2026, time.May, 11, 16, 0)},
		},
	}

	got := renderMentionChatStats(stats)
	for _, want := range []string{
		"00시  |  █████▏　　　　　　  (155회)",
		"01시  |  ▋　　　　　　　　　　　  (18회)",
		"02시  |  ▏　　　　　　　　　　　  (1회)\n\n08시",
		"11시  |  ██▏　　　　　　　　　  (65회)\n\n12시",
		"17시  |  ████████▍　　　  (251회)\n\n18시",
		"월요일  |  ████████████  (602회)",
		"화요일  |  ███████▍　　　　  (369회)",
		"토요일  |  ██████████▋　  (536회)",
		"• ty/입문자..\n    ↳ 토실토실 주구 (2026-02-22 17:51)\n    ↳ 오늘은왠지구름이내편인것같다 (2026-02-28 22:37)\n    ↳ 주구1 (2026-04-01 12:16)",
		"• 오늘은왠지구름이내편인것같다 (2026-04-05 13:37)\n    ↳ 초보 (2026-04-18 11:38)\n    ↳ 밝은하늘을보라 (2026-05-11 16:00)",
	} {
		if !strings.Contains(got, want) {
			t.Fatalf("rendered stats = %q, want contains %q", got, want)
		}
	}

	if gotBullets := strings.Count(got, "• "); gotBullets != 2 {
		t.Fatalf("nickname history bullet count = %d, want 2 in %q", gotBullets, got)
	}
}
