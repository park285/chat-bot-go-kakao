package lawindex

import (
	"os"
	"path/filepath"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

const (
	testMinistry        = "법무부"
	testLawCrimProc     = "형사소송법"
	testLawLabor        = "근로기준법"
	testLawCivilProc    = "민사소송법"
	testLawCivilExec    = "민사집행법"
	testLawInsurance    = "보험업법"
	testLawHealthIns    = "국민건강보험법"
	testLawPension      = "국민연금법"
	testLawIndustrial   = "산업재해보상보험법"
	testLawDomestic     = "가정폭력범죄의 처벌 등에 관한 특례법"
	testLawComms        = "통신비밀보호법"
	testLawCivilServ    = "국가공무원법"
	testLawMilitary     = "군무원인사법"
	testLawLocalCivServ = "지방공무원법"
)

func TestParseMasterFile(t *testing.T) {
	t.Parallel()

	t.Run("normal: two law groups with docs", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "master.md", "x:master|header\n# 형법\nm:법무부\nd:L|형법|S|2026-03-12|2026-09-13\n# 민법\nm:법무부\nd:L|민법|S|2026-03-12|2026-09-13\n")

		got, err := parseMasterFile(path)
		require.NoError(t, err)
		assert.Equal(t, map[string]DocInfo{
			"형법": {Name: "형법", Ministry: testMinistry},
			"민법": {Name: "민법", Ministry: testMinistry},
		}, got)
	})

	t.Run("first d:L line is used as Name", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "master.md", "x:master|header\n# 형법\nm:법무부\nd:P|형법 시행령|S|2026-03-12|2026-09-13\nd:L|형법|S|2026-03-12|2026-09-13\nd:L|형법 개정안|S|2026-03-12|2026-09-13\n# 민사집행법\nm:법원행정처\nd:K1|민사집행규칙|S|2026-03-12|2026-09-13\nd:L|민사집행법|S|2026-03-12|2026-09-13\n")

		got, err := parseMasterFile(path)
		require.NoError(t, err)
		assert.Equal(t, "형법", got["형법"].Name)
		assert.Equal(t, testLawCivilExec, got[testLawCivilExec].Name)
	})

	t.Run("no d:L line falls back to first d line", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "master.md", "x:master|header\n# 형법\nm:법무부\nd:P|형법 시행령|S|2026-03-12|2026-09-13\nd:K1|형법 시행규칙|S|2026-03-12|2026-09-13\n")

		got, err := parseMasterFile(path)
		require.NoError(t, err)
		assert.Equal(t, DocInfo{Name: "형법 시행령", Ministry: testMinistry}, got["형법"])
	})

	t.Run("empty file returns empty map", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "master.md", "x:master|header\n")

		got, err := parseMasterFile(path)
		require.NoError(t, err)
		assert.Empty(t, got)
	})

	t.Run("missing d fields are skipped gracefully", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "master.md", "x:master|header\n# 형법\nm:법무부\nd:L\nd:|\nd:L|형법|S|2026-03-12|2026-09-13\n")

		got, err := parseMasterFile(path)
		require.NoError(t, err)
		assert.Equal(t, DocInfo{Name: "형법", Ministry: testMinistry}, got["형법"])
	})

	t.Run("duplicate slug last one wins", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "master.md", "x:master|header\n# 형법\nm:법무부\nd:L|형법|S|2026-03-12|2026-09-13\n# 형법\nm:대검찰청\nd:L|형법 최신|S|2026-03-12|2026-09-13\n")

		got, err := parseMasterFile(path)
		require.NoError(t, err)
		assert.Equal(t, DocInfo{Name: "형법 최신", Ministry: "대검찰청"}, got["형법"])
	})
}

func TestParseAliasFile(t *testing.T) {
	t.Parallel()

	t.Run("normal: multiple pipe-delimited terms", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "alias.md", "x:alias|header\n# 형법\nq:형법|형법전|형법 시행령\n")

		got, err := parseAliasFile(path)
		require.NoError(t, err)
		assert.Equal(t, []string{"형법"}, got["형법"])
		assert.Equal(t, []string{"형법"}, got["형법전"])
		assert.Equal(t, []string{"형법"}, got["형법 시행령"])
	})

	t.Run("slug with single term", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "alias.md", "x:alias|header\n# 민법\nq:민법\n")

		got, err := parseAliasFile(path)
		require.NoError(t, err)
		assert.Equal(t, map[string][]string{"민법": {"민법"}}, got)
	})

	t.Run("empty terms are skipped", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "alias.md", "x:alias|header\n# 형법\nq:형법|| |형법 시행령|\n")

		got, err := parseAliasFile(path)
		require.NoError(t, err)
		assert.Len(t, got, 2)
		assert.Equal(t, []string{"형법"}, got["형법"])
		assert.Equal(t, []string{"형법"}, got["형법 시행령"])
	})

	t.Run("empty file returns empty map", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "alias.md", "x:alias|header\n")

		got, err := parseAliasFile(path)
		require.NoError(t, err)
		assert.Empty(t, got)
	})

	t.Run("slug without q line is not included", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "alias.md", "x:alias|header\n# 형법\n# 민법\nq:민법\n")

		got, err := parseAliasFile(path)
		require.NoError(t, err)
		assert.NotContains(t, got, "형법")
		assert.Equal(t, []string{"민법"}, got["민법"])
	})
}

