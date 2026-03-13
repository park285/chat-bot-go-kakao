package security

import (
	"os"
	"path/filepath"
	"testing"
)

func TestFindRulepackFiles(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	for _, name := range []string{"a.yml", "b.yaml", "c.txt"} {
		if err := os.WriteFile(filepath.Join(dir, name), []byte(""), 0o644); err != nil {
			t.Fatal(err)
		}
	}
	files := findRulepackFiles(dir)
	if len(files) != 2 {
		t.Fatalf("expected 2 rulepack files, got %d", len(files))
	}
}

func TestCompileRulepackErrors(t *testing.T) {
	t.Parallel()

	_, err := compileRulepack(rawRulepack{Rules: []rawRule{{ID: "x", Type: "unknown", Weight: 1}}})
	if err == nil {
		t.Fatalf("expected error for unknown rule type")
	}
}
