# LaTeX·Markdown 조합과 답변 저장 경로 추가 조사

검토일: 2026-09-07. [직전 상세 조사](2026-09-07-latex-markdown-followup-audit.md)에 이어, 다른 입력이 같은 출력으로 합쳐지는지와 변환 단계의 조합을 조사했습니다. 기준 계약은 `DEC-20260907-latex-markdown-semantic-preservation`이며 결정 상태는 변경하지 않았습니다.

이 문서는 수정 전 조사 기록입니다. 후속 구현은 [수정 검증 기록](2026-09-07-latex-composition-fix-validation.md)에 있으며 실제 답변은 `RenderMathMarkdown`을 통해 준비합니다.

- chat-bot-go-kakao: `d3af602c94869008270c8e759fd00ffd676d71cb`
- 워크스페이스 shared-go: `88a361f3d88197aa4b0facaff58d85f500f742d0`
- Go 1.27.1, linux/amd64. 실제 운영 배포 버전은 미확인입니다.

## 가장 우선적인 추가 발견: 평범한 입력에서 NUL 생성 — P1

앞선 조사의 임시 표식 충돌은 합성 NUL 입력을 사용했습니다. 이번에는 입력에 NUL이나 내부 표식이 전혀 없어도 문제가 발생했습니다.

```text
입력: $\mathbf{\$5}$
RenderMath 출력: \x00𝐌𝐀𝐓𝐇𝐂𝐎𝐃𝐄0\x005
RenderPlain 적용 후에도 동일
```

여기서 `\x00`은 실제 NUL 바이트를 읽기 쉽게 표기한 것입니다. 숫자 `5` 이외의 원래 내용이 내부 표식으로 대체되고, NUL이 새로 생깁니다.

`mathbf`, `mathbb`, `mathcal`, `mathfrak`의 네 글꼴 명령과 다음 네 인자를 조합한 **16개 중 16개**에서 NUL이 생성됐습니다. 이는 특정 조합의 재현 결과이며 전체 입력 실패율이 아닙니다.

```text
\$5
`x`
[x](y)
https://example.com␠
```

마지막 `␠`은 닫는 중괄호 전에 넣은 ASCII 공백입니다. 공백 없는 URL 사례는 URL 보호가 닫는 중괄호와 달러까지 소비해서 원문으로 남으므로 구분했습니다.

원인 경로:

1. `internal/platform/plaintext/math.go:23`부터 코드·링크·URL·이스케이프된 달러를 보호합니다.
2. `markdown_protect.go:23`은 보호된 내용을 `NUL + MATHCODE/MATHREF/MATHURL + index + NUL` 형태로 바꿉니다.
3. `latex/latex_commands.go:78`과 `latex/latex_fonts.go:20` 등이 임시 표식까지 일반 문자로 취급해 글꼴을 변환합니다.
4. `markdown_protect.go:31`의 복원은 원래 ASCII 표식만 찾으므로 바뀐 표식을 복원하지 못합니다.

입력 충돌 방지를 위해 표식 이름을 바꾸는 것만으로 해결되지 않습니다. 파서와 서식 변환이 보호된 구간을 일반 문자열로 변형하지 않아야 합니다.

### 화면 표시를 넘어 저장 실패로 이어질 수 있는 경로

합성 보호 문구로 `generationprotect.NewFromInstructionTexts`를 구성하고 실제 `validation.Outputs`를 호출했습니다. 위 출력은 일반 응답 모드와 구조화 응답 모드 모두 `error == nil`이었습니다. 실제 시스템 프롬프트나 비밀값은 사용하지 않았습니다.

```text
structured=false inputHasNUL=false outputHasNUL=true validationError=<nil>
structured=true  inputHasNUL=false outputHasNUL=true validationError=<nil>
```

관련 저장 경로는 다음과 같습니다.

