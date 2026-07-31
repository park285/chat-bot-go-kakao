package privacylog

import (
	"go/ast"
	"go/token"
	"strconv"
	"strings"
)

type attrKeyRef struct {
	key    string
	pos    token.Pos
	kind   string
	hashed bool
}

type unresolvedAttrKey struct {
	pos    token.Pos
	ident  string
	spread bool
}

type attrKeySink struct {
	keys       []attrKeyRef
	unresolved []unresolvedAttrKey
}

type keyScanner struct {
	sink         attrKeySink
	consts       map[string]string
	imports      fileImports
	refBound     map[string]bool
	refRebound   map[string]bool
	variadic     map[string][]ast.Expr
	opaqueSlices map[string]bool
	inPrivacylog bool
}

func (s *keyScanner) addExpr(keyExpr, valueExpr ast.Expr, kind string) {
	key, resolved := s.resolveKeyLiteral(keyExpr)
	if !resolved {
		name := ""

		if ident, isIdent := keyExpr.(*ast.Ident); isIdent {
			name = ident.Name
		}

		s.sink.unresolved = append(s.sink.unresolved, unresolvedAttrKey{pos: keyExpr.Pos(), ident: name})

		return
	}

	s.sink.keys = append(s.sink.keys, attrKeyRef{
		key:    key,
		pos:    keyExpr.Pos(),
		kind:   kind,
		hashed: valueExpr != nil && s.valueIsHashed(valueExpr),
	})
}

func (s *keyScanner) resolveKeyLiteral(keyExpr ast.Expr) (string, bool) {
	if literal, ok := stringLiteral(keyExpr); ok {
		return literal, true
	}

	ident, ok := keyExpr.(*ast.Ident)
	if !ok {
		return "", false
	}

	resolved, ok := s.consts[ident.Name]

	return resolved, ok
}

func argAt(args []ast.Expr, index int) ast.Expr {
	if index < 0 || index >= len(args) {
		return nil
	}

	return args[index]
}

func stringLiteral(expr ast.Expr) (string, bool) {
	literal, ok := expr.(*ast.BasicLit)
	if !ok || literal.Kind != token.STRING {
		return "", false
	}

	value, err := strconv.Unquote(literal.Value)
	if err != nil {
		return "", false
	}

	return value, true
}

// 파일 하나만 파싱하므로 다른 파일/패키지의 상수는 해석되지 않는다. 같은 이름이 서로 다른
// 값으로 두 번 선언되면 어느 쪽인지 확정할 수 없어 해석 대상에서 뺀다.
func collectStringConstants(file *ast.File) map[string]string {
	consts := make(map[string]string)
	conflicting := make(map[string]bool)

	ast.Inspect(file, func(node ast.Node) bool {
		spec, ok := node.(*ast.ValueSpec)
		if !ok {
			return true
		}

		for i, name := range spec.Names {
			if i >= len(spec.Values) {
				continue
			}

			value, ok := stringLiteral(spec.Values[i])
			if !ok {
				continue
			}

			if existing, seen := consts[name.Name]; seen && existing != value {
				conflicting[name.Name] = true
			}

			consts[name.Name] = value
		}

		return true
	})

	for name := range conflicting {
		delete(consts, name)
	}

	return consts
}

// slog은 가변 인자에서 Attr 하나를 한 칸으로, 그 외 값을 key/value 두 칸으로 소비한다.
// 정적으로는 Attr을 만드는 호출과 slog.Attr 리터럴만 한 칸으로 볼 수 있고, Attr 변수는
// 구분할 수 없어 key 자리로 오인된다. 그런 인자는 unresolved로 남긴다.
func (s *keyScanner) scanKeyValueArgs(call *ast.CallExpr, start int) {
	if start < 0 {
		return
	}

	args := call.Args

	if call.Ellipsis != token.NoPos && len(args) > 0 {
		spread := args[len(args)-1]

		args = args[:len(args)-1]

		s.scanSpreadArg(spread)
	}

	s.scanKeyValueSequence(args, start)
}

func (s *keyScanner) scanKeyValueSequence(args []ast.Expr, start int) {
	for i := start; i < len(args); {
		if s.producesSlogAttr(args[i]) {
			i++

			continue
		}

		s.addExpr(args[i], argAt(args, i+1), "")

		i += 2
	}
}

