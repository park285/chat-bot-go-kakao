package parse

import "testing"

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
