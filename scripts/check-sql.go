//go:build ignore

package main

import (
	"errors"
	"flag"
	"fmt"
	"go/ast"
	"go/parser"
	"go/token"
	"io/fs"
	"os"
	"regexp"
	"slices"
	"strconv"
	"strings"
)

var (
	sqlWord       = regexp.MustCompile(`--[^\n]*|/\*|'|"|\$(?:[A-Za-z_][A-Za-z_0-9]*)?\$|[A-Za-z_][A-Za-z_0-9$]*|[.;(),]`)
	commentEdge   = regexp.MustCompile(`/\*|\*/`)
	migrationName = regexp.MustCompile(`^(\d{4})_.+\.sql$`)

	ddlOperatorKeywords = []string{"create", "alter", "drop", "truncate", "grant", "revoke", "comment", "do"}
	skippedDirs         = []string{
		"artifacts", "dist", "build", "node_modules", "target", "vendor", "docs", "fixtures", "testdata", "dbtest",
	}
)

type sqlToken struct {
	text   string
	line   int
	quoted bool
}

func blockCommentEnd(source string, end, line int) (int, error) {
	for depth := 1; depth > 0; {
		edge := commentEdge.FindStringIndex(source[end:])
		if edge == nil {
			return 0, fmt.Errorf("unterminated SQL comment at line %d", line)
		}

		if source[end+edge[0]:end+edge[1]] == "/*" {
			depth++
		} else {
			depth--
		}

		end += edge[1]
	}

	return end, nil
}

func quotedToken(source string, start, line int) (sqlToken, int, error) {
	quote := source[start]
	escaped := quote == '\'' && start > 0 && (source[start-1] == 'E' || source[start-1] == 'e')

	for pos := start + 1; pos < len(source); pos++ {
		switch {
		case escaped && source[pos] == '\\':
			pos++
		case source[pos] != quote:
		case pos+1 < len(source) && source[pos+1] == quote:
			pos++
		default:
			value := ""

			if quote == '"' {
				value = strings.ReplaceAll(source[start+1:pos], `""`, `"`)
			}

			return sqlToken{value, line, true}, pos + 1, nil
		}
	}

	return sqlToken{}, 0, fmt.Errorf("unterminated SQL quote at line %d", line)
}

func lexSQL(source string, line int, bodies bool) ([]sqlToken, error) {
	var tokens []sqlToken

	for pos := 0; pos < len(source); {
		match := sqlWord.FindStringIndex(source[pos:])
		if match == nil {
			break
		}

		start, end := pos+match[0], pos+match[1]

		line += strings.Count(source[pos:start], "\n")

		word := source[start:end]

		switch {
		case strings.HasPrefix(word, "--"):
		case word == "/*":
			var err error

			end, err = blockCommentEnd(source, end, line)
			if err != nil {
				return nil, err
			}
		case word == "'" || word == `"`:
			tok, next, err := quotedToken(source, start, line)
			if err != nil {
				return nil, err
			}

			tokens = append(tokens, tok)
			end = next
		case word[0] == '$':
			closeAt := strings.Index(source[end:], word)
			if closeAt < 0 {
				return nil, fmt.Errorf("unterminated SQL dollar quote at line %d", line)
			}

			if bodies {
				body, err := lexSQL(source[end:end+closeAt], line, true)
				if err != nil {
					return nil, err
				}

				tokens = append(tokens, body...)
			} else {
				tokens = append(tokens, sqlToken{"", line, true})
			}

			end += closeAt + len(word)
		default:
			tokens = append(tokens, sqlToken{strings.ToLower(word), line, false})
		}

		line += strings.Count(source[start:end], "\n")

		pos = end
	}

	return tokens, nil
}

func matches(tokens []sqlToken, at int, words ...string) bool {
	if at+len(words) > len(tokens) {
		return false
	}

	for i, word := range words {
		if tokens[at+i].quoted || tokens[at+i].text != word {
			return false
		}
	}

	return true
}

func tableName(tokens []sqlToken, at int) string {
	if matches(tokens, at, "if", "exists") {
		at += 2
	}

	if matches(tokens, at, "only") {
		at++
	}

	if at >= len(tokens) {
		return ""
	}

	name := tokens[at].text
	if matches(tokens, at+1, ".") && at+2 < len(tokens) {
		if name == "public" {
			return tokens[at+2].text
		}

		return name + "." + tokens[at+2].text
	}

	return name
}

type checker struct {
	problems int
	numbers  map[string]string
}

func (c *checker) report(path string, line int, reason string) {
	fmt.Fprintf(os.Stderr, "%s:%d: %s\n", path, line, reason)

	c.problems++
}

