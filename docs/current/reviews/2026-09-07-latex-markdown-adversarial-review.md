# LaTeX·Markdown 변환기 적대적 리뷰

검토일: 2026-09-07 KST. 이 문서는 수정 전 로컬 작업 트리에서 발견한 문제의 기록입니다. 후속 구현·검증은 [보완 검증 기록](2026-09-07-latex-markdown-remediation-validation.md)을 참조합니다. 대상은 `internal/platform/plaintext`, 해당 답변 연결 경로와 일반 채팅의 `shared-go/pkg/kakaoformat`이었습니다. 운영 배포·실제 KakaoTalk 표시 결과는 확인하지 않았습니다.

## 결론

최초 검토 시 두 변환 단계의 분리와 사다리 예제 수정만으로는 전체 수식·Markdown을 안전하게 처리한다고 판단할 수 없었습니다. 의도적으로 경계 조건과 의미 보존을 겨냥한 24개 재현 사례 중 21개가 기대한 의미 또는 원문 보존 조건을 충족하지 못했습니다. 이 비율은 전체 입력의 실패율이나 코드 커버리지 수치가 아닙니다.

당시 로컬 변경은 `RenderMath`를 일반 답변에 연결했으므로 아래 결함도 일반 답변에 적용되는 상태였습니다. 이 문서의 입력·출력과 소유 위치는 수정 전 관측을 기록한 것입니다.

## 주요 발견

| 우선순위 | 문제·관찰한 결과 | 소유 위치 |
| --- | --- | --- |
| P1 | 명령 전체가 아닌 접두사를 치환합니다. `\int_0^1 x dx` → `∈ t₀¹ x dx`, `\left(x+1\right)` → `≤ ft(x + 1)`, `\cdots` → `· s`. | `latex/latex_symbols.go`, `latex/latex_expression.go` |
| P1 | 수학적 구별과 묶음을 잃습니다. `x^A` → `xᵃ`, `x_q` → `xq`, `\frac{a}{bc}` → `a/bc`. 집합의 명시적 중괄호도 제거됩니다. | `latex/latex_expression.go:convertLatexScript`, `convertLatexFractions`, `cleanupLatexText` |
| P1 | 코드 경계를 충분히 인식하지 못합니다. 물결표 fence, 닫히지 않은 fence, 들여쓰기 코드, 내부에 backtick이 있는 code span의 `$\frac{1}{2}$`가 `1/2`로 바뀝니다. | `math.go:RenderMath`, `markdown_protect.go`의 코드 정규식 |
| P1 | 일반 문자열에도 수식 변환이 적용됩니다. URL의 `/$foo$/` → `/foo/`, `\$x\$` → `\x`, `$.50 or $.75` → `.50 or.75`, 일반 괄호 문장의 `foo_bar` → `foobar`. | `math.go`, `latex/loose_latex.go` |
| P1 | `align`의 `&`에 임의의 등호를 붙입니다. `a&<b` → `a = < b`. 기존 fixture도 `a&=b+c`의 기대값을 `a = = b + c`로 고정합니다. | `latex/latex_environments.go:renderLatexLinearEnvironment`, `latex/latex_test.go` |
| P2 | 미지원·불완전 입력의 식별 정보를 제거합니다. `\unknown{x}` → `unknownx`, `\frac{1}` → `frac1`. 변환 실패가 평범한 텍스트처럼 보입니다. | `latex/latex_expression.go:cleanupLatexText` |
| P2 | Markdown 변환기가 inline code 내부도 처리합니다. code span의 `[x](https://example.com)`이 링크 표시용 텍스트로 변하고, `~~x~~`는 실제 취소선으로 변합니다. | `markdown.go`, `markdown_emphasis.go` |
| P2 | 괄호가 있는 링크 목적지를 첫 `)`에서 끊습니다. `[x](https://example.com/a_(b))` → `x( https://example.com/a_(b ))`. 동일 정규식이 일반 채팅의 shared-go 변환기에도 있습니다. | `markdown.go`, `markdown_emphasis.go`, `shared-go/pkg/kakaoformat/links.go` |

P1은 결과 의미·원문을 손상시키므로 일반 답변 연결을 배포하기 전에 해결해야 하는 항목입니다. P2도 의미 보존 계약과 함께 정리해야 합니다. 위 문제의 핵심 치환·스크립트·align·코드 정규식은 기존 구현에 있던 처리입니다. 이번 연결 변경은 적용 범위를 일반 답변으로 넓히며, 이번에 추가한 금액 보호도 소수점으로 시작하는 금액까지 처리하지 못합니다.

## 처리 비용

`$`로 둘러싼 `\frac{1}{2}+` 반복 입력을 로컬에서 한 번씩 처리했습니다. `go test -timeout=30s`로 실행 시간을 제한했습니다.

| 분수 수 | 입력 바이트 수 | 관측 시간 |
| --- | --- | --- |
| 4,096 | 49,152 | 약 35 ms |
| 8,192 | 98,304 | 약 87 ms |
| 16,384 | 196,608 | 약 263 ms |
| 32,768 | 393,216 | 약 1.37 s |

`convertLatexFractions`가 매번 문자열 처음부터 검색하고 문자열 전체를 재구성하는 코드와 함께 보면 비선형 처리 비용의 증거입니다. 운영 지연이나 장애를 재현한 결과는 아닙니다. CLIProxy의 텍스트 응답 상한은 1 MiB로, 최대 측정 입력은 그보다 작습니다. 최대 깊이의 재귀·최대 크기 입력에 대한 자원 상한은 확인하지 않았습니다.

기존의 긴 괄호 입력, 강조문 반복, 표 출력량 제한 테스트가 수식 재귀·반복 치환의 처리 비용까지 검증하지는 않습니다.

## 재현

[재현 회귀 테스트](../../../internal/platform/plaintext/adversarial_test.go)는 일반 테스트에 포함됩니다. 최초 재현 소스를 이 테스트로 옮겨 하나의 정본으로 유지합니다. 기대값은 의미·원문 보존을 만족하는 한 가지 표현입니다.

저장소 루트에서 아래 명령으로 재현할 수 있습니다. 최초 검토에서는 21개가 실패했고, 보완 후 24개 모두 통과합니다.

```bash
go test ./internal/platform/plaintext -run '^TestAdversarialReview' -v -count=1 -timeout=30s
```

## 수정 방향과 한계

먼저 코드·링크·이스케이프·수식 구간을 식별하는 처리를 정리하고, 식별된 수식 구간만 LaTeX 변환기에 넘겨야 합니다. LaTeX 내부는 명령 토큰 전체와 중괄호 중첩을 기준으로 처리하고, 변환할 수 없는 입력의 원문과 대소문자·분모 묶음을 보존해야 합니다. 잘못된 출력을 고정한 fixture는 의미 보존 기준으로 교체해야 합니다.

이번 리뷰는 변환기 소스와 호출 경로, 선별한 재현 입력, 제한된 크기의 처리 비용을 확인했습니다. CommonMark 전체 적합성, TeX 전체 문법, 무작위 퍼징, 실제 앱 렌더링, 최대 입력에서의 자원 상한을 검증한 것은 아닙니다. 일반 테스트와 정적 검사 통과를 완전한 문법 지원의 근거로 삼을 수 없습니다.
