package moderncheck

import (
	"cmp"
	"fmt"
	"go/ast"
	"go/parser"
	"go/token"
	"io/fs"
	"path/filepath"
	"slices"
	"strconv"
	"strings"
)

type Violation struct {
	Path    string
	Line    int
	Column  int
	Rule    string
	Message string
}

func (v Violation) String() string {
	return fmt.Sprintf("%s:%d:%d: %s: %s", v.Path, v.Line, v.Column, v.Rule, v.Message)
}

func CheckDir(root string) ([]Violation, error) {
	var violations []Violation

	err := filepath.WalkDir(root, func(path string, d fs.DirEntry, err error) error {
		if err != nil {
			return err
		}
		if d == nil {
			return nil
		}
		if d.IsDir() {
			if shouldSkipDir(path, d.Name()) {
				return filepath.SkipDir
			}

			return nil
		}
		if !strings.HasSuffix(path, ".go") {
			return nil
		}

		fileViolations, checkErr := CheckFile(path)
		if checkErr != nil {
			return checkErr
		}
		violations = append(violations, fileViolations...)

		return nil
	})
	if err != nil {
		return nil, err
	}

	slices.SortFunc(violations, func(a, b Violation) int {
		if byPath := cmp.Compare(a.Path, b.Path); byPath != 0 {
			return byPath
		}
		if byLine := cmp.Compare(a.Line, b.Line); byLine != 0 {
			return byLine
		}

		return cmp.Compare(a.Column, b.Column)
	})

	return violations, nil
}

func CheckFile(path string) ([]Violation, error) {
	fset := token.NewFileSet()
	file, err := parser.ParseFile(fset, path, nil, parser.ParseComments)
	if err != nil {
		return nil, fmt.Errorf("parse %s: %w", path, err)
	}

	allows := allowComments(fset, file)
	var violations []Violation

	for _, spec := range file.Imports {
		if spec.Path == nil {
			continue
		}
		importPath, err := strconv.Unquote(spec.Path.Value)
		if err != nil {
			return nil, fmt.Errorf("parse import path in %s: %w", path, err)
		}
		if importPath == "io/ioutil" {
			violations = appendViolation(violations, fset, path, spec.Pos(), "io/ioutil", "use os or io package replacements", allows)
		}
	}

	ast.Inspect(file, func(node ast.Node) bool {
		switch n := node.(type) {
		case *ast.InterfaceType:
			if n.Methods == nil || len(n.Methods.List) == 0 {
				violations = appendViolation(violations, fset, path, n.Pos(), "interface{}", "use any for empty interface values", allows)
			}
		case *ast.SelectorExpr:
			if ident, ok := n.X.(*ast.Ident); ok && ident.Name == "sort" {
				switch n.Sel.Name {
				case "Slice":
					violations = appendViolation(violations, fset, path, n.Pos(), "sort.Slice", "use slices.SortFunc or slices.Sort when possible", allows)
				case "Strings":
					violations = appendViolation(violations, fset, path, n.Pos(), "sort.Strings", "use slices.Sort", allows)
				}
			}
		}

		return true
	})

	return violations, nil
}

func appendViolation(violations []Violation, fset *token.FileSet, path string, pos token.Pos, rule, message string, allows map[int][]string) []Violation {
	position := fset.Position(pos)
	if isAllowed(allows[position.Line], rule) {
		return violations
	}

	return append(violations, Violation{
		Path:    path,
		Line:    position.Line,
		Column:  position.Column,
		Rule:    rule,
		Message: message,
	})
}

func allowComments(fset *token.FileSet, file *ast.File) map[int][]string {
	allows := make(map[int][]string)
	for _, group := range file.Comments {
		text := group.Text()
		if !strings.Contains(text, "modern-go:allow") {
			continue
		}

		start := fset.Position(group.Pos()).Line
		end := fset.Position(group.End()).Line
		for line := start; line <= end+1; line++ {
			allows[line] = append(allows[line], text)
		}
	}

	return allows
}

func isAllowed(comments []string, rule string) bool {
	for _, comment := range comments {
		if strings.Contains(comment, "modern-go:allow all") || strings.Contains(comment, "modern-go:allow "+rule) {
			return true
		}
	}

	return false
}

func shouldSkipDir(path, name string) bool {
	if path == "." {
		return false
	}

	switch name {
	case ".git", "bin", "vendor", "node_modules":
		return true
	default:
		return false
	}
}
