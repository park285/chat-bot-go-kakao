package plaintext

import (
	"strings"
	"testing"
	"time"
)

func TestCB03fEmphasisRenderingBoundedTime_034344ee(t *testing.T) {
	t.Parallel()

	input := strings.Repeat("*굵게* 그리고 _기울임_ 텍스트 ", 20000)
	done := make(chan struct{})

	go func() {
		_ = renderMarkdownEmphasis(input)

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

	header := "|" + strings.Repeat(" col |", 100)
	sep := "|" + strings.Repeat(" --- |", 100)

	sb.WriteString(header + "\n" + sep + "\n")

	for range 1000 {
		sb.WriteString("|" + strings.Repeat(" v |", 100) + "\n")
	}

	output := renderMarkdownTables(sb.String())
	lineCount := strings.Count(output, "\n") + 1

	if lineCount > maxTableOutputLines+10 {
		t.Fatalf("table rendering produced %d lines, want <= %d (output amplification)", lineCount, maxTableOutputLines+10)
	}
}
