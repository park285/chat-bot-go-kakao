package parse

import "testing"

func TestParseCommandAllocationBudget(t *testing.T) {
	for _, tc := range []struct {
		name string
		raw  string
	}{
		{"plain", "오늘 저녁 뭐 먹을지 추천 좀 해주세요 다들 퇴근하셨나요"},
		{"question", "!질문 도쿄에서 3박 4일 일정으로 가볼 만한 곳을 추천해줘"},
	} {
		var got ParsedCommand

		allocs := testing.AllocsPerRun(100, func() {
			got = ParseCommand(tc.raw)
		})
		if allocs > 0 {
			t.Errorf("ParseCommand(%s) allocs/op = %.1f, want 0 (got=%+v)", tc.name, allocs, got)
		}
	}
}

func BenchmarkParseCommandPlainChat(b *testing.B) {
	raw := "오늘 저녁 뭐 먹을지 추천 좀 해주세요 다들 퇴근하셨나요"

	b.ReportAllocs()

	for b.Loop() {
		if got := ParseCommand(raw); got.Accepted {
			b.Fatalf("ParseCommand(%q).Accepted = true, want false", raw)
		}
	}
}

func BenchmarkParseCommandQuestion(b *testing.B) {
	raw := "!질문 도쿄에서 3박 4일 일정으로 가볼 만한 곳을 추천해줘"

	b.ReportAllocs()

	for b.Loop() {
		got := ParseCommand(raw)
		if !got.Accepted || got.Kind != CommandAsk {
			b.Fatalf("ParseCommand(%q) = %+v, want accepted question", raw, got)
		}
	}
}
