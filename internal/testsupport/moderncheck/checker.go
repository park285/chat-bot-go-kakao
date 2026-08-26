package moderncheck

import (
	"cmp"
	"fmt"
	"go/ast"
	"go/token"
	"go/types"
	"os"
	"path/filepath"
	"slices"
	"strconv"
	"strings"

	"golang.org/x/tools/go/packages"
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
	absRoot, err := filepath.Abs(root)
	if err != nil {
		return nil, fmt.Errorf("resolve root: %w", err)
	}

	config := &packages.Config{
		Dir:   absRoot,
		Env:   append(os.Environ(), "GOWORK=off"),
		Tests: true,
		Mode: packages.NeedName |
			packages.NeedCompiledGoFiles |
			packages.NeedSyntax |
			packages.NeedTypes |
			packages.NeedTypesInfo,
	}

	loaded, err := packages.Load(config, "./...")
	if err != nil {
		return nil, fmt.Errorf("load packages: %w", err)
	}

	if err := loadedPackageError(loaded); err != nil {
		return nil, fmt.Errorf("validate loaded packages: %w", err)
	}

	var (
		seenFiles  = make(map[string]bool)
		violations []Violation
	)

	for _, pkg := range loaded {
		for index, file := range pkg.Syntax {
			if index >= len(pkg.CompiledGoFiles) {
				return nil, fmt.Errorf("load package %s: syntax/file metadata mismatch", pkg.ID)
			}

			path := filepath.Clean(pkg.CompiledGoFiles[index])
			if seenFiles[path] {
				continue
			}

			seenFiles[path] = true

			if !withinRoot(absRoot, path) {
				continue
			}

			violations = append(violations, checkFile(path, pkg.Fset, file, pkg.TypesInfo)...)
		}
	}

	slices.SortFunc(violations, func(a, b Violation) int {
		if byPath := cmp.Compare(a.Path, b.Path); byPath != 0 {
			return byPath
		}

		if byLine := cmp.Compare(a.Line, b.Line); byLine != 0 {
			return byLine
		}

		if byColumn := cmp.Compare(a.Column, b.Column); byColumn != 0 {
			return byColumn
		}

		return cmp.Compare(a.Rule, b.Rule)
	})

	return violations, nil
}

func loadedPackageError(loaded []*packages.Package) error {
	for _, pkg := range loaded {
		if len(pkg.Errors) == 0 {
			continue
		}

		return fmt.Errorf("load package %s: %w", pkg.ID, pkg.Errors[0])
	}

	return nil
}

func withinRoot(root, path string) bool {
	relative, err := filepath.Rel(root, path)
	if err != nil {
		return false
	}

	return relative != ".." && !strings.HasPrefix(relative, ".."+string(filepath.Separator))
}

func checkFile(path string, fset *token.FileSet, file *ast.File, typeInfo *types.Info) []Violation {
	var (
		allows     = allowComments(fset, file)
		violations []Violation
	)

	for _, spec := range file.Imports {
		if spec.Path == nil {
			continue
		}

		importPath, err := strconv.Unquote(spec.Path.Value)
		if err != nil {
			continue
		}

		switch importPath {
		case "io/ioutil":
			violations = appendViolation(violations, fset, path, spec.Pos(), "io/ioutil", "use os or io package replacements", allows)
		case "crypto/dsa":
			violations = appendViolation(violations, fset, path, spec.Pos(), "crypto/dsa", "do not add new DSA usage", allows)
		}
	}

	ast.Inspect(file, func(node ast.Node) bool {
		violations = checkNode(violations, fset, path, node, typeInfo, allows)

		return true
	})

	return violations
}

func checkNode(
	violations []Violation,
	fset *token.FileSet,
	path string,
	node ast.Node,
	typeInfo *types.Info,
	allows map[int]map[string]bool,
) []Violation {
	switch value := node.(type) {
	case *ast.InterfaceType:
		if value.Methods == nil || len(value.Methods.List) == 0 {
			violations = appendViolation(violations, fset, path, value.Pos(), "interface{}", "use any for empty interface values", allows)
		}
	case *ast.SelectorExpr:
		violations = checkSelectorExpr(violations, fset, path, value, typeInfo, allows)
	}

	return violations
}

