package websearch

import (
	"fmt"
	"go/ast"
	"go/parser"
	"go/token"
	"io/fs"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestWebSearchPackageCannotImportDurableState(t *testing.T) {
	t.Parallel()

	entries, err := os.ReadDir(".")
	if err != nil {
		t.Fatalf("read websearch package: %v", err)
	}

	for _, entry := range entries {
		if entry.IsDir() || !strings.HasSuffix(entry.Name(), ".go") || strings.HasSuffix(entry.Name(), "_test.go") {
			continue
		}

		file, parseErr := parser.ParseFile(token.NewFileSet(), entry.Name(), nil, parser.ImportsOnly)
		if parseErr != nil {
			t.Fatalf("parse %s: %v", entry.Name(), parseErr)
		}

		for _, spec := range file.Imports {
			path := strings.Trim(spec.Path.Value, `"`)

			for _, forbidden := range []string{"/internal/agentmemory", "/internal/bot/chatstats", "/internal/bot/memcapture", "/internal/session"} {
				if strings.Contains(path, forbidden) {
					t.Fatalf("%s imports durable-state boundary %q", entry.Name(), path)
				}
			}
		}
	}
}

func TestProviderWebSearchRemainsDisabledWithoutTrustedFetch(t *testing.T) {
	t.Parallel()

	botRoot := filepath.Clean("..")

	var enabledAt []string

	err := filepath.WalkDir(botRoot, func(path string, entry fs.DirEntry, walkErr error) error {
		if walkErr != nil {
			return fmt.Errorf("walk %s: %w", path, walkErr)
		}

		if entry.IsDir() || !strings.HasSuffix(path, ".go") || strings.HasSuffix(path, "_test.go") {
			return nil
		}

		file, err := parser.ParseFile(token.NewFileSet(), path, nil, 0)
		if err != nil {
			return fmt.Errorf("parse %s: %w", path, err)
		}

		ast.Inspect(file, func(node ast.Node) bool {
			field, ok := node.(*ast.KeyValueExpr)
			if !ok {
				return true
			}

			key, keyOK := field.Key.(*ast.Ident)
			value, valueOK := field.Value.(*ast.Ident)

			if keyOK && valueOK && key.Name == "AllowWebSearch" && value.Name == "true" {
				enabledAt = append(enabledAt, filepath.ToSlash(path))
			}

			return true
		})

		return nil
	})
	if err != nil {
		t.Fatalf("walk bot source: %v", err)
	}

	var leaked []string

	for _, location := range enabledAt {
		if strings.HasSuffix(location, "/websearch/research.go") {
			continue
		}

		leaked = append(leaked, location)
	}

	if len(leaked) != 0 {
		t.Fatalf("AllowWebSearch=true outside the isolated research fetch = %v, want none", leaked)
	}
}
