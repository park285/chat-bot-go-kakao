package privacylog

import (
	"go/ast"
	"go/parser"
	"go/token"
	"io/fs"
	"os"
	"path/filepath"
	"runtime"
	"strconv"
	"strings"
	"testing"
)

const bannedNicknameReason = "Kakao 닉네임은 어떤 key로도 로그에 실을 수 없다"

// slogMessageFuncs는 첫 인자가 attr key가 아니라 이벤트 메시지인 slog 함수다. 나머지 slog 함수는
// 전부 attr 생성자로 간주한다. 생성자를 allow-list로 열거하면 slog.With처럼 key/value를 직접 받는
// 경로가 게이트를 그대로 빠져나간다.
var slogMessageFuncs = map[string]bool{
	"Debug":        true,
	"Info":         true,
	"Warn":         true,
	"Error":        true,
	"DebugContext": true,
	"InfoContext":  true,
	"WarnContext":  true,
	"ErrorContext": true,
}

var bannedLogAttrKeys = map[string]string{
	"target_user_id":        "canonical user_id로 rename해 shared-go 중앙 마스킹에 위임하라",
	"target_nickname":       bannedNicknameReason,
	"nickname":              bannedNicknameReason,
	"display_name":          bannedNicknameReason,
	"previous_display_name": bannedNicknameReason,
	"current_display_name":  bannedNicknameReason,
	"sender_name":           bannedNicknameReason,
	"room_link_id":          "같은 레코드의 room을 복원하는 비-canonical 방 식별자다",
	"observed_thread_id":    "같은 레코드의 thread_id를 복원하는 비-canonical 스레드 식별자다",
	"key":                   "합성 lock/index key는 마스킹된 식별자를 복원한다. privacylog.Ref로 해시하라",
	"query":                 "사용자 입력 질의는 로그에 실을 수 없다",
	"prompt":                "사용자 입력 본문은 로그에 실을 수 없다",
	"question":              "사용자 입력 본문은 로그에 실을 수 없다",
	"answer":                "생성 응답 본문은 로그에 실을 수 없다",
	"message_text":          "메시지 본문은 로그에 실을 수 없다",
}

var pathScopedBannedLogAttrKeys = []struct {
	prefix string
	keys   map[string]string
}{
	{
		prefix: "internal/session",
		keys: map[string]string{
			"sid":        "unmanaged 경로에서 <roomID>:<threadID>:<userID> 합성값이다. privacylog.Ref로 해시하라",
			"session_id": "unmanaged 경로에서 <roomID>:<threadID>:<userID> 합성값이다. privacylog.Ref로 해시하라",
		},
	},
}

var skippedScanDirs = map[string]bool{
	".git":         true,
	".worktrees":   true,
	".tmp":         true,
	"artifacts":    true,
	"bin":          true,
	"logs":         true,
	"node_modules": true,
	"vendor":       true,
}