func TestParseRouteFile(t *testing.T) {
	t.Parallel()

	t.Run("normal route block maps signals to q slugs", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "route.md", "x:route|header\nt:형사\ni:설명\n# 일반 형사\ns:고소|사기\nq:형법|형사소송법\nr:형법|형사소송법\n")

		got, err := parseRouteFile(path)
		require.NoError(t, err)
		assert.Equal(t, map[string][]string{
			"고소": {"형법", testLawCrimProc},
			"사기": {"형법", testLawCrimProc},
		}, got)
	})

	t.Run("multiple route blocks in one file", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "route.md", "x:route|header\n# 일반 형사\ns:사기\nq:형법|형사소송법\n# 노동\ns:해고\nq:근로기준법|노동위원회법\n")

		got, err := parseRouteFile(path)
		require.NoError(t, err)
		assert.Equal(t, []string{"형법", testLawCrimProc}, got["사기"])
		assert.Equal(t, []string{testLawLabor, "노동위원회법"}, got["해고"])
	})

	t.Run("s without following q is ignored", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "route.md", "x:route|header\n# 일반 형사\ns:사기|고소\n# 다른 블록\nq:민법\n")

		got, err := parseRouteFile(path)
		require.NoError(t, err)
		assert.Empty(t, got)
	})

	t.Run("empty file returns empty map", func(t *testing.T) {
		t.Parallel()

		path := writeTestFile(t, "route.md", "x:route|header\n")

		got, err := parseRouteFile(path)
		require.NoError(t, err)
		assert.Empty(t, got)
	})
}

func TestLoadIndex(t *testing.T) {
	t.Parallel()

	t.Run("valid dir with all files", func(t *testing.T) {
		t.Parallel()

		dir := t.TempDir()
		writeFileInDir(t, dir, "01_MASTER_TEST.md", "x:master|header\n# 형법\nm:법무부\nd:L|형법|S|2026-03-12|2026-09-13\n")
		writeFileInDir(t, dir, "02_ALIAS_TEST.md", "x:alias|header\n# 형법\nq:형법|형법전\n")
		writeFileInDir(t, dir, "03_ROUTE_TEST.md", "x:route|header\n# 일반 형사\ns:사기\nq:형법\n")

		idx, err := LoadIndex(dir)
		require.NoError(t, err)
		assert.Equal(t, "형법", idx.Master["형법"].Name)
		assert.Equal(t, []string{"형법"}, idx.Aliases["형법전"])
		assert.Equal(t, []string{"형법"}, idx.Signals["사기"])
	})

	t.Run("missing master file returns error", func(t *testing.T) {
		t.Parallel()

		dir := t.TempDir()
		writeFileInDir(t, dir, "02_ALIAS_TEST.md", "x:alias|header\n")

		idx, err := LoadIndex(dir)
		require.Error(t, err)
		assert.Nil(t, idx)
	})

	t.Run("missing alias file succeeds with empty aliases", func(t *testing.T) {
		t.Parallel()

		dir := t.TempDir()
		writeFileInDir(t, dir, "01_MASTER_TEST.md", "x:master|header\n# 형법\nm:법무부\nd:L|형법|S|2026-03-12|2026-09-13\n")
		writeFileInDir(t, dir, "03_ROUTE_TEST.md", "x:route|header\n# 일반 형사\ns:사기\nq:형법\n")

		idx, err := LoadIndex(dir)
		require.NoError(t, err)
		assert.Empty(t, idx.Aliases)
		assert.Equal(t, []string{"형법"}, idx.Signals["사기"])
	})

	t.Run("missing route files succeeds with empty signals", func(t *testing.T) {
		t.Parallel()

		dir := t.TempDir()
		writeFileInDir(t, dir, "01_MASTER_TEST.md", "x:master|header\n# 형법\nm:법무부\nd:L|형법|S|2026-03-12|2026-09-13\n")
		writeFileInDir(t, dir, "02_ALIAS_TEST.md", "x:alias|header\n# 형법\nq:형법\n")

		idx, err := LoadIndex(dir)
		require.NoError(t, err)
		assert.Equal(t, []string{"형법"}, idx.Aliases["형법"])
		assert.Empty(t, idx.Signals)
	})

	t.Run("empty dir returns error", func(t *testing.T) {
		t.Parallel()

		idx, err := LoadIndex(t.TempDir())
		require.Error(t, err)
		assert.Nil(t, idx)
	})
}

func writeTestFile(t *testing.T, name, content string) string {
	t.Helper()

	dir := t.TempDir()
	path := filepath.Join(dir, name)
	require.NoError(t, os.WriteFile(path, []byte(content), 0o600))

	return path
}

func writeFileInDir(t *testing.T, dir, name, content string) string {
	t.Helper()

	path := filepath.Join(dir, name)
	require.NoError(t, os.WriteFile(path, []byte(content), 0o600))

	return path
}
