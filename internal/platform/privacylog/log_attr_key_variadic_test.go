package privacylog

import (
	"go/ast"
	"go/token"
)

// `args := []any{"nickname", v}; logger.Warn("evt", args...)`는 호출 지점에 key 리터럴이
// 없어 두 게이트 모두 침묵했다. 같은 파일에서 슬라이스를 복원하고, 복원되지 않으면
// unresolved로 남겨 static-key 게이트가 잡게 한다.
func (s *keyScanner) scanSpreadArg(spread ast.Expr) {
	elements, ok := s.resolveVariadicElements(spread)
	if !ok {
		name := ""

		if ident, isIdent := spread.(*ast.Ident); isIdent {
			name = ident.Name
		}

		s.sink.unresolved = append(s.sink.unresolved, unresolvedAttrKey{pos: spread.Pos(), ident: name, spread: true})

		return
	}

	s.scanKeyValueSequence(elements, 0)
}

func (s *keyScanner) resolveVariadicElements(expr ast.Expr) ([]ast.Expr, bool) {
	switch typed := expr.(type) {
	case *ast.CompositeLit:
		if _, ok := sliceOrArrayElementType(typed.Type); !ok {
			return nil, false
		}

		return typed.Elts, true
	case *ast.Ident:
		elements, ok := s.variadic[typed.Name]

		return elements, ok
	case *ast.CallExpr:
		return s.resolveAppendedElements(typed)
	default:
		return nil, false
	}
}

func (s *keyScanner) resolveAppendedElements(call *ast.CallExpr) ([]ast.Expr, bool) {
	ident, ok := call.Fun.(*ast.Ident)
	if !ok || ident.Name != "append" || len(call.Args) == 0 || call.Ellipsis != token.NoPos {
		return nil, false
	}

	base, ok := s.resolveVariadicElements(call.Args[0])
	if !ok {
		return nil, false
	}

	return append(append(make([]ast.Expr, 0, len(base)+len(call.Args)-1), base...), call.Args[1:]...), true
}

func (s *keyScanner) collectVariadicBindings(root ast.Node) {
	ast.Inspect(root, func(node ast.Node) bool {
		assign, ok := node.(*ast.AssignStmt)
		if !ok {
			return true
		}

		for i, lhs := range assign.Lhs {
			ident, isIdent := lhs.(*ast.Ident)
			if !isIdent || i >= len(assign.Rhs) {
				continue
			}

			elements, resolved := s.resolveVariadicElements(assign.Rhs[i])
			if !resolved {
				s.opaqueSlices[ident.Name] = true

				delete(s.variadic, ident.Name)

				continue
			}

			if s.opaqueSlices[ident.Name] {
				continue
			}

			s.variadic[ident.Name] = elements
		}

		return true
	})
}
