package bot

import (
	"go/ast"
	"go/parser"
	"go/token"
	"path/filepath"
	"runtime"
	"strconv"
	"strings"
	"testing"
)

func TestExecutionPartitionConsumersUseCanonicalResolver(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name         string
		path         string
		requiredCall string
	}{
		{name: "paid work resolves canonical partition", path: "paid_work.go", requiredCall: "ResolveExecutionPartition"},
		{name: "paid work consumes propagated partition", path: "paid_work.go", requiredCall: "executionPartitionFromContext"},
		{name: "webhook ordering resolves canonical partition", path: "webhook_ordering.go", requiredCall: "ResolveExecutionPartition"},
		{name: "iris handler resolves webhook partition", path: "iris_handler.go", requiredCall: "ResolveWebhookExecutionPartition"},
		{name: "iris handler propagates typed partition", path: "iris_handler.go", requiredCall: "withExecutionPartition"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			file := parseExecutionPartitionConsumer(t, test.path)
			foundRequiredCall := false

			ast.Inspect(file, func(node ast.Node) bool {
				switch typed := node.(type) {
				case *ast.CallExpr:
					if identifier, ok := typed.Fun.(*ast.Ident); ok && identifier.Name == test.requiredCall {
						foundRequiredCall = true
					}
				case *ast.BasicLit:
					if typed.Kind != token.STRING {
						return true
					}

					value, err := strconv.Unquote(typed.Value)
					if err != nil {
						t.Fatalf("unquote %s string literal %q: %v", test.path, typed.Value, err)
					}

					if containsExecutionPartitionSeparator(value) {
						t.Fatalf("%s assembles an execution partition using a raw separator literal", test.path)
					}
				}

				return true
			})

			if !foundRequiredCall {
				t.Fatalf("%s does not call canonical %s", test.path, test.requiredCall)
			}
		})
	}
}

func parseExecutionPartitionConsumer(t *testing.T, filename string) *ast.File {
	t.Helper()

	_, currentFile, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("runtime.Caller() failed")
	}

	path := filepath.Join(filepath.Dir(currentFile), filename)

	file, err := parser.ParseFile(token.NewFileSet(), path, nil, parser.SkipObjectResolution)
	if err != nil {
		t.Fatalf("parse %s: %v", path, err)
	}

	return file
}

func containsExecutionPartitionSeparator(value string) bool {
	return strings.Contains(value, executionPartitionSeparator)
}
