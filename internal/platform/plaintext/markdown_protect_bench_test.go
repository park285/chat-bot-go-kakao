package plaintext

import (
	"strings"
	"testing"
)

func BenchmarkMarkdownPlaceholderRestore(b *testing.B) {
	const placeholders = 16

	store := newMarkdownPlaceholderStore("CODE")

	var sb strings.Builder

	sb.WriteString("문단 시작 텍스트 padding padding padding\n")

	for range placeholders {
		token := store.Put(strings.Repeat("코드블록본문 ", 30))

		sb.WriteString("라인 ")
		sb.WriteString(token)
		sb.WriteString(" 추가 텍스트 padding padding padding padding\n")
	}

	text := sb.String()

	b.ReportAllocs()
	b.ResetTimer()

	for b.Loop() {
		_ = store.Restore(text)
	}
}