func (s *keyScanner) addCompositeLitKeys(lit *ast.CompositeLit) {
	fields := make(map[string]ast.Expr, len(lit.Elts))

	for _, element := range lit.Elts {
		pair, ok := element.(*ast.KeyValueExpr)
		if !ok {
			continue
		}

		if field, ok := pair.Key.(*ast.Ident); ok {
			fields[field.Name] = pair.Value
		}
	}

	if keyExpr, ok := fields["Key"]; ok {
		s.addExpr(keyExpr, fields["Value"], s.attrValueKind(fields["Value"]))
	}
}

func (s *keyScanner) attrValueKind(expr ast.Expr) string {
	call, ok := expr.(*ast.CallExpr)
	if !ok {
		return ""
	}

	name, isSlog := s.slogCalleeName(call)
	if !isSlog || !strings.HasSuffix(name, "Value") {
		return ""
	}

	return strings.TrimSuffix(name, "Value")
}

func (s *keyScanner) visitCompositeLit(lit *ast.CompositeLit) {
	if s.isSlogAttrType(lit.Type) {
		s.addCompositeLitKeys(lit)

		return
	}

	elementType, ok := sliceOrArrayElementType(lit.Type)
	if !ok || !s.isSlogAttrType(elementType) {
		return
	}

	for _, element := range lit.Elts {
		nested, ok := element.(*ast.CompositeLit)
		if !ok || nested.Type != nil {
			continue
		}

		s.addCompositeLitKeys(nested)
	}
}

func sliceOrArrayElementType(expr ast.Expr) (ast.Expr, bool) {
	array, ok := expr.(*ast.ArrayType)
	if !ok {
		return nil, false
	}

	return array.Elt, true
}

func (s *keyScanner) visitCall(call *ast.CallExpr) {
	shape, ok := s.callShapeOf(call)
	if !ok {
		return
	}

	if shape.keyArg >= 0 && shape.keyArg < len(call.Args) {
		kind, _ := s.slogCalleeName(call)
		s.addExpr(call.Args[shape.keyArg], argAt(call.Args, shape.keyArg+1), kind)
	}

	s.scanKeyValueArgs(call, shape.kvStart)
}

// ghostprune처럼 Ref 결과를 지역 변수에 담아 error 메시지와 attr에 함께 쓰는 자리가 있어,
// 값 표현식이 호출 자체가 아니라 그 변수인 경우도 해시된 것으로 인정한다.
func (s *keyScanner) collectRefBoundIdents(root ast.Node) {
	ast.Inspect(root, func(node ast.Node) bool {
		assign, ok := node.(*ast.AssignStmt)
		if !ok {
			return true
		}

		for i, lhs := range assign.Lhs {
			ident, ok := lhs.(*ast.Ident)
			if !ok || i >= len(assign.Rhs) {
				continue
			}

			if !s.isPrivacyRefCall(assign.Rhs[i]) {
				s.refRebound[ident.Name] = true

				delete(s.refBound, ident.Name)

				continue
			}

			if !s.refRebound[ident.Name] {
				s.refBound[ident.Name] = true
			}
		}

		return true
	})
}

func (s *keyScanner) valueIsHashed(expr ast.Expr) bool {
	if s.isPrivacyRefCall(expr) {
		return true
	}

	ident, ok := expr.(*ast.Ident)

	return ok && s.refBound[ident.Name]
}

func (s *keyScanner) scanScope(root ast.Node) {
	s.refBound = make(map[string]bool)
	s.refRebound = make(map[string]bool)
	s.variadic = make(map[string][]ast.Expr)
	s.opaqueSlices = make(map[string]bool)

	s.collectRefBoundIdents(root)
	s.collectVariadicBindings(root)

	ast.Inspect(root, func(node ast.Node) bool {
		switch typed := node.(type) {
		case *ast.CallExpr:
			s.visitCall(typed)
		case *ast.CompositeLit:
			s.visitCompositeLit(typed)
		}

		return true
	})
}

func collectAttrKeys(rel string, file *ast.File) attrKeySink {
	scanner := &keyScanner{
		consts:       collectStringConstants(file),
		imports:      collectImports(file),
		inPrivacylog: matchesPathScope(rel, privacylogPathPrefix),
	}

	for _, decl := range file.Decls {
		if fn, isFunc := decl.(*ast.FuncDecl); isFunc {
			if fn.Body != nil {
				scanner.scanScope(fn.Body)
			}

			continue
		}

		scanner.scanScope(decl)
	}

	return scanner.sink
}