func (c *checker) sql(path, source string, line int, migration, inline bool) {
	if inline && !strings.Contains(strings.ToLower(source), "iris_webhook_inbox") {
		return
	}

	tokens, err := lexSQL(source, line, migration)
	if err != nil {
		c.report(path, line, err.Error())

		return
	}

	if migration {
		c.checkMigration(path, tokens)

		return
	}

	migrator := path == "internal/storage/dbmigrate/queries/migration_step.sql.tpl"

	for i, tok := range tokens {
		if !inline && !migrator && !tok.quoted && (i == 0 || matches(tokens, i-1, ";")) &&
			slices.Contains(ddlOperatorKeywords, tok.text) {
			c.report(path, tok.line, "runtime query contains DDL/operator SQL")
		}

		target := ""

		switch {
		case matches(tokens, i, "update"):
			target = tableName(tokens, i+1)
		case matches(tokens, i, "insert", "into"), matches(tokens, i, "delete", "from"), matches(tokens, i, "merge", "into"):
			target = tableName(tokens, i+2)
		}

		if target == "iris_webhook_inbox" {
			c.report(path, tok.line, "runtime query writes a shared-go pgstore-owned table")
		}
	}
}

func (c *checker) checkMigration(path string, tokens []sqlToken) {
	validated := map[string]bool{}
	table := ""

	for i, tok := range tokens {
		switch {
		case matches(tokens, i, "alter", "table"):
			table = tableName(tokens, i+2)
		case matches(tokens, i, "validate", "constraint"):
			validated[table] = true
		case matches(tokens, i, "set", "not", "null") && (table == "" || !validated[table]):
			c.report(path, tok.line, "SET NOT NULL requires preceding VALIDATE CONSTRAINT on the same table")
		}
	}
}

func appendString(out *strings.Builder, expr ast.Expr) bool {
	switch expr := expr.(type) {
	case *ast.BasicLit:
		if expr.Kind == token.STRING {
			value, err := strconv.Unquote(expr.Value)
			if err == nil {
				out.WriteString(value)

				return true
			}
		}
	case *ast.ParenExpr:
		return appendString(out, expr.X)
	case *ast.BinaryExpr:
		return expr.Op == token.ADD && appendString(out, expr.X) && appendString(out, expr.Y)
	}

	return false
}

func (c *checker) goFile(path string, source []byte) error {
	files := token.NewFileSet()

	file, err := parser.ParseFile(files, path, source, parser.SkipObjectResolution)
	if err != nil {
		return fmt.Errorf("parse Go file: %w", err)
	}

	ast.Inspect(file, func(node ast.Node) bool {
		expr, ok := node.(ast.Expr)
		if !ok {
			return true
		}

		var text strings.Builder

		if !appendString(&text, expr) {
			return true
		}

		c.sql(path, text.String(), files.Position(expr.Pos()).Line, false, true)

		return false
	})

	return nil
}

func (c *checker) checkMigrationName(path, filename string) {
	name := migrationName.FindStringSubmatch(filename)
	if name == nil {
		c.report(path, 1, "migration filename must match NNNN_*.sql")
	} else if previous, exists := c.numbers[name[1]]; exists {
		c.report(path, 1, "duplicate migration number: "+previous)
	} else {
		c.numbers[name[1]] = path
	}
}

func (c *checker) scan(root string) (result error) {
	dir, err := os.OpenRoot(root)
	if err != nil {
		return fmt.Errorf("open SQL scan root: %w", err)
	}

	defer func() { result = errors.Join(result, dir.Close()) }()

	files := dir.FS()

	err = fs.WalkDir(files, ".", func(rel string, entry fs.DirEntry, err error) error {
		if err != nil {
			return err
		}

		if entry.IsDir() {
			if rel != "." && (strings.HasPrefix(entry.Name(), ".") || slices.Contains(skippedDirs, entry.Name())) {
				return fs.SkipDir
			}

			return nil
		}

		return c.scanFile(files, rel, entry)
	})
	if err != nil {
		return fmt.Errorf("scan SQL files: %w", err)
	}

	return nil
}

func (c *checker) scanFile(files fs.FS, rel string, entry fs.DirEntry) error {
	goFile := strings.HasSuffix(rel, ".go") && !strings.HasSuffix(rel, "_test.go")
	sqlFile := strings.HasSuffix(rel, ".sql") || strings.HasSuffix(rel, ".sql.tpl")

	if (!goFile && !sqlFile) || strings.HasPrefix(rel, "scripts/init-db/") || strings.HasPrefix(rel, "scripts/db/maintenance/") {
		return nil
	}

	if entry.Type()&os.ModeSymlink != 0 {
		return fmt.Errorf("SQL/source file must not be a symlink: %s", rel)
	}

	source, err := fs.ReadFile(files, rel)
	if err != nil {
		return fmt.Errorf("read SQL scan input: %w", err)
	}

	if goFile {
		return c.goFile(rel, source)
	}

	migration := strings.HasPrefix(rel, "scripts/migrations/") || strings.HasPrefix(rel, "internal/storage/statedb/migrations/")
	if migration {
		c.checkMigrationName(rel, entry.Name())
	}

	c.sql(rel, string(source), 1, migration, false)

	return nil
}

func main() {
	root := flag.String("root", ".", "검사할 저장소 루트")

	flag.Parse()

	c := checker{numbers: map[string]string{}}
	if err := c.scan(*root); err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}

	if c.problems != 0 {
		os.Exit(1)
	}

	fmt.Println("SQL migration and ownership checks passed")
}
