package privacylog

import (
	"go/ast"
	"log/slog"
	"strconv"
	"strings"
)

const (
	slogImportPath       = "log/slog"
	privacylogImportPath = "github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	privacylogPathPrefix = "internal/platform/privacylog"
)

type slogCallShape struct {
	keyArg  int
	kvStart int
}

var slogAttrConstructorShape = slogCallShape{keyArg: 0, kvStart: -1}

var slogValueOnlyShape = slogCallShape{keyArg: -1, kvStart: -1}

var slogAttrConstructorNames = map[string]bool{
	slog.KindString.String():   true,
	slog.KindInt64.String():    true,
	slog.KindUint64.String():   true,
	slog.KindFloat64.String():  true,
	slog.KindBool.String():     true,
	slog.KindTime.String():     true,
	slog.KindDuration.String(): true,
	slog.KindAny.String():      true,
	//nolint:usestdlibvars // slog.Int 생성자 이름이며 go/constant.Kind와 무관하다. slog.Kind에는 대응 값이 없다.
	"Int": true,
}

var slogPackageCallShapes = map[string]slogCallShape{
	"Group":             {keyArg: 0, kvStart: 1},
	"With":              {keyArg: -1, kvStart: 0},
	"WithGroup":         slogValueOnlyShape,
	"Debug":             {keyArg: -1, kvStart: 1},
	"Info":              {keyArg: -1, kvStart: 1},
	"Warn":              {keyArg: -1, kvStart: 1},
	"Error":             {keyArg: -1, kvStart: 1},
	"DebugContext":      {keyArg: -1, kvStart: 2},
	"InfoContext":       {keyArg: -1, kvStart: 2},
	"WarnContext":       {keyArg: -1, kvStart: 2},
	"ErrorContext":      {keyArg: -1, kvStart: 2},
	"Log":               {keyArg: -1, kvStart: 3},
	"LogAttrs":          slogValueOnlyShape,
	"StringValue":       slogValueOnlyShape,
	"IntValue":          slogValueOnlyShape,
	"Int64Value":        slogValueOnlyShape,
	"Uint64Value":       slogValueOnlyShape,
	"Float64Value":      slogValueOnlyShape,
	"BoolValue":         slogValueOnlyShape,
	"TimeValue":         slogValueOnlyShape,
	"DurationValue":     slogValueOnlyShape,
	"AnyValue":          slogValueOnlyShape,
	"GroupValue":        slogValueOnlyShape,
	"New":               slogValueOnlyShape,
	"NewJSONHandler":    slogValueOnlyShape,
	"NewTextHandler":    slogValueOnlyShape,
	"NewRecord":         slogValueOnlyShape,
	"NewLogLogger":      slogValueOnlyShape,
	"SetDefault":        slogValueOnlyShape,
	"Default":           slogValueOnlyShape,
	"SetLogLoggerLevel": slogValueOnlyShape,
}

var slogLoggerMethodShapes = map[string]slogCallShape{
	"With":         {keyArg: -1, kvStart: 0},
	"Debug":        {keyArg: -1, kvStart: 1},
	"Info":         {keyArg: -1, kvStart: 1},
	"Warn":         {keyArg: -1, kvStart: 1},
	"Error":        {keyArg: -1, kvStart: 1},
	"DebugContext": {keyArg: -1, kvStart: 2},
	"InfoContext":  {keyArg: -1, kvStart: 2},
	"WarnContext":  {keyArg: -1, kvStart: 2},
	"ErrorContext": {keyArg: -1, kvStart: 2},
	"Log":          {keyArg: -1, kvStart: 3},
}

type fileImports struct {
	names map[string]bool
	local map[string]map[string]bool
	dot   map[string]bool
}