- `service_structured_outputs.go:111`: 일반 답변 준비에서 `s.renderAnswerOutput(rawAnswer)`를 호출합니다.
- `answer/pipeline/pipeline.go:117`: 일반 질문이면 `output.ReplyText`를 `StageQuestionReply`에 전달한 뒤에만 전송합니다.
- `service_runtime_outbox.go:105`, `service_question_usage.go:135`: 해당 문자열을 outbox 저장소로 전달합니다.
- `usage/repository.go:199`: `staged.ReplyText`를 SQL의 일곱 번째 인자로 전달합니다. `validateStagedReply`는 공백 여부 등은 검사하지만 NUL을 제거하거나 거부하지 않습니다.
- `usage/queries/stage_reply.sql`: 일곱 번째 인자를 `question_reply_outbox.reply_text`에 삽입합니다. 세션이 이미 삭제된 예외 경로는 `[canceled]`로 대체합니다.
- `scripts/migrations/0026_question_status_dashboard.sql:38`: `reply_text`는 `TEXT NOT NULL`입니다.

PostgreSQL의 `text`를 포함한 문자열 타입은 NUL을 저장할 수 없습니다. 따라서 outbox 저장이 활성화된 일반 질문에서 이 출력이 저장 단계에 도달하면 DB 제약과 충돌합니다. **문자 생성과 합성 출력 검증 통과는 실행으로 확인했고, DB 저장 실패는 코드·스키마·DB 문서에 근거한 추론입니다. 실제 DB 쿼리나 운영 장애를 재현하지 않았습니다.** [PostgreSQL 문자열 타입](https://www.postgresql.org/docs/current/datatype-character.html)

## 행렬의 차원과 빈 칸이 구별되지 않음 — P1

`RenderMath`에서 다음 세 쌍은 각각 동일한 문자열이 됩니다.

```text
1행 2열: $\begin{pmatrix}a&b\end{pmatrix}$
1행 1열: $\begin{pmatrix}a b\end{pmatrix}$
공통 출력: ( a b )

2행 1열: $\begin{pmatrix}a\\b\end{pmatrix}$
1행 1열: $\begin{pmatrix}a | b\end{pmatrix}$
공통 출력: ( a | b )

빈 칸을 포함한 2행 2열: $\begin{pmatrix}&1\\0&\end{pmatrix}$
2행 1열: $\begin{pmatrix}1\\0\end{pmatrix}$
공통 출력: ( 1 | 0 )
```

첫 쌍의 두 번째 행렬은 곱 하나가 든 단일 셀입니다. 열 경계를 수식 내부 공백과 구분할 수 없으며 빈 칸도 사라집니다. 원문을 보지 않으면 차원을 복원할 수 없습니다.

원인: `latex/latex_environments.go:71`은 셀을 공백 하나로 연결하고 `:45`는 행을 ` | `로 연결합니다. `latex_expression.go:75`의 공백 정리까지 거치면서 빈 셀의 공백도 합쳐집니다. 앞선 중첩 환경의 미지원과는 별개로, 지원하는 평범한 행렬의 구조 손상입니다.

## LaTeX 주석이 식의 일부로 출력됨 — P1

```text
입력:
\[1 % +100
+1=2\]

RenderMath 출력: \n1 % + 100 + 1 = 2\n
```

`%` 뒤 같은 줄은 주석이므로 식에 `+100`을 포함하면 안 됩니다. 주석을 지원하지 않는다면 식 전체를 원문으로 보존해야 합니다. 현재는 주석 내용까지 식으로 처리하고 구분자를 제거합니다.

원인: `latex/latex_expression.go:89`의 `atom`은 `%`를 특수 문법으로 처리하거나 거부하지 않습니다. `\%` 대조 입력은 퍼센트 기호로 변환됐습니다. MathJax 공식 소스의 `Comment`는 줄 끝까지 건너뜁니다. [MathJax BaseMethods.ts](https://raw.githubusercontent.com/mathjax/MathJax-src/master/ts/input/tex/base/BaseMethods.ts)

`a~b`의 `~`도 줄바꿈 방지 공백으로 해석하지 않고 그대로 출력합니다. 이는 같은 특수 문자 처리 범위의 추가 누락이며 주석보다 영향이 작습니다.

## 수식 단계가 보존한 코드를 일반채팅 단계가 손상함 — P1

```text
입력:
~~~tex
**literal**
[x](https://example.com)
~~~

RenderMath: 입력 전체 보존
RenderPlain(RenderMath(...)):
~~~tex
𝗹𝗶𝘁𝗲𝗿𝗮𝗹
x( https://example.com )
~~~
```

변환기 앞부분의 코드 보호를 고쳐도 해결되지 않는 별도 소유 경로입니다. 일반채팅 어댑터가 사용하는 shared-go의 `pkg/kakaoformat/code.go`에는 닫힌 triple-backtick 위주의 정규식과 한 줄 single-backtick 정규식이 남아 있습니다.

같은 후속 손상을 실행으로 확인한 범위:

- 최상위 tilde 코드 블록
- 닫히지 않은 backtick 코드 블록
- 들여쓰기 코드 블록
- 여러 줄에 걸친 inline code
- 내부에 단일 backtick을 포함하는 double-backtick code span

일반적인 닫힌 triple-backtick 블록은 본문을 보존하는 대조 결과였습니다. `RenderKakao`도 위 사례 대부분을 보호하지만 실제 일반채팅 어댑터는 `RenderPlain`을 사용하므로 이를 대신 검증하면 문제를 놓칩니다. 코드 구간 문법은 [CommonMark](https://spec.commonmark.org/0.31.2/#code-spans)를 기준으로 확인했습니다.

## 텍스트 첨자·지수에서 단어 사이 공백이 사라짐 — P2

```text
$x^{\text{a b}}$  → xᵃᵇ
$x^{\text{ab}}$   → xᵃᵇ

$x_{\text{a e}}$  → xₐₑ
$x_{\text{ae}}$   → xₐₑ
```

수식 서식용 공백과 `\text` 안의 의미 있는 공백을 구별하지 않습니다. `latex/latex_scripts.go:78`이 매핑 전에 공백을 전부 삭제하기 때문입니다. 매핑할 수 없는 문자가 들어간 `x_{\text{a b}}`는 우연히 `x_(a b)`로 보존되므로 인자에 들어간 문자에 따라 동작도 다릅니다.

## 일반 설명문을 수식으로 오인해 식별자를 바꿈 — P2

```text
입력:
[
변수 foo_bar와 \alpha를 사용
]

RenderMath 출력:
변수 foo_(b)ar와 α를 사용
```

위 출력 앞뒤에는 개행이 추가됩니다. 대괄호를 제거하는 것뿐 아니라 설명문의 변수 이름을 바꿉니다. `NormalizeLooseDisplayMathBlocks`는 명령 존재와 `parseMath` 성공 여부만 보고 후보를 확정하며, 한국어 문장이나 일반 식별자를 보호하는 판정은 없습니다.

일반 괄호 경로의 문장 판정도 영문 세 글자 이상 또는 비그리스권 비ASCII 문자를 기준으로 합니다. `(id_a id_b \alpha)`는 `(idₐ id_(b) α)`가 되지만 `(foo_bar \alpha)`는 `(foo_bar α)`로 보존됩니다. 이는 앞선 실패 식의 부분 변환과 다른 문제로, 수식이 아닌 원문을 처음부터 수식이라고 판단합니다.

## 연산자·문자와 숫자 글꼴의 구별이 사라짐 — P2

```text
\sum  → Σ    \Sigma → Σ
\prod → Π    \Pi    → Π
\mathbf{0} → 0     0 → 0
```

합·곱 연산자와 그리스 문자의 구별을 잃습니다. `namedMathValues`의 연산자 값이 `latexSymbols`의 문자 값과 같기 때문입니다. 일반적인 연산자 기호는 각각 `∑`, `∏`이며 MathJax 공식 매핑도 문자 `Σ`, `Π`와 구분합니다. [MathJax BaseMappings.ts](https://raw.githubusercontent.com/mathjax/MathJax-src/master/ts/input/tex/base/BaseMappings.ts)

`mapLatexMathBold`는 ASCII 영문자만 바꾸므로 숫자의 굵기 정보는 제거합니다. 벡터의 영 원소 등을 굵은 숫자로 구별한 식에서는 의미가 모호해질 수 있습니다. 대조 입력 `\mathbf{x}`와 `x`는 각각 `𝐱`, `x`로 구분됐습니다.

## 앞선 문제의 추가 영향: 표에서 다른 셀 내용까지 사라짐

이 항목은 앞선 조사 4·6번의 조합이며 별도 독립 원인으로 세지 않습니다.

```text
입력:
| expr | meaning |
| --- | --- |
| $\|x\|$ | norm |

RenderMath:
| expr | meaning |
| --- | --- |
| |x| | norm |

RenderPlain(RenderMath(...)):
【expr】
    《1》
-------------------------
【meaning】
    《1》 x
-------------------------
```

노름 구분자가 표 구분자로 재해석되면서 식과 설명의 열이 어긋나고 `norm`이 출력에서 사라집니다. 분수와 `half`를 넣은 대조 행은 두 값을 정상 보존했습니다. 이스케이프한 pipe를 셀 내용으로 사용하는 것은 GFM 표에서 허용됩니다. [GFM tables](https://github.github.com/gfm/#tables-extension-)

기존 문제의 다른 파생 사례로, 표시 수식의 `\text{# title}`이 일반채팅에서 제목 `【title】`로 바뀌고, `\text{https://example.com}`은 URL 보호가 수식의 닫는 부분까지 소비해 변환되지 않습니다. 후자는 URL 뒤 공백 하나로 동작이 달라집니다.

추가로 `cases`의 `\text{otherwise}` 앞에 `if`를 삽입하는 표현 문제, 구분자 없는 행렬 환경 뒤의 `^2`만 원문으로 남기는 추출 범위 문제를 확인했습니다. 위 의미·원문 손상보다 우선순위가 낮습니다.

## 검증 결과와 한계

이번에는 입력 쌍 비교와 단계별 출력 비교를 추가했습니다. 행렬·텍스트 첨자·연산자·굵은 숫자의 **8개 입력 쌍에서 서로 다른 내용이 같은 출력으로 합쳐졌고**, 굵은 문자 대조 쌍은 구별됐습니다. 선택한 입력에 대한 관찰이며 모든 충돌을 찾았다는 의미는 아닙니다.

기존 검사 결과:

```text
shared-go: go test ./pkg/kakaoformat -count=1 -timeout=60s
  통과

chat-bot-go-kakao:
go test ./internal/bot/answer/validation ./internal/bot/generationprotect -count=1 -timeout=60s
  generationprotect 통과, validation은 [no test files]
```

출력 검증의 두 모드는 별도 임시 실행기로 호출했습니다. 운영 DB·로그·비밀값은 읽지 않았으며 DB 서비스 시작, 실제 발송, 배포, 구현·테스트 코드 변경은 하지 않았습니다. 성능 실험과 추가 퍼징도 이번 범위에는 포함하지 않았습니다.

우선순위는 NUL 생성 차단과 저장 경로의 회귀 확인, 수식의 구조·의미 보존, 실제 일반채팅 후속 변환의 코드·표 보호 순입니다. 문자열 끝에서 NUL만 삭제하면 내부 표식이나 이미 손상된 수식은 그대로 남으므로 충분한 해결이 아닙니다.

## 조합 재현 실행기

아래 코드는 현재 현상을 출력합니다. 테스트 통과나 DB 저장 성공을 주장하는 실행기가 아닙니다.

```go
package main

import (
    "fmt"
    "strings"

    "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
    "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/validation"
    "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
    "github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

func main() {
    leaked, total := 0, 0
    for _, font := range []string{"mathbf", "mathbb", "mathcal", "mathfrak"} {
        for _, body := range []string{`\$5`, "`x`", `[x](y)`, "https://example.com "} {
            input := `$\` + font + `{` + body + `}$`
            total++
            if strings.ContainsRune(plaintext.RenderMath(input), 0) {
                leaked++
            }
        }
    }
    fmt.Printf("NUL grid: %d/%d\n", leaked, total)

    protection, err := generationprotect.NewFromInstructionTexts("Explain mathematical expressions accurately and preserve the user's original code examples without changes. Keep answers concise and clear.")
    if err != nil {
        panic(err)
    }
    source := `$\mathbf{\$5}$`
    reply := plaintext.RenderMath(source)
    for _, structured := range []bool{false, true} {
        err := validation.Outputs(protection, contracts.AnswerOutput{ReplyText: reply, StorageText: source}, structured)
        fmt.Printf("structured=%v inputNUL=%v outputNUL=%v error=%v\n",
            structured, strings.ContainsRune(source, 0), strings.ContainsRune(reply, 0), err)
    }

    for _, pair := range []struct{ name, a, b string }{
        {"matrix columns", `$\begin{pmatrix}a&b\end{pmatrix}$`, `$\begin{pmatrix}a b\end{pmatrix}$`},
        {"matrix rows", `$\begin{pmatrix}a\\b\end{pmatrix}$`, `$\begin{pmatrix}a | b\end{pmatrix}$`},
        {"empty cells", `$\begin{pmatrix}&1\\0&\end{pmatrix}$`, `$\begin{pmatrix}1\\0\end{pmatrix}$`},
        {"sup text", `$x^{\text{a b}}$`, `$x^{\text{ab}}$`},
        {"sub text", `$x_{\text{a e}}$`, `$x_{\text{ae}}$`},
        {"sum", `$\sum$`, `$\Sigma$`},
        {"prod", `$\prod$`, `$\Pi$`},
        {"bold number", `$\mathbf{0}$`, `$0$`},
        {"bold letter control", `$\mathbf{x}$`, `$x$`},
    } {
        a, b := plaintext.RenderMath(pair.a), plaintext.RenderMath(pair.b)
        fmt.Printf("pair=%s same=%v a=%q b=%q\n", pair.name, a == b, a, b)
    }

    for _, input := range []string{
        "\\[1 % +100\n+1=2\\]",
        "[\n변수 foo_bar와 \\alpha를 사용\n]",
        "~~~tex\n**literal**\n[x](https://example.com)\n~~~",
        "```tex\n**literal**\n[x](https://example.com)",
        "    **literal**\n    [x](https://example.com)",
        "`**literal**\n[x](https://example.com)`",
        "``a` ~~literal~~ [x](https://example.com)``",
        "```tex\n**literal**\n[x](https://example.com)\n```",
        "| expr | meaning |\n| --- | --- |\n| $\\|x\\|$ | norm |",
        "| expr | meaning |\n| --- | --- |\n| $\\frac12$ | half |",
    } {
        math := plaintext.RenderMath(input)
        fmt.Printf("input=%q\nmath=%q\nplain=%q\n", input, math, plaintext.RenderPlain(math))
    }
}
```

저장소 루트에서 문서의 코드를 추출해 실행합니다. 생성한 임시 파일만 제거합니다.

```sh
probe_dir=$(mktemp -d ./latex-audit-XXXXXX)
trap 'rm "$probe_dir/main.go"; rmdir "$probe_dir"' EXIT
awk '/^```go$/{active=1;next} active && /^```$/{exit} active' \
  docs/current/reviews/2026-09-07-latex-markdown-composition-audit.md > "$probe_dir/main.go"
go run "$probe_dir/main.go"
```
