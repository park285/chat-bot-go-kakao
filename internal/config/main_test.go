package config

import (
	"fmt"
	"go/ast"
	"go/parser"
	"go/token"
	"go/types"
	"io/fs"
	"os"
	"path/filepath"
	"runtime"
	"strconv"
	"strings"
	"testing"
)

// 개발자 셸에 이 키들이 export되어 있으면 fail-closed 로더가 모든 테스트에서 기동 오류를
// 내고, 실패 메시지가 timeout 계약 회귀나 권한 문자열 오탐처럼 보여 원인을 가린다.
func failClosedEnvKeys() []struct {
	key            string
	inlineRejected bool
	helperResolved bool
} {
	return []struct {
		key            string
		inlineRejected bool
		helperResolved bool
	}{
		{key: "ADMIN_TOKEN", inlineRejected: true, helperResolved: true},
		{key: "CHATBOTGO_METRICS_AUTH_TOKEN", inlineRejected: true, helperResolved: true},
		{key: "VALKEY_URL", helperResolved: true},
		{key: "DATABASE_URL", helperResolved: true},
		{key: "DATABASE_MIGRATION_URL", helperResolved: true},
		{key: "CLIPROXY_API_KEY", helperResolved: true},
		{key: "WEB_SEARCH_ANTHROPIC_API_KEY", helperResolved: true},
		{key: "TOSSINVEST_CLIENT_ID", helperResolved: true},
		{key: "TOSSINVEST_CLIENT_SECRET", helperResolved: true},
		{key: "IRIS_WEBHOOK_TOKEN", helperResolved: true},
		{key: "IRIS_BOT_TOKEN", helperResolved: true},
		{key: envAdminUserIDs, helperResolved: true},
		{key: envAdminUserRoles, helperResolved: true},
		{key: envAdminRoomIDs, helperResolved: true},
		{key: envBannedUserIDs, helperResolved: true},
		{key: envBannedRoomIDs, helperResolved: true},
		{key: envDesignatedUserNames, helperResolved: true},
		{key: envNicknameHistoryDisplayLimits, helperResolved: true},
		{key: "IMAGE_QUOTA_EXEMPT_ROOM_IDS", helperResolved: true},
		{key: "IMAGE_QUOTA_EXEMPT_USER_IDS", helperResolved: true},
		{key: "CHATBOTGO_HTTP_TRANSPORTS", helperResolved: true},
		{key: "MENTION_INBOX_DISABLED_ROOM_IDS", helperResolved: true},
		{key: "MENTION_INBOX_DISABLED_USER_IDS", helperResolved: true},
	}
}

func ambientEnvKeysClearedForTests() []string {
	specs := failClosedEnvKeys()
	keys := make([]string, 0, 2*len(specs))

	for _, spec := range specs {
		keys = append(keys, spec.key+"_FILE")

		if spec.inlineRejected {
			keys = append(keys, spec.key)
		}
	}

	return keys
}

func moduleRoot(t *testing.T) string {
	t.Helper()

	_, file, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("runtime.Caller(0) failed")
	}

	dir := filepath.Dir(file)

	for {
		if _, err := os.Stat(filepath.Join(dir, "go.mod")); err == nil {
			return dir
		}

		parent := filepath.Dir(dir)
		if parent == dir {
			t.Fatalf("go.mod not found above %s", file)
		}

		dir = parent
	}
}

func productionGoSources(t *testing.T) map[string]string {
	t.Helper()

	root := moduleRoot(t)
	fsys := os.DirFS(root)
	sources := make(map[string]string)

	err := fs.WalkDir(fsys, ".", func(path string, entry fs.DirEntry, err error) error {
		if err != nil {
			return err
		}

		if entry.IsDir() {
			if entry.Name() == ".git" || entry.Name() == "vendor" {
				return fs.SkipDir
			}

			return nil
		}

		name := entry.Name()
		if !strings.HasSuffix(name, ".go") || strings.HasSuffix(name, "_test.go") {
			return nil
		}

		source, err := fs.ReadFile(fsys, path)
		if err != nil {
			return fmt.Errorf("read %s: %w", path, err)
		}

		sources[path] = string(source)

		return nil
	})
	if err != nil {
		t.Fatalf("WalkDir(%s): %v", root, err)
	}

	if len(sources) < 100 {
		t.Fatalf("scanned %d Go files under %s; the walk is too narrow to be meaningful", len(sources), root)
	}

	return sources
}

const envutilImportPath = "github.com/park285/shared-go/v2/pkg/envutil"

var failClosedEnvWrapperFuncs = map[string]bool{
	"secretFileOnly":                true,
	"listOrSecretFile":              true,
	"orderedMapEntriesOrSecretFile": true,
}

func isFailClosedEnvWrapperDecl(decl ast.Decl) bool {
	fn, isFunc := decl.(*ast.FuncDecl)

	return isFunc && failClosedEnvWrapperFuncs[fn.Name.Name]
}

type failClosedEnvCall struct {
	path   string
	line   int
	callee string
	key    string
	arg    string
}

