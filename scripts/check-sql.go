//go:build ignore

package main

import (
	"flag"
	"fmt"
	"go/ast"
	"go/parser"
	"go/token"
	"io/fs"
	"os"
	"path/filepath"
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

// 문자열은 문법에서 제외하고 식별자는 인용 여부를 유지한다. migration의 dollar 본문만 SQL로 순회한다.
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
			depth := 1
			for depth > 0 {
				edge := commentEdge.FindStringIndex(source[end:])
				if edge == nil {
					return nil, fmt.Errorf("unterminated SQL comment at line %d", line)
				}
				if source[end+edge[0]:end+edge[1]] == "/*" {
					depth++
				} else {
					depth--
				}
				end += edge[1]
			}
		case word == "'" || word == `"`:
			quote := word[0]
			escaped := quote == '\'' && start > 0 && (source[start-1] == 'E' || source[start-1] == 'e')
			closed := false
			for end < len(source) {
				ch := source[end]
				end++
				if escaped && ch == '\\' && end < len(source) {
					end++
				} else if ch == quote {
					if end < len(source) && source[end] == quote {
						end++
					} else {
						closed = true
						break
					}
				}
			}
			if !closed {
				return nil, fmt.Errorf("unterminated SQL quote at line %d", line)
			}
			value := ""
			if quote == '"' {
				value = strings.ReplaceAll(source[start+1:end-1], `""`, `"`)
			}
			tokens = append(tokens, sqlToken{value, line, true})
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
	// Go의 일반 메시지·경로는 SQL이 아니다. 소유 테이블을 언급하는 컴파일 타임 문자열만 검사한다.
	if inline && !strings.Contains(strings.ToLower(source), "iris_webhook_inbox") {
		return
	}
	tokens, err := lexSQL(source, line, migration)
	if err != nil {
		c.report(path, line, err.Error())
		return
	}
	validated := map[string]bool{}
	table := ""
	for i, tok := range tokens {
		if migration {
			switch {
			case matches(tokens, i, "alter", "table"):
				table = tableName(tokens, i+2)
			case matches(tokens, i, "validate", "constraint"):
				validated[table] = true
			case matches(tokens, i, "set", "not", "null") && (table == "" || !validated[table]):
				c.report(path, tok.line, "SET NOT NULL requires preceding VALIDATE CONSTRAINT on the same table")
			}
			continue
		}
		if !inline && !tok.quoted && (i == 0 || matches(tokens, i-1, ";")) &&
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

// Go 표준 파서와 Unquote로 raw/해석 문자열 및 리터럴 덧셈을 처리한다. 주석·rune은 대상이 아니다.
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
		return err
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

func (c *checker) scan(root string) error {
	return filepath.WalkDir(root, func(path string, entry fs.DirEntry, err error) error {
		if err != nil {
			return err
		}
		rel, err := filepath.Rel(root, path)
		if err != nil {
			return err
		}
		rel = filepath.ToSlash(rel)
		if entry.IsDir() {
			if rel != "." && (strings.HasPrefix(entry.Name(), ".") || slices.Contains(skippedDirs, entry.Name())) {
				return filepath.SkipDir
			}
			return nil
		}
		goFile := strings.HasSuffix(rel, ".go") && !strings.HasSuffix(rel, "_test.go")
		sqlFile := strings.HasSuffix(rel, ".sql") || strings.HasSuffix(rel, ".sql.tpl")
		if (!goFile && !sqlFile) || strings.HasPrefix(rel, "scripts/init-db/") || strings.HasPrefix(rel, "scripts/db/maintenance/") {
			return nil
		}
		if entry.Type()&os.ModeSymlink != 0 {
			return fmt.Errorf("SQL/source file must not be a symlink: %s", rel)
		}
		source, err := os.ReadFile(path)
		if err != nil {
			return err
		}
		if goFile {
			return c.goFile(rel, source)
		}
		migration := strings.HasPrefix(rel, "scripts/migrations/")
		if migration {
			name := migrationName.FindStringSubmatch(entry.Name())
			if name == nil {
				c.report(rel, 1, "migration filename must match NNNN_*.sql")
			} else if previous, exists := c.numbers[name[1]]; exists {
				c.report(rel, 1, "duplicate migration number: "+previous)
			} else {
				c.numbers[name[1]] = rel
			}
		}
		c.sql(rel, string(source), 1, migration, false)
		return nil
	})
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
