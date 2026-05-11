package moderncheck

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestCheckDirReportsForbiddenModernGoPatterns(t *testing.T) {
	dir := t.TempDir()
	writeFile(t, dir, "legacy.go", `package fixture

import (
	"io/ioutil"
	"sort"
)

func legacy(values []string) interface{} {
	sort.Strings(values)
	sort.Slice(values, func(i, j int) bool { return values[i] < values[j] })
	_, _ = ioutil.ReadFile("x")
	return values
}
`)

	violations, err := CheckDir(dir)
	if err != nil {
		t.Fatalf("CheckDir() error = %v", err)
	}

	got := violationRules(violations)
	want := []string{"interface{}", "io/ioutil", "sort.Slice", "sort.Strings"}
	for _, rule := range want {
		if !contains(got, rule) {
			t.Fatalf("violations = %v, want rule %q", got, rule)
		}
	}
}

func TestCheckDirHonorsModernGoAllowComment(t *testing.T) {
	dir := t.TempDir()
	writeFile(t, dir, "allowed.go", `package fixture

import "sort"

func allowed(values []string) {
	// modern-go:allow sort.Slice because the index-based closure is intentional.
	sort.Slice(values, func(i, j int) bool { return values[i] < values[j] })
}
`)

	violations, err := CheckDir(dir)
	if err != nil {
		t.Fatalf("CheckDir() error = %v", err)
	}
	if len(violations) != 0 {
		t.Fatalf("violations = %v, want none", violations)
	}
}

func writeFile(t *testing.T, dir, name, content string) {
	t.Helper()

	path := filepath.Join(dir, name)
	if err := os.WriteFile(path, []byte(content), 0o644); err != nil {
		t.Fatalf("write fixture: %v", err)
	}
}

func violationRules(violations []Violation) []string {
	rules := make([]string, 0, len(violations))
	for _, violation := range violations {
		rules = append(rules, violation.Rule)
	}

	return rules
}

func contains(values []string, target string) bool {
	for _, value := range values {
		if strings.EqualFold(value, target) {
			return true
		}
	}

	return false
}
