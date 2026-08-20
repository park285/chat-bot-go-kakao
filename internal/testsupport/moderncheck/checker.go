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
			return fmt.Errorf("check file %s: %w", path, checkErr)
		}

		violations = append(violations, fileViolations...)

		return nil
	})
	if err != nil {
		return nil, fmt.Errorf("walk directory: %w", err)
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

		switch importPath {
		case "crypto/dsa":
			violations = appendViolation(violations, fset, path, spec.Pos(), "crypto/dsa", "do not add new DSA usage", allows)
		case "crypto/elliptic":
			violations = appendViolation(violations, fset, path, spec.Pos(), "crypto/elliptic", "use crypto/ecdh for ECDH use cases", allows)
		}
	}

	ast.Inspect(file, func(node ast.Node) bool {
		violations = checkNode(violations, fset, path, node, allows)

		return true
	})

	return violations, nil
}

func checkNode(violations []Violation, fset *token.FileSet, path string, node ast.Node, allows map[int][]string) []Violation {
	switch n := node.(type) {
	case *ast.InterfaceType:
		if n.Methods == nil || len(n.Methods.List) == 0 {
			violations = appendViolation(violations, fset, path, n.Pos(), "interface{}", "use any for empty interface values", allows)
		}
	case *ast.SelectorExpr:
		violations = checkSelectorExpr(violations, fset, path, n, allows)
	case *ast.CallExpr:
		if isFmtSprintfHostPort(n) {
			violations = appendViolation(violations, fset, path, n.Pos(), "fmt.Sprintf-hostport", "use net.JoinHostPort for host:port addresses", allows)
		}

		if isAddrColonDetection(n) {
			violations = appendViolation(violations, fset, path, n.Pos(), "strings.Contains-addr-colon", "use net.SplitHostPort or an explicit address parser", allows)
		}
	}

	return violations
}

func checkSelectorExpr(violations []Violation, fset *token.FileSet, path string, n *ast.SelectorExpr, allows map[int][]string) []Violation {
	ident, ok := n.X.(*ast.Ident)
	if !ok {
		return violations
	}

	switch ident.Name {
	case "sort":
		violations = checkSortSelector(violations, fset, path, n, allows)
	case "runtime":
		if n.Sel.Name == "SetFinalizer" {
			violations = appendViolation(violations, fset, path, n.Pos(), "runtime.SetFinalizer", "use runtime.AddCleanup for new cleanup hooks when possible", allows)
		}
	case "rand":
		if n.Sel.Name == "Read" {
			violations = appendViolation(violations, fset, path, n.Pos(), "math/rand.Read", "use crypto/rand.Read for random bytes", allows)
		}
	case "parser":
		if n.Sel.Name == "ParseDir" {
			violations = appendViolation(violations, fset, path, n.Pos(), "go/parser.ParseDir", "parse packages explicitly with go/packages or parser.ParseFile", allows)
		}
	case "ast":
		switch n.Sel.Name {
		case "FilterPackage", "PackageExports", "MergePackageFiles":
			violations = appendViolation(violations, fset, path, n.Pos(), "go/ast-legacy", "avoid legacy go/ast package helpers in new code", allows)
		}
	case "cipher":
		switch n.Sel.Name {
		case "NewCFBEncrypter", "NewCFBDecrypter", "NewOFB":
			violations = appendViolation(violations, fset, path, n.Pos(), "crypto/cipher-legacy-stream", "avoid legacy unauthenticated stream modes", allows)
		}
	}

	return violations
}

func checkSortSelector(violations []Violation, fset *token.FileSet, path string, n *ast.SelectorExpr, allows map[int][]string) []Violation {
	switch n.Sel.Name {
	case "Slice":
		violations = appendViolation(violations, fset, path, n.Pos(), "sort.Slice", "use slices.SortFunc or slices.Sort when possible", allows)
	case "SliceStable":
		violations = appendViolation(violations, fset, path, n.Pos(), "sort.SliceStable", "use slices.SortStableFunc when possible", allows)
	case "Strings":
		violations = appendViolation(violations, fset, path, n.Pos(), "sort.Strings", "use slices.Sort", allows)
	case "Ints":
		violations = appendViolation(violations, fset, path, n.Pos(), "sort.Ints", "use slices.Sort", allows)
	case "Float64s":
		violations = appendViolation(violations, fset, path, n.Pos(), "sort.Float64s", "use slices.Sort", allows)
	}

	return violations
}

func isFmtSprintfHostPort(call *ast.CallExpr) bool {
	if len(call.Args) == 0 {
		return false
	}

	selector, ok := call.Fun.(*ast.SelectorExpr)
	if !ok || selector.Sel.Name != "Sprintf" {
		return false
	}

	ident, ok := selector.X.(*ast.Ident)
	if !ok || ident.Name != "fmt" {
		return false
	}

	lit, ok := call.Args[0].(*ast.BasicLit)
	if !ok || lit.Kind != token.STRING {
		return false
	}

	format, err := strconv.Unquote(lit.Value)

	return err == nil && format == "%s:%d"
}

func isAddrColonDetection(call *ast.CallExpr) bool {
	if len(call.Args) != 2 {
		return false
	}

	selector, ok := call.Fun.(*ast.SelectorExpr)
	if !ok || selector.Sel.Name != "Contains" {
		return false
	}

	packageName, ok := selector.X.(*ast.Ident)
	if !ok || packageName.Name != "strings" {
		return false
	}

	address, ok := call.Args[0].(*ast.Ident)
	if !ok || address.Name != "addr" {
		return false
	}

	separator, ok := call.Args[1].(*ast.BasicLit)
	if !ok || separator.Kind != token.STRING {
		return false
	}

	value, err := strconv.Unquote(separator.Value)

	return err == nil && value == ":"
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
