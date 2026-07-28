package parse

import "testing"

var drawWorkSink bool

func TestIsDrawWorkMatchesCommandParser(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		raw      string
		wantDraw bool
	}{
		{raw: "!그림 고양이", wantDraw: true},
		{raw: "!그림\t고양이", wantDraw: true},
		{raw: "!그림\n고양이", wantDraw: true},
		{raw: "!질문 이미지 생성 귀여운 고양이", wantDraw: true},
		{raw: "!질문 그림 귀여운 고양이", wantDraw: true},
		{raw: "!질문 그려줘 해질녘 바다", wantDraw: true},
		{raw: "!그림"},
		{raw: "!그림   "},
		{raw: "!질문 이미지 생성해줘"},
		{raw: "!질문 그림"},
		{raw: "!그림자 고양이"},
		{raw: "!질문 그림을 설명해줘"},
		{raw: "일반 채팅"},
		{raw: ""},
	} {
		t.Run(test.raw, func(t *testing.T) {
			t.Parallel()

			parsed := ParseCommand(test.raw)
			got := IsDrawWork(test.raw)

			if got != test.wantDraw {
				t.Fatalf("IsDrawWork(%q) = %t, want %t", test.raw, got, test.wantDraw)
			}

			parserDraw := parsed.Accepted && parsed.Kind == CommandDrawImage
			if got != parserDraw {
				t.Fatalf("lane/parser drift for %q: lane=%t parsed=%#v", test.raw, got, parsed)
			}
		})
	}
}

func TestIsDrawWorkAllocationBudget(t *testing.T) {
	for _, raw := range []string{
		"일반 채팅",
		"!질문 긴 일반 질문",
		"!그림 고양이",
	} {
		allocs := testing.AllocsPerRun(1000, func() {
			drawWorkSink = IsDrawWork(raw)
		})
		if allocs != 0 {
			t.Fatalf("IsDrawWork(%q) allocations = %.2f, want 0", raw, allocs)
		}
	}
}

func BenchmarkIsDrawWorkPlainChat(b *testing.B) {
	b.ReportAllocs()

	for b.Loop() {
		drawWorkSink = IsDrawWork("오늘 저녁 뭐 먹을지 추천 좀 해주세요")
	}
}

func BenchmarkIsDrawWorkQuestion(b *testing.B) {
	b.ReportAllocs()

	for b.Loop() {
		drawWorkSink = IsDrawWork("!질문 도쿄에서 3박 4일 일정 추천해줘")
	}
}

func BenchmarkIsDrawWorkDrawCommand(b *testing.B) {
	b.ReportAllocs()

	for b.Loop() {
		drawWorkSink = IsDrawWork("!그림 미래 도시를 그려줘")
	}
}