func checkSelectorExpr(
	violations []Violation,
	fset *token.FileSet,
	path string,
	selector *ast.SelectorExpr,
	typeInfo *types.Info,
	allows map[int]map[string]bool,
) []Violation {
	switch importedPackagePath(typeInfo, selector.X) {
	case "sort":
		violations = checkSortSelector(violations, fset, path, selector, allows)
	case "runtime":
		if selector.Sel.Name == "SetFinalizer" {
			violations = appendViolation(violations, fset, path, selector.Pos(), "runtime.SetFinalizer", "use runtime.AddCleanup for new cleanup hooks when possible", allows)
		}
	case "math/rand":
		if selector.Sel.Name == "Read" {
			violations = appendViolation(violations, fset, path, selector.Pos(), "math/rand.Read", "use crypto/rand.Read for random bytes", allows)
		}
	case "go/parser":
		if selector.Sel.Name == "ParseDir" {
			violations = appendViolation(violations, fset, path, selector.Pos(), "go/parser.ParseDir", "parse packages explicitly with go/packages or parser.ParseFile", allows)
		}
	case "go/ast":
		switch selector.Sel.Name {
		case "FilterPackage", "PackageExports", "MergePackageFiles":
			violations = appendViolation(violations, fset, path, selector.Pos(), "go/ast-legacy", "avoid legacy go/ast package helpers in new code", allows)
		}
	case "crypto/cipher":
		switch selector.Sel.Name {
		case "NewCFBEncrypter", "NewCFBDecrypter", "NewOFB":
			violations = appendViolation(violations, fset, path, selector.Pos(), "crypto/cipher-legacy-stream", "avoid legacy unauthenticated stream modes", allows)
		}
	}

	return violations
}

func importedPackagePath(typeInfo *types.Info, expression ast.Expr) string {
	identifier, ok := expression.(*ast.Ident)
	if !ok {
		return ""
	}

	packageName, ok := typeInfo.Uses[identifier].(*types.PkgName)
	if !ok || packageName.Imported() == nil {
		return ""
	}

	return packageName.Imported().Path()
}

func checkSortSelector(
	violations []Violation,
	fset *token.FileSet,
	path string,
	selector *ast.SelectorExpr,
	allows map[int]map[string]bool,
) []Violation {
	switch selector.Sel.Name {
	case "Slice":
		violations = appendViolation(violations, fset, path, selector.Pos(), "sort.Slice", "use slices.SortFunc or slices.Sort when possible", allows)
	case "SliceStable":
		violations = appendViolation(violations, fset, path, selector.Pos(), "sort.SliceStable", "use slices.SortStableFunc when possible", allows)
	case "Strings":
		violations = appendViolation(violations, fset, path, selector.Pos(), "sort.Strings", "use slices.Sort", allows)
	case "Ints":
		violations = appendViolation(violations, fset, path, selector.Pos(), "sort.Ints", "use slices.Sort", allows)
	case "Float64s":
		violations = appendViolation(violations, fset, path, selector.Pos(), "sort.Float64s", "use slices.Sort", allows)
	}

	return violations
}

func appendViolation(
	violations []Violation,
	fset *token.FileSet,
	path string,
	pos token.Pos,
	rule string,
	message string,
	allows map[int]map[string]bool,
) []Violation {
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

func allowComments(fset *token.FileSet, file *ast.File) map[int]map[string]bool {
	allows := make(map[int]map[string]bool)

	for _, group := range file.Comments {
		rules := allowRules(group.Text())
		if len(rules) == 0 {
			continue
		}

		start := fset.Position(group.Pos()).Line
		end := fset.Position(group.End()).Line

		for line := start; line <= end+1; line++ {
			if allows[line] == nil {
				allows[line] = make(map[string]bool)
			}

			for _, rule := range rules {
				allows[line][rule] = true
			}
		}
	}

	return allows
}

func allowRules(comment string) []string {
	var rules []string

	for line := range strings.SplitSeq(comment, "\n") {
		fields := strings.Fields(line)
		for index, field := range fields {
			if field == "modern-go:allow" && index+1 < len(fields) {
				rules = append(rules, fields[index+1])
			}
		}
	}

	return rules
}

func isAllowed(rules map[string]bool, rule string) bool {
	return rules["all"] || rules[rule]
}
