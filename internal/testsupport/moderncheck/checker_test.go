package moderncheck

import (
	"os"
	"path/filepath"
	"slices"
	"testing"
)

func TestCheckDirReportsForbiddenModernGoPatterns(t *testing.T) {
	dir := t.TempDir()
	writeFile(t, dir, "legacy.go", `package fixture

import (
	"crypto/cipher"
	"crypto/dsa"
	"crypto/elliptic"
	"fmt"
	"io/ioutil"
	"math/rand"
	"runtime"
	"sort"
	"strings"
)

func legacy(values []string) interface{} {
	addr := "localhost:6379"
	sort.Strings(values)
	sort.Slice(values, func(i, j int) bool { return values[i] < values[j] })
	sort.SliceStable(values, func(i, j int) bool { return values[i] < values[j] })
	sort.Ints([]int{2, 1})
	sort.Float64s([]float64{2, 1})
	_ = fmt.Sprintf("%s:%d", "localhost", 6379)
	_ = strings.Contains(addr, ":")
	runtime.SetFinalizer(&values, func(*[]string) {})
	_, _ = elliptic.GenerateKey(elliptic.P256(), nil)
	_ = dsa.Parameters{}
	_ = rand.Read
	_ = cipher.NewOFB
	_, _ = ioutil.ReadFile("x")
	return values
}
`)

	violations, err := CheckDir(dir)
	if err != nil {
		t.Fatalf("CheckDir() error = %v", err)
	}

	got := violationRules(violations)
	want := []string{
		"crypto/cipher-legacy-stream",
		"crypto/dsa",
		"crypto/elliptic",
		"fmt.Sprintf-hostport",
		"interface{}",
		"io/ioutil",
		"math/rand.Read",
		"runtime.SetFinalizer",
		"sort.Float64s",
		"sort.Ints",
		"sort.Slice",
		"sort.SliceStable",
		"sort.Strings",
		"strings.Contains-addr-colon",
	}

	for _, rule := range want {
		if !slices.Contains(got, rule) {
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
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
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