func failClosedEnvCallee(call *ast.CallExpr, envutilNames map[string]bool) (string, bool) {
	switch fun := call.Fun.(type) {
	case *ast.Ident:
		return fun.Name, failClosedEnvWrapperFuncs[fun.Name]
	case *ast.SelectorExpr:
		pkg, isIdent := fun.X.(*ast.Ident)
		if !isIdent || !envutilNames[pkg.Name] {
			return "", false
		}

		switch fun.Sel.Name {
		case "List", "Map", "StringOrSecretFile":
			return "envutil." + fun.Sel.Name, true
		default:
			return "", false
		}
	default:
		return "", false
	}
}

func sameFileStringConstants(file *ast.File) map[string]string {
	consts := make(map[string]string)

	ast.Inspect(file, func(node ast.Node) bool {
		spec, ok := node.(*ast.ValueSpec)
		if !ok {
			return true
		}

		for i, name := range spec.Names {
			if i >= len(spec.Values) {
				continue
			}

			literal, ok := spec.Values[i].(*ast.BasicLit)
			if !ok || literal.Kind != token.STRING {
				continue
			}

			if value, err := strconv.Unquote(literal.Value); err == nil {
				consts[name.Name] = value
			}
		}

		return true
	})

	return consts
}

func envutilImportNames(file *ast.File) map[string]bool {
	names := make(map[string]bool)

	for _, spec := range file.Imports {
		path, err := strconv.Unquote(spec.Path.Value)
		if err != nil || path != envutilImportPath {
			continue
		}

		if spec.Name != nil {
			names[spec.Name.Name] = true

			continue
		}

		name := path
		if _, suffix, found := strings.CutLast(path, "/"); found {
			name = suffix
		}

		names[name] = true
	}

	return names
}

func collectFailClosedEnvCalls(t *testing.T) []failClosedEnvCall {
	t.Helper()

	calls := make([]failClosedEnvCall, 0)

	for path, source := range productionGoSources(t) {
		fset := token.NewFileSet()

		file, err := parser.ParseFile(fset, path, source, parser.SkipObjectResolution)
		if err != nil {
			t.Fatalf("ParseFile(%s): %v", path, err)
		}

		consts := sameFileStringConstants(file)
		envutilNames := envutilImportNames(file)

		for _, decl := range file.Decls {
			if isFailClosedEnvWrapperDecl(decl) {
				continue
			}

			ast.Inspect(decl, func(node ast.Node) bool {
				call, ok := node.(*ast.CallExpr)
				if !ok || len(call.Args) == 0 {
					return true
				}

				callee, matched := failClosedEnvCallee(call, envutilNames)
				if !matched {
					return true
				}

				calls = append(calls, resolveFailClosedEnvCall(path, fset.Position(call.Args[0].Pos()).Line, callee, call.Args[0], consts))

				return true
			})
		}
	}

	return calls
}

func resolveFailClosedEnvCall(path string, line int, callee string, keyExpr ast.Expr, consts map[string]string) failClosedEnvCall {
	resolved := failClosedEnvCall{path: path, line: line, callee: callee, arg: types.ExprString(keyExpr)}

	if literal, ok := keyExpr.(*ast.BasicLit); ok && literal.Kind == token.STRING {
		if value, err := strconv.Unquote(literal.Value); err == nil {
			resolved.key = value
		}

		return resolved
	}

	if ident, ok := keyExpr.(*ast.Ident); ok {
		resolved.key = consts[ident.Name]
	}

	return resolved
}

func TestAmbientEnvClearListCoversEveryHelperResolvedFailClosedKey(t *testing.T) {
	t.Parallel()

	cleared := make(map[string]bool)

	for _, key := range ambientEnvKeysClearedForTests() {
		cleared[key] = true
	}

	calls := collectFailClosedEnvCalls(t)
	if len(calls) < 10 {
		t.Fatalf("scanned %d fail-closed env callsites; the scan is too narrow to be meaningful", len(calls))
	}

	for _, call := range calls {
		if call.key == "" {
			t.Errorf("%s:%d: %s(%s) takes its env key from an expression this gate cannot resolve to a string literal or same-file constant, so it cannot enforce that the key is cleared", call.path, call.line, call.callee, call.arg)

			continue
		}

		if !cleared[call.key+"_FILE"] {
			t.Errorf("%s:%d: %s(%q) is fail-closed but %s_FILE is missing from ambientEnvKeysClearedForTests", call.path, call.line, call.callee, call.key, call.key)
		}

		if call.callee == "secretFileOnly" && !cleared[call.key] {
			t.Errorf("%s:%d: secretFileOnly(%q) rejects inline values but %s is missing from ambientEnvKeysClearedForTests", call.path, call.line, call.key, call.key)
		}
	}
}

func TestMain(m *testing.M) {
	keys := ambientEnvKeysClearedForTests()

	for _, key := range keys {
		if err := os.Unsetenv(key); err != nil {
			fmt.Fprintf(os.Stderr, "unset ambient %s: %v\n", key, err)
			os.Exit(1)
		}
	}

	os.Exit(m.Run())
}
