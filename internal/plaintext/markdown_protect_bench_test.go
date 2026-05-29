package plaintext

import (
	"strings"
	"testing"
)

// BenchmarkMarkdownPlaceholderRestore는 여러 placeholder 토큰이 박힌 텍스트의 복원 비용을 측정한다.
// 토큰 수가 늘수록 단일 패스(NewReplacer)와 N회 ReplaceAll의 차이가 드러난다.
func BenchmarkMarkdownPlaceholderRestore(b *testing.B) {
	const placeholders = 16

	store := newMarkdownPlaceholderStore("CODE")

	var sb strings.Builder
	sb.WriteString("문단 시작 텍스트 padding padding padding\n")
	for i := 0; i < placeholders; i++ {
		token := store.Put(strings.Repeat("코드블록본문 ", 30))
		sb.WriteString("라인 ")
		sb.WriteString(token)
		sb.WriteString(" 추가 텍스트 padding padding padding padding\n")
	}
	text := sb.String()

	b.ReportAllocs()
	b.ResetTimer()

	for i := 0; i < b.N; i++ {
		_ = store.Restore(text)
	}
}
