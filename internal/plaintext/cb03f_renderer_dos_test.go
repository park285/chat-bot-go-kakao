package plaintext

import (
	"strings"
	"testing"
	"time"
	"unicode/utf8"
)

func TestCB03fPreviousMarkdownRuneIsConstantTime_034344ee(t *testing.T) {
	t.Parallel()

	text := strings.Repeat("가나다라마", 100000) + "*"
	byteIndex := len(text) - len("*")

	if got := previousMarkdownRune(text, byteIndex); got == 0 {
		t.Fatal("previousMarkdownRune returned 0 for a non-empty prefix")
	}

	last, _ := utf8.DecodeLastRuneInString(text[:byteIndex])
	if got := previousMarkdownRune(text, byteIndex); got != last {
		t.Fatalf("previousMarkdownRune = %q, want %q", got, last)
	}
}

func TestCB03fEmphasisRenderingBoundedTime_034344ee(t *testing.T) {
	t.Parallel()

	input := strings.Repeat("*굵게* 그리고 _기울임_ 텍스트 ", 20000)

	done := make(chan struct{})

	go func() {
		_ = renderMarkdownEmphasis(input, MarkdownOptions{UseKakaoMarkdown: true})
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(3 * time.Second):
		t.Fatal("emphasis rendering did not complete in time (quadratic CPU DoS)")
	}
}

func TestCB03fMarkdownTableOutputAmplificationCapped_d7d6caa5(t *testing.T) {
	t.Parallel()

	var sb strings.Builder

	columns := 100
	rows := 1000

	header := "|" + strings.Repeat(" col |", columns)
	sep := "|" + strings.Repeat(" --- |", columns)

	sb.WriteString(header + "\n")
	sb.WriteString(sep + "\n")

	for r := 0; r < rows; r++ {
		sb.WriteString("|" + strings.Repeat(" v |", columns) + "\n")
	}

	output := renderMarkdownTables(sb.String())
	lineCount := strings.Count(output, "\n") + 1

	if lineCount > maxTableOutputLines+10 {
		t.Fatalf("table rendering produced %d lines, want <= %d (output amplification)", lineCount, maxTableOutputLines+10)
	}
}
