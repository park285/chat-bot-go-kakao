package latex

import (
	"strings"
	"testing"
	"time"
)

func TestNormalizeLooseDisplayMathBlocksWrapsLatexBlock(t *testing.T) {
	t.Parallel()

	input := "before\n[\n\\alpha + 1\n]\nafter"
	expected := "before\n\\[\\alpha + 1\\]\nafter"

	if got := NormalizeLooseDisplayMathBlocks(input); got != expected {
		t.Fatalf("NormalizeLooseDisplayMathBlocks() = %q, want %q", got, expected)
	}
}

func TestNormalizeLooseDisplayMathBlocksUnclosedBracketBoundedTime(t *testing.T) {
	t.Parallel()

	input := strings.Repeat("[\n", 100000)
	done := make(chan struct{})

	go func() {
		got := NormalizeLooseDisplayMathBlocks(input)
		if got != input {
			t.Error("NormalizeLooseDisplayMathBlocks() changed unmatched input")
		}

		close(done)
	}()

	select {
	case <-done:
	case <-time.After(3 * time.Second):
		t.Fatal("loose display math normalization did not complete in time")
	}
}

func unformatted(value string) string { return value }

func TestTransformLooseInlineLatexParensPreservesNestedPlainText(t *testing.T) {
	t.Parallel()

	input := "keep (plain (nested)) and render (\\alpha + \\beta)"
	expected := "keep (plain (nested)) and render (α + β)"

	if got := TransformLooseInlineLatexParens(input, unformatted); got != expected {
		t.Fatalf("TransformLooseInlineLatexParens() = %q, want %q", got, expected)
	}
}

func TestTransformLooseInlineLatexParensUnmatchedOpenBoundedTime(t *testing.T) {
	t.Parallel()

	input := strings.Repeat("(", 300000)
	done := make(chan struct{})

	go func() {
		got := TransformLooseInlineLatexParens(input, unformatted)
		if got != input {
			t.Error("TransformLooseInlineLatexParens() changed unmatched input")
		}

		close(done)
	}()

	select {
	case <-done:
	case <-time.After(3 * time.Second):
		t.Fatal("loose inline latex rendering did not complete in time")
	}
}
