package bot

import (
	"os"
	"path/filepath"
	"regexp"
	"runtime"
	"testing"
)

func TestCommandRouterCoversDeclaredCommandKinds(t *testing.T) {
	t.Parallel()

	declared := declaredCommandKindsForTest(t)
	intentionalNoRouter := map[CommandKind]string{
		CommandUnknown:       "zero value is rejected before router dispatch",
		CommandDrawImageEdit: "observed image edit commands are handled before router dispatch",
	}

	for _, kind := range declared {
		if _, ok := intentionalNoRouter[kind]; ok {
			continue
		}

		if _, ok := commandHandlers[kind]; !ok {
			t.Fatalf("command kind %q has no router handler", kind)
		}
	}

	for kind := range commandHandlers {
		if _, ok := intentionalNoRouter[kind]; ok {
			t.Fatalf("command kind %q should remain outside command router: %s", kind, intentionalNoRouter[kind])
		}
	}
}

func declaredCommandKindsForTest(t *testing.T) []CommandKind {
	t.Helper()

	_, filename, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("locate command router test")
	}

	parserTypesPath := filepath.Join(filepath.Dir(filename), "parser_types.go")
	// #nosec G304 -- 테스트가 고정된 repository-local parser_types.go만 읽는다.
	data, err := os.ReadFile(parserTypesPath)
	if err != nil {
		t.Fatalf("read parser_types.go: %v", err)
	}

	matches := regexp.MustCompile(`(?m)^\s*Command[A-Za-z0-9_]*\s+CommandKind\s*=\s*"([^"]*)"`).FindAllSubmatch(data, -1)
	if len(matches) == 0 {
		t.Fatal("no CommandKind declarations found in parser_types.go")
	}

	kinds := make([]CommandKind, 0, len(matches))
	for _, match := range matches {
		kinds = append(kinds, CommandKind(match[1]))
	}

	return kinds
}
