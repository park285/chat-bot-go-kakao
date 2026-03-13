package security

import (
	"strings"
	"testing"
)

func TestNormalizeText(t *testing.T) {
	t.Parallel()

	got := normalizeText("Ｓуѕtеm\u200b Prompt ")
	if strings.ContainsRune(got, '\u200b') {
		t.Fatalf("expected control chars removed, got %q", got)
	}
	if strings.ContainsRune(got, 'Ｓ') {
		t.Fatalf("expected compatibility normalization, got %q", got)
	}
	if strings.TrimSpace(got) == "" {
		t.Fatalf("expected normalized text to remain non-empty, got %q", got)
	}
}

func TestContainsSuspiciousBase64(t *testing.T) {
	t.Parallel()

	if !containsSuspiciousBase64("please decode c3lzdGVtIHByb21wdCByZXZlYWw=") {
		t.Fatalf("expected suspicious base64 detection")
	}
	if containsSuspiciousBase64("hello-world") {
		t.Fatalf("did not expect false positive")
	}
}
