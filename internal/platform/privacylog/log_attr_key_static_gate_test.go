package privacylog

import (
	"fmt"
	"strings"
	"testing"
)

// key를 string 파라미터로 받아 호출자가 리터럴을 넘기는 헬퍼, 그리고 attr 슬라이스가 같은
// 파일에서 복원되지 않는 spread 자리다. 게이트는 그 값을 볼 수 없으므로 파일과 식별자
// 이름을 못박아 새 구멍이 조용히 늘어나지 않게 한다.
var parameterizedLogAttrKeyAllowList = map[string]map[string]bool{
	"internal/bot/answer/generation/engine.go": {"key": true},
	"internal/bot/service_pipeline.go":         {"key": true, "attrs": true},
}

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

// 리터럴이 아닌 key는 값을 정적으로 확인할 수 없어 금지 key 판정 자체가 성립하지 않는다.
// 게이트를 우회하는 가장 싼 방법이므로 key 자리에 리터럴/같은 파일 상수만 허용한다.
func TestProductionSourcesUseOnlyStaticLogAttrKeys(t *testing.T) {
	t.Parallel()

	scanProductionSources(t, func(scanned scannedSource) {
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
	})
}

func TestUnresolvedSpreadGateFailureStatesAllowListCost(t *testing.T) {
	t.Parallel()

	message := unresolvedSpreadGateFailure("internal/bot/service_pipeline.go", 58, "attrs")

	for _, want := range []string{
		"parameterizedLogAttrKeyAllowList",
		`[]any{"nickname", v}`,
		"no gate inspects those keys",
	} {
		if !strings.Contains(message, want) {
			t.Fatalf("unresolved-spread failure must state %q so the cost of an allowlist entry is not left to a comment; got: %s", want, message)
		}
	}
}