type logAttrViolation struct {
	path string
	line int
	key  string
	why  string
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

func bannedLogAttrReason(rel, key string) (string, bool) {
	if why, ok := bannedLogAttrKeys[key]; ok {
		return why, true
	}

	for _, scoped := range pathScopedBannedLogAttrKeys {
		if !strings.HasPrefix(rel, scoped.prefix) {
			continue
		}

		if why, ok := scoped.keys[key]; ok {
			return why, true
		}
	}

	return "", false
}

func slogAttrKeyLiteral(node ast.Node) (string, token.Pos, bool) {
	call, ok := node.(*ast.CallExpr)
	if !ok || len(call.Args) == 0 {
		return "", token.NoPos, false
	}

	selector, ok := call.Fun.(*ast.SelectorExpr)
	if !ok || slogMessageFuncs[selector.Sel.Name] {
		return "", token.NoPos, false
	}

	pkg, ok := selector.X.(*ast.Ident)
	if !ok || pkg.Name != "slog" {
		return "", token.NoPos, false
	}

	literal, ok := call.Args[0].(*ast.BasicLit)
	if !ok || literal.Kind != token.STRING {
		return "", token.NoPos, false
	}

	key, err := strconv.Unquote(literal.Value)
	if err != nil {
		return "", token.NoPos, false
	}

	return key, literal.Pos(), true
}

func scanSourceForBannedLogAttrKeys(t *testing.T, rel, source string) []logAttrViolation {
	t.Helper()

	fset := token.NewFileSet()

	parsed, err := parser.ParseFile(fset, rel, source, parser.SkipObjectResolution)
	if err != nil {
		t.Fatalf("ParseFile(%s) error = %v", rel, err)
	}

	violations := make([]logAttrViolation, 0)

	ast.Inspect(parsed, func(node ast.Node) bool {
		key, pos, ok := slogAttrKeyLiteral(node)
		if !ok {
			return true
		}

		why, banned := bannedLogAttrReason(rel, key)
		if !banned {
			return true
		}

		violations = append(violations, logAttrViolation{
			path: rel,
			line: fset.Position(pos).Line,
			key:  key,
			why:  why,
		})

		return true
	})

	return violations
}

func collectScannableGoFiles(t *testing.T, fsys fs.FS) []string {
	t.Helper()

	paths := make([]string, 0)

	err := fs.WalkDir(fsys, ".", func(path string, entry fs.DirEntry, err error) error {
		if err != nil {
			return err
		}

		if entry.IsDir() {
			if skippedScanDirs[entry.Name()] {
				return fs.SkipDir
			}

			return nil
		}

		name := entry.Name()
		if !strings.HasSuffix(name, ".go") || strings.HasSuffix(name, "_test.go") {
			return nil
		}

		paths = append(paths, path)

		return nil
	})
	if err != nil {
		t.Fatalf("WalkDir() error = %v", err)
	}

	return paths
}

func TestProductionSourcesUseNoBannedLogAttrKeys(t *testing.T) {
	t.Parallel()

	root := moduleRoot(t)
	fsys := os.DirFS(root)

	paths := collectScannableGoFiles(t, fsys)
	if len(paths) < 100 {
		t.Fatalf("scanned %d Go files under %s; the walk is too narrow to be meaningful", len(paths), root)
	}

	for _, path := range paths {
		source, err := fs.ReadFile(fsys, path)
		if err != nil {
			t.Fatalf("ReadFile(%s) error = %v", path, err)
		}

		for _, violation := range scanSourceForBannedLogAttrKeys(t, path, string(source)) {
			t.Errorf("%s:%d: banned log attr key %q: %s", violation.path, violation.line, violation.key, violation.why)
		}
	}
}

const bannedKeyGateFixture = `package fixture

import "log/slog"

func emit(logger *slog.Logger, userID, roomID, sid string) {
	logger.Warn("event",
		slog.String("target_user_id", userID),
		slog.String("room", roomID),
		slog.String("sid", sid),
	)

	slog.With("nickname", userID).Warn("query")
}
`

func TestBannedLogAttrKeyGateDetectsGlobalScopedAndWithKeys(t *testing.T) {
	t.Parallel()

	outside := scanSourceForBannedLogAttrKeys(t, "internal/bot/fixture.go", bannedKeyGateFixture)
	if len(outside) != 2 {
		t.Fatalf("outside internal/session violations = %#v, want the target_user_id and slog.With nickname findings", outside)
	}

	if outside[0].key != "target_user_id" || outside[1].key != "nickname" {
		t.Fatalf("outside internal/session keys = %q/%q, want target_user_id/nickname", outside[0].key, outside[1].key)
	}

	inside := scanSourceForBannedLogAttrKeys(t, "internal/session/fixture.go", bannedKeyGateFixture)
	if len(inside) != 3 {
		t.Fatalf("inside internal/session violations = %#v, want the two global findings plus the path-scoped sid finding", inside)
	}

	if inside[1].key != "sid" {
		t.Fatalf("inside internal/session second key = %q, want the path-scoped sid finding", inside[1].key)
	}
}
