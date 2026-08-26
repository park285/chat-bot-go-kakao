package moderncheck

import (
	"os"
	"path/filepath"
	"slices"
	"testing"
)

func TestCheckDirReportsForbiddenModernGoPatterns(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "legacy.go", `package fixture

import (
	"crypto/cipher"
	"crypto/dsa"
	"go/ast"
	"go/parser"
	"io/ioutil"
	"math/rand"
	"runtime"
	"sort"
)

func legacy(values []string) interface{} {
	sort.Strings(values)
	sort.Slice(values, func(i, j int) bool { return values[i] < values[j] })
	sort.SliceStable(values, func(i, j int) bool { return values[i] < values[j] })
	sort.Ints([]int{2, 1})
	sort.Float64s([]float64{2, 1})
	runtime.SetFinalizer(&values, func(*[]string) {})
	_ = dsa.Parameters{}
	_, _ = rand.Read(nil)
	_ = cipher.NewOFB
	_ = parser.ParseDir
	_ = ast.FilterPackage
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
		"go/ast-legacy",
		"go/parser.ParseDir",
		"interface{}",
		"io/ioutil",
		"math/rand.Read",
		"runtime.SetFinalizer",
		"sort.Float64s",
		"sort.Ints",
		"sort.Slice",
		"sort.SliceStable",
		"sort.Strings",
	}

	for _, rule := range want {
		if !slices.Contains(got, rule) {
			t.Fatalf("violations = %v, want rule %q", got, rule)
		}
	}
}

func TestCheckDirResolvesImportAliases(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "aliases.go", `package fixture

import (
	weak "math/rand"
	oldsort "sort"
)

func legacy(values []string) {
	oldsort.Strings(values)
	_, _ = weak.Read(nil)
}
`)

	violations, err := CheckDir(dir)
	if err != nil {
		t.Fatalf("CheckDir() error = %v", err)
	}

	got := violationRules(violations)

	for _, rule := range []string{"math/rand.Read", "sort.Strings"} {
		if !slices.Contains(got, rule) {
			t.Fatalf("violations = %v, want alias rule %q", got, rule)
		}
	}
}

func TestCheckDirIgnoresLocalShadowingAndSameNamedMethods(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "local.go", `package fixture

type localSorter struct{}

func (localSorter) Slice([]string, func(int, int) bool) {}

type localRuntime struct{}

func (localRuntime) SetFinalizer() {}

type localRandom struct{}

func (localRandom) Read([]byte) (int, error) { return 0, nil }

func clean(values []string) {
	sort := localSorter{}
	sort.Slice(values, func(i, j int) bool { return values[i] < values[j] })

	runtime := localRuntime{}
	runtime.SetFinalizer()

	rand := localRandom{}
	_, _ = rand.Read(nil)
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

func TestCheckDirDistinguishesCryptoRandAndAllowsElliptic(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "crypto.go", `package fixture

import (
	"crypto/elliptic"
	rand "crypto/rand"
)

var (
	_ = elliptic.P256
	_ = rand.Read
)
`)

	violations, err := CheckDir(dir)
	if err != nil {
		t.Fatalf("CheckDir() error = %v", err)
	}

	if len(violations) != 0 {
		t.Fatalf("violations = %v, want none", violations)
	}
}

func TestCheckDirDoesNotInferHostParsingFromStringOperations(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "strings.go", `package fixture

import (
	"fmt"
	"strings"
)

func formatting(address string, port int) (string, bool) {
	return fmt.Sprintf("%s:%d", address, port), strings.Contains(address, ":")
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

func TestCheckDirHonorsModernGoAllowComment(t *testing.T) {
	dir := newFixtureDir(t)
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

func TestCheckDirScopesAllowCommentToNextLine(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "scope.go", `package fixture

import "sort"

func partiallyAllowed(stringsValue []string, intsValue []int) {
	// modern-go:allow sort.Strings because this one call is intentional.
	sort.Strings(stringsValue)
	sort.Ints(intsValue)
}
`)

	violations, err := CheckDir(dir)
	if err != nil {
		t.Fatalf("CheckDir() error = %v", err)
	}

	got := violationRules(violations)
	if slices.Contains(got, "sort.Strings") || !slices.Contains(got, "sort.Ints") {
		t.Fatalf("violations = %v, want only the non-adjacent sort.Ints call", got)
	}
}

func TestCheckDirRejectsPartialAllowRuleName(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "partial.go", `package fixture

import "sort"

func notAllowed(values []string) {
	// modern-go:allow alligator is not the all directive.
	sort.Strings(values)
}
`)

	violations, err := CheckDir(dir)
	if err != nil {
		t.Fatalf("CheckDir() error = %v", err)
	}

	if !slices.Contains(violationRules(violations), "sort.Strings") {
		t.Fatalf("violations = %v, want sort.Strings", violations)
	}
}

func TestCheckDirFailsClosedOnTypeErrors(t *testing.T) {
	dir := newFixtureDir(t)
	writeFile(t, dir, "broken.go", `package fixture

func broken() {
	_ = missingIdentifier
}
`)

	if _, err := CheckDir(dir); err == nil {
		t.Fatal("CheckDir() error = nil, want package loading error")
	}
}

func newFixtureDir(t *testing.T) string {
	t.Helper()

	dir := t.TempDir()
	writeFile(t, dir, "go.mod", "module example.invalid/fixture\n\ngo 1.27.0\n")

	return dir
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
