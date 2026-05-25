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
		Nickname: "밝은하늘을보라",
		Today: chatStatsPeriodCounters{
			MessageCount: 34,
			CharCount:    193,
		},
		Total: chatStatsPeriodCounters{
			MessageCount: 3037,
			CharCount:    99638,
			FileCount:    155,
		},
		Hourly: [24]int{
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
		Weekday: [7]int{521, 602, 369, 315, 286, 408, 536},
		History: []NicknameHistoryEntry{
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
		"02시  |  　　　　　　　　　　　　  (1회)\n\n08시",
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

func testHourlyScopeStats() chatStatsResult {
	return chatStatsResult{
		Nickname: "계약대상",
		Total: chatStatsPeriodCounters{
			MessageCount: 11615,
		},
		Hourly: [24]int{
			0:  1065,
			1:  1192,
			2:  506,
			3:  46,
			4:  8,
			6:  1,
			8:  10,
			9:  125,
			10: 204,
			11: 491,
			12: 414,
			13: 577,
			14: 972,
			15: 652,
			16: 373,
			17: 792,
			18: 677,
			19: 422,
			20: 417,
			21: 652,
			22: 1003,
			23: 1016,
		},
		Weekday: [7]int{3006, 965, 1773, 1360, 1118, 2038, 1355},
	}
}

func TestRenderMentionChatStats_MatchesHourlyWeekdayScopeContract(t *testing.T) {
	t.Parallel()

	stats := testHourlyScopeStats()

	if got := sumChatStatsCounts(stats.Hourly[:]); got != stats.Total.MessageCount {
		t.Fatalf("hourly sum = %d, want total message count %d", got, stats.Total.MessageCount)
	}

	if got := sumChatStatsCounts(stats.Weekday[:]); got != stats.Total.MessageCount {
		t.Fatalf("weekday sum = %d, want total message count %d", got, stats.Total.MessageCount)
	}

	blankBar := strings.Repeat("　", chatStatsBarWidth)
	wantHourly := strings.Join([]string{
		"════════ 시간대별 통계 ════════",
		"",
		"00시  |  ██████████▊　  (1065회)",
		"01시  |  ████████████  (1192회)",
		"02시  |  █████▏　　　　　　  (506회)",
		"03시  |  ▌　　　　　　　　　　　  (46회)",
		"04시  |  ▏　　　　　　　　　　　  (8회)",
		"",
		"06시  |  " + blankBar + "  (1회)",
		"08시  |  ▏　　　　　　　　　　　  (10회)",
		"09시  |  █▎　　　　　　　　　　  (125회)",
		"10시  |  ██　　　　　　　　　　  (204회)",
		"11시  |  █████　　　　　　　  (491회)",
		"",
		"12시  |  ████▏　　　　　　　  (414회)",
		"13시  |  █████▊　　　　　　  (577회)",
		"14시  |  █████████▊　　  (972회)",
		"15시  |  ██████▋　　　　　  (652회)",
		"16시  |  ███▊　　　　　　　　  (373회)",
		"17시  |  ████████　　　　  (792회)",
		"",
		"18시  |  ██████▉　　　　　  (677회)",
		"19시  |  ████▎　　　　　　　  (422회)",
		"20시  |  ████▎　　　　　　　  (417회)",
		"21시  |  ██████▋　　　　　  (652회)",
		"22시  |  ██████████▏　  (1003회)",
		"23시  |  ██████████▎　  (1016회)",
	}, "\n")
	wantWeekday := strings.Join([]string{
		"════════ 요일별 통계 ════════",
		"",
		"일요일  |  ████████████  (3006회)",
		"월요일  |  ███▉　　　　　　　　  (965회)",
		"화요일  |  ███████▏　　　　  (1773회)",
		"수요일  |  █████▍　　　　　　  (1360회)",
		"목요일  |  ████▌　　　　　　　  (1118회)",
		"금요일  |  ████████▏　　　  (2038회)",
		"토요일  |  █████▍　　　　　　  (1355회)",
	}, "\n")

	got := renderMentionChatStats(stats)

	for _, want := range []string{wantHourly, wantWeekday} {
		if !strings.Contains(got, want) {
			t.Fatalf("rendered stats = %q, want contains %q", got, want)
		}
	}
}

func sumChatStatsCounts(values []int) int {
	total := 0

	for _, value := range values {
		total += value
	}

	return total
}
