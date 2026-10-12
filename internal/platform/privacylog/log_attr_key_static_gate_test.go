package privacylog

import (
	"fmt"
	"testing"
)

// 정적 검사가 불가능한 예외는 파일과 식별자를 명시한다.
var parameterizedLogAttrKeyAllowList = map[string]map[string]bool{}

func unresolvedSpreadGateFailure(rel string, line int, ident string) string {
	return fmt.Sprintf(
		"%s:%d: variadic attr slice %q does not resolve to a same-file slice literal, so the banned-key gate cannot inspect the keys inside it; "+
			"slice names are tracked per function without type information, so one unresolvable assignment marks every later spread of that name in the same function. "+
			"allowlisting it as parameterizedLogAttrKeyAllowList[%q][%q] silences this site permanently and buys a blind spot: "+
			"once the slice is opaque, a caller in another file can pass loose kv such as []any{\"nickname\", v} into that helper and no gate inspects those keys. "+
			"resolve the slice in one function instead when you can",
		rel, line, ident, rel, ident,
	)
}

// 동적으로 조합되는 key는 금지 key 여부를 판정할 수 없다.
func checkStaticLogAttrKeys(t *testing.T, scanned scannedSource) {
	t.Helper()

	for _, site := range scanned.unresolved {
		if parameterizedLogAttrKeyAllowList[scanned.rel][site.ident] {
			continue
		}

		if site.spread {
			t.Error(unresolvedSpreadGateFailure(scanned.rel, site.line, site.ident))

			continue
		}

		t.Errorf("%s:%d: log attr key %q is not a string literal or same-file constant; the banned-key gate cannot inspect it", scanned.rel, site.line, site.ident)
	}
}