func collectImports(file *ast.File) fileImports {
	imports := fileImports{
		names: make(map[string]bool, len(file.Imports)),
		local: make(map[string]map[string]bool),
		dot:   make(map[string]bool),
	}

	for _, spec := range file.Imports {
		path, err := strconv.Unquote(spec.Path.Value)
		if err != nil {
			continue
		}

		name := path
		if _, suffix, found := strings.CutLast(path, "/"); found {
			name = suffix
		}

		if spec.Name != nil {
			name = spec.Name.Name
		}

		switch name {
		case ".":
			imports.dot[path] = true
		case "_":
		default:
			imports.names[name] = true

			if imports.local[path] == nil {
				imports.local[path] = make(map[string]bool)
			}

			imports.local[path][name] = true
		}
	}

	return imports
}

func (i fileImports) boundTo(path, name string) bool {
	return i.local[path][name]
}

func (i fileImports) dotImported(path string) bool {
	return i.dot[path]
}

func (s *keyScanner) callShapeOf(call *ast.CallExpr) (slogCallShape, bool) {
	if ident, isIdent := call.Fun.(*ast.Ident); isIdent {
		if !s.imports.dotImported(slogImportPath) {
			return slogCallShape{}, false
		}

		return slogDotImportedCallShape(ident.Name)
	}

	selector, ok := call.Fun.(*ast.SelectorExpr)
	if !ok {
		return slogCallShape{}, false
	}

	if pkg, isIdent := selector.X.(*ast.Ident); isIdent {
		if s.imports.boundTo(slogImportPath, pkg.Name) {
			return slogPackageCallShape(selector.Sel.Name), true
		}

		if s.imports.names[pkg.Name] {
			return slogCallShape{}, false
		}
	}

	shape, known := slogLoggerMethodShapes[selector.Sel.Name]

	return shape, known
}

func slogPackageCallShape(name string) slogCallShape {
	if shape, known := slogPackageCallShapes[name]; known {
		return shape
	}

	return slogAttrConstructorShape
}

func slogDotImportedCallShape(name string) (slogCallShape, bool) {
	if shape, known := slogPackageCallShapes[name]; known {
		return shape, true
	}

	if slogAttrConstructorNames[name] {
		return slogAttrConstructorShape, true
	}

	return slogCallShape{}, false
}

func (s *keyScanner) slogCalleeName(call *ast.CallExpr) (string, bool) {
	if ident, isIdent := call.Fun.(*ast.Ident); isIdent {
		return ident.Name, s.imports.dotImported(slogImportPath)
	}

	selector, ok := call.Fun.(*ast.SelectorExpr)
	if !ok {
		return "", false
	}

	pkg, isIdent := selector.X.(*ast.Ident)

	return selector.Sel.Name, isIdent && s.imports.boundTo(slogImportPath, pkg.Name)
}

func (s *keyScanner) producesSlogAttr(expr ast.Expr) bool {
	if call, ok := expr.(*ast.CallExpr); ok {
		shape, known := s.callShapeOf(call)

		return known && shape == slogAttrConstructorShape
	}

	if lit, ok := expr.(*ast.CompositeLit); ok {
		return s.isSlogAttrType(lit.Type)
	}

	return false
}

func (s *keyScanner) isSlogAttrType(expr ast.Expr) bool {
	if ident, ok := expr.(*ast.Ident); ok {
		return ident.Name == "Attr" && s.imports.dotImported(slogImportPath)
	}

	selector, ok := expr.(*ast.SelectorExpr)
	if !ok {
		return false
	}

	pkg, ok := selector.X.(*ast.Ident)

	return ok && selector.Sel.Name == "Attr" && s.imports.boundTo(slogImportPath, pkg.Name)
}

func (s *keyScanner) isPrivacyRefCall(expr ast.Expr) bool {
	call, ok := expr.(*ast.CallExpr)
	if !ok {
		return false
	}

	if ident, isIdent := call.Fun.(*ast.Ident); isIdent {
		return ident.Name == "Ref" && (s.inPrivacylog || s.imports.dotImported(privacylogImportPath))
	}

	selector, isSelector := call.Fun.(*ast.SelectorExpr)
	if !isSelector || selector.Sel.Name != "Ref" {
		return false
	}

	pkg, isPkg := selector.X.(*ast.Ident)

	return isPkg && s.imports.boundTo(privacylogImportPath, pkg.Name)
}
