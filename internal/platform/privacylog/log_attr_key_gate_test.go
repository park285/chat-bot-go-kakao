package privacylog

import (
	"fmt"
	"go/parser"
	"go/token"
	"io/fs"
	"os"
	"path/filepath"
	"runtime"
	"slices"
	"strconv"
	"strings"
	"testing"
)

// 이 게이트가 잡지 못하는 형태(리뷰에서 재확인되면 여기에 추가하라):
//   - 런타임에 조합되는 key(fmt.Sprintf, 변수 연결). 정적으로 값이 없어 unresolved로 남는다.
//   - 금지 key가 아닌 이름으로 나가는 식별자. bannedLogAttrKeys에 이름을 추가해야 잡힌다.
const (
	bannedNicknameReason = "Kakao 닉네임은 어떤 key로도 로그에 실을 수 없다"

	bannedKeyNickname    = "nickname"
	bannedKeyMessageText = "message_text"
)

var bannedLogAttrKeys = map[string]string{
	"target_user_id":        "canonical user_id로 rename해 shared-go 중앙 마스킹에 위임하라",
	"target_nickname":       bannedNicknameReason,
	bannedKeyNickname:       bannedNicknameReason,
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
	bannedKeyMessageText:    "메시지 본문은 로그에 실을 수 없다",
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

// rel은 io/fs 경로라 항상 "/" 구분자다. 구분자를 요구하지 않으면 장차 internal/sessionstore
// 같은 형제 디렉터리가 internal/session 스코프에 딸려 들어간다.
func matchesPathScope(rel, prefix string) bool {
	return rel == prefix || strings.HasPrefix(rel, prefix+"/")
}

func bannedLogAttrReason(rel, key string) (string, bool) {
	if why, ok := bannedLogAttrKeys[key]; ok {
		return why, true
	}

	for _, scoped := range pathScopedBannedLogAttrKeys {
		if !matchesPathScope(rel, scoped.prefix) {
			continue
		}

		if why, ok := scoped.keys[key]; ok {
			return why, true
		}
	}

	return "", false
}

type unresolvedKeySite struct {
	line   int
	ident  string
	spread bool
}

type attrKeyKindSite struct {
	path string
	line int
	key  string
	kind string
}

type scannedSource struct {
	rel        string
	violations []logAttrViolation
	unresolved []unresolvedKeySite
	kinds      []attrKeyKindSite
}

func scanSource(t *testing.T, rel, source string) scannedSource {
	t.Helper()

	fset := token.NewFileSet()

	parsed, err := parser.ParseFile(fset, rel, source, parser.SkipObjectResolution)
	if err != nil {
		t.Fatalf("ParseFile(%s) error = %v", rel, err)
	}

	sink := collectAttrKeys(rel, parsed)
	scanned := scannedSource{rel: rel}

	for _, key := range sink.keys {
		line := fset.Position(key.pos).Line

		scanned.kinds = append(scanned.kinds, attrKeyKindSite{path: rel, line: line, key: key.key, kind: key.kind})

		why, banned := bannedLogAttrReason(rel, key.key)
		if !banned {
			continue
		}

		scanned.violations = append(scanned.violations, logAttrViolation{path: rel, line: line, key: key.key, why: why})
	}

	for _, unresolved := range sink.unresolved {
		scanned.unresolved = append(scanned.unresolved, unresolvedKeySite{
			line:   fset.Position(unresolved.pos).Line,
			ident:  unresolved.ident,
			spread: unresolved.spread,
		})
	}

	return scanned
}

// 호출자가 이미 해시한 값을 파라미터·구조체 필드·지역 헬퍼로 받는 자리는 값 표현식만으로
// 판정할 수 없다. 파일과 key를 못박아 그 예외가 조용히 늘어나지 않게 한다.
var preHashedRefAttrValueAllowList = map[string]map[string]bool{}

// key 이름만 보는 게이트는 sid_ref의 값이 privacylog.Ref(sid)에서 raw sid로 바뀌어도
// 통과한다. *_ref는 "해시된 값"이라는 계약이므로 값 표현식까지 확인해야 회귀가 잡힌다.
func scanSourceForUnhashedRefAttrs(t *testing.T, rel, source string) []logAttrViolation {
	t.Helper()

	fset := token.NewFileSet()

	parsed, err := parser.ParseFile(fset, rel, source, parser.SkipObjectResolution)
	if err != nil {
		t.Fatalf("ParseFile(%s) error = %v", rel, err)
	}

	violations := make([]logAttrViolation, 0)

	for _, key := range collectAttrKeys(rel, parsed).keys {
		if !strings.HasSuffix(key.key, "_ref") || key.hashed || preHashedRefAttrValueAllowList[rel][key.key] {
			continue
		}

		violations = append(violations, logAttrViolation{
			path: rel,
			line: fset.Position(key.pos).Line,
			key:  key.key,
			why:  "*_ref attr의 값은 privacylog.Ref로 해시해야 한다",
		})
	}

	return violations
}

func TestProductionSourcesHashEveryRefSuffixedAttrValue(t *testing.T) {
	t.Parallel()

	root := moduleRoot(t)
	fsys := os.DirFS(root)

	for _, path := range collectScannableGoFiles(t, fsys) {
		source, err := fs.ReadFile(fsys, path)
		if err != nil {
			t.Fatalf("ReadFile(%s) error = %v", path, err)
		}

		for _, violation := range scanSourceForUnhashedRefAttrs(t, path, string(source)) {
			t.Errorf("%s:%d: %q value is not privacylog.Ref(...): %s; when the caller already hashed it, record the file and key in preHashedRefAttrValueAllowList", violation.path, violation.line, violation.key, violation.why)
		}
	}
}

func scanSourceForBannedLogAttrKeys(t *testing.T, rel, source string) []logAttrViolation {
	t.Helper()

	return scanSource(t, rel, source).violations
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

func scanProductionSources(t *testing.T, visit func(scannedSource)) {
	t.Helper()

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

		visit(scanSource(t, path, string(source)))
	}
}

func TestProductionSourcesUseNoBannedLogAttrKeys(t *testing.T) {
	t.Parallel()

	scanProductionSources(t, func(scanned scannedSource) {
		for _, violation := range scanned.violations {
			t.Errorf("%s:%d: banned log attr key %q: %s", violation.path, violation.line, violation.key, violation.why)
		}
	})
}

// JSON 로그 수집기는 한 key를 한 타입으로 매핑하고 어긋난 document를 버린다. 같은 key가
// 두 slog 생성자로 나가면 그 key를 실은 레코드 일부가 조용히 사라진다.
func TestProductionSourcesEmitOneValueTypePerLogAttrKey(t *testing.T) {
	t.Parallel()

	sites := make(map[string]map[string][]string)

	scanProductionSources(t, func(scanned scannedSource) {
		for _, site := range scanned.kinds {
			if site.kind == "" || site.kind == "Any" {
				continue
			}

			if sites[site.key] == nil {
				sites[site.key] = make(map[string][]string)
			}

			sites[site.key][site.kind] = append(sites[site.key][site.kind], site.path+":"+strconv.Itoa(site.line))
		}
	})

	conflicting := make([]string, 0)

	for key, byKind := range sites {
		if len(byKind) > 1 {
			conflicting = append(conflicting, key)
		}
	}

	slices.Sort(conflicting)

	for _, key := range conflicting {
		byKind := sites[key]

		t.Errorf("log attr key %q is emitted as %s; one key must carry one JSON value type. slog.Any and loose key/value arguments carry no static type and are excluded from this comparison", key, formatAttrKindSites(byKind))
	}
}

func formatAttrKindSites(byKind map[string][]string) string {
	parts := make([]string, 0, len(byKind))

	for kind, where := range byKind {
		slices.Sort(where)

		parts = append(parts, fmt.Sprintf("slog.%s at %s", kind, strings.Join(where, ", ")))
	}

	slices.Sort(parts)

	return strings.Join(parts, "; ")
}
