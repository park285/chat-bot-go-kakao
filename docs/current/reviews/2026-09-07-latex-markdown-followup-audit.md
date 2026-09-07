# LaTeX 변환기 후속 상세 조사

검토일: 2026-09-07. 대상 커밋: `d3af602c94869008270c8e759fd00ffd676d71cb`.
사용자가 제시한 사다리타기 답변의 `\to` 누락에서 범위를 넓혀, 수식 의미·원문 보존·Markdown 경계·답변 전송 경로를 조사했습니다. 운영 장애 빈도를 측정한 결과는 아닙니다.

이 문서는 수정 전 조사 기록입니다. 후속 구현과 현재 전송 경로(`RenderMathMarkdown`)의 검증은 [수정 검증 기록](2026-09-07-latex-composition-fix-validation.md)을 참조하십시오.

## 결론과 범위

`\to` 외에도 의미 손상과 원문 보존 실패를 재현했습니다. 아래 12개 항목은 원인별로 묶은 조사 결과이며, 서로 독립적인 장애 건수나 전체 입력의 실패율을 뜻하지 않습니다. 지원하지 않는 명령·중첩 환경은 별도로 기록했습니다.

판단 기준은 `DEC-20260907-latex-markdown-semantic-preservation`과 코드의 의미·원문 보존 계약입니다. [이전 보완 검증](2026-09-07-latex-markdown-remediation-validation.md)은 당시 재현 사례에 대한 검증으로 유효하지만, 이번 입력까지 안전하다는 근거는 아닙니다. 이 조사에서 결정 상태를 변경하지 않았습니다.

일반 답변에는 `internal/app/bot_builder_options.go:54`의 `RenderMath`가 적용됩니다. 방별 전송 어댑터가 활성화된 일반채팅은 `internal/app/bot_builder_reply.go:37`에서 `RenderPlain`을 추가 적용하며, 오픈채팅은 수식 변환 결과를 Markdown 전송에 넘깁니다. `RenderKakao`의 로컬 출력도 비교했지만, 이것을 모든 일반 답변의 실제 호출 경로로 간주하지 않았습니다.

실행 환경은 Go 1.27.1, linux/amd64입니다. `go list -m`으로 확인한 shared-go는 릴리스 캐시가 아닌 `/home/kapu/work/iris-stack/shared-go`의 워크스페이스 소스입니다. 실제 배포 버전·전송 성공·KakaoTalk 앱 화면은 확인하지 않았습니다.

## 1. 인접한 분수가 다른 숫자로 합쳐짐 — P1

`RenderMath`와 `RenderLaTeX`, 후속 평문 변환에서 동일하게 재현됩니다.

```text
입력: $\frac{1}{2}\frac{3}{4}$
출력: 1/23/4

입력: $2\frac{3}{4}$
출력: 23/4
```

첫 입력의 두 분수 경계가 사라져 `2`와 `3`이 `23`으로 합쳐집니다. 두 번째 입력도 원래 분수 앞의 `2`가 분자와 합쳐집니다. 분수 내부의 분모 괄호만으로는 해결되지 않습니다.

원인: `latex/latex_commands.go:61`은 분수를 단순 문자열로 만들고, `latex/latex_expression.go:68`의 `sequence`는 인접 항을 구분 없이 연결합니다. 분수와 주변 항 사이의 경계를 보존해야 합니다. 예를 들어 첫 입력은 `(1/2) · (3/4)`처럼 표현할 수 있습니다.

## 2. 근호 차수의 의미 손상과 내부 파싱 누락 — P1

```text
입력: $\sqrt[2]{9}=3$
출력: 2√(9) = 3

입력: $\sqrt[n+1]{x}$
출력: n+1√(x)

입력: $\sqrt[\frac{1}{2}]{x}$
출력: \frac{1}{2}√(x)

입력: $\sqrt[\unknown{n}]{x}$
출력: \unknown{n}√(x)

입력: $\sqrt[\sqrt[3]{n}]{x}$
출력: \sqrt[3√(n)]x
```

명시적 2차 근호조차 차수 `2`를 일반 크기의 계수처럼 출력합니다. 내부 명령을 해석하지 않으며, 미지원 명령이 있어도 바깥 구분자를 제거합니다. 중첩 차수는 첫 `]`에서 끊어 나머지 식까지 손상시킵니다.

원인: `latex/latex_commands.go:146`의 `sqrt`가 `strings.IndexByte(..., ']')`로 차수를 읽고, `3`·`4` 이외의 값은 그대로 `√` 앞에 붙입니다. 차수도 중첩을 해석하고 실패 여부를 식 전체에 전달해야 합니다.

## 3. 장식이 전체 식에서 마지막 문자로 축소됨 — P1

```text
입력: $\overline{a+b}$
출력: a + b̄

입력: $\vec{AB}$
출력: AB⃗
```

전체 식이나 기호열에 적용한 윗줄·화살표가 마지막 문자에만 붙습니다. `a+b` 전체의 윗줄과 `b`만의 윗줄은 구별되어야 합니다.

원인: `latex/latex_commands.go:88`에서 인자 문자열의 끝에 결합 문자 하나를 추가합니다. 기존 `latex/latex_test.go`의 decorations fixture도 `\overline{AB}`를 `AB̄`로 기대하므로, 현재 테스트 통과가 이 의미 보존을 보장하지 않습니다. 복합 인자는 적용 범위가 드러나는 표현이 필요합니다.

## 4. 노름의 이중 세로선이 단일 세로선으로 바뀜 — P1

```text
입력: $\|x\|$
출력: |x|

입력: $\left\|x\right\|$
출력: |x|
```

노름 등에 사용하는 `‖x‖`와 `|x|`의 구별을 잃습니다. `\|`가 이중 세로선이라는 문법 근거는 MathJax 공식 소스의 delimiter mapping에서도 확인됩니다. [MathJax BaseMappings.ts](https://raw.githubusercontent.com/mathjax/MathJax-src/master/ts/input/tex/base/BaseMappings.ts)

원인: `latex/latex_commands.go:127`의 `escapedSymbol`이 `\|`도 입력의 한 글자 `|` 그대로 반환합니다. `delimiter`도 이 함수에 위임합니다.

## 5. 인용문·목록 안 코드 블록의 원문이 변환됨 — P1

`RenderMath`에서 다음과 같이 재현됩니다.

```text
입력:
> ~~~tex
> $\frac12$
> ~~~

출력:
> ~~~tex
> 1/2
> ~~~
```

목록의 `- ~~~tex`와 두 칸 들여쓴 본문에서도 같은 문제가 있습니다. 인용문의 backtick fence는 여는 표식 3개·닫는 표식 4개일 때도 본문이 변환됩니다. 인용·목록 컨테이너 내부의 fenced code 및 더 긴 닫는 fence는 유효한 Markdown입니다. [CommonMark fenced code blocks](https://spec.commonmark.org/0.31.2/#fenced-code-blocks)

원인: `literals.go:12`의 fence 검색은 선행 공백만 제거하고 `>`·목록 접두사를 해석하지 않습니다. 같은 폭의 backtick 쌍 일부가 inline-code 보호로 우연히 보존되는 경우는 있으나, 컨테이너 내부의 코드 블록 인식으로 볼 수 없습니다. 최상위 `~~~tex` 대조 입력은 정상 보존됐습니다.

## 6. 수식과 Markdown의 경계가 양쪽 방향으로 무너짐 — P1

```text
입력: $\text{[x](y)}$
RenderMath: [x](y)
RenderPlain(RenderMath(...)): x( y )

입력: $\text{~~x~~}$
RenderMath: ~~x~~
RenderPlain(RenderMath(...)): x̶

입력: $[a](x_q)$
RenderLaTeX: [a](x_(q))
RenderMath: [a](x_q)
RenderPlain(RenderMath(...)): a( x_q )
```

변환된 수식의 문자 내용이 후속 단계에서 링크·취소선으로 재해석됩니다. 반대 방향으로는 수식 내부의 `[a](x_q)`를 링크로 오인해 `x_q`를 수식 파싱에서 제외합니다. 후자의 입력은 대괄호와 괄호를 사용한 식이며 Markdown 링크로 바꾸면 기호가 사라집니다.

원인: `math.go:26`은 수식 경계를 확정하기 전에 링크 목적지를 보호합니다. 또한 `RenderMath`가 반환할 때 수식 구간 정보가 사라져 `RenderPlain`이나 `RenderMarkdown`이 일반 Markdown으로 다시 처리합니다. 단계의 함수 분리만으로 구간의 의미 보존이 해결되지 않은 사례입니다. 일반채팅 어댑터가 활성화된 경로의 로컬 변환 결과는 확인했으며, 오픈채팅의 최종 화면은 미확인입니다.

## 7. 참조형 링크의 상대 주소가 변함 — P2

```text
입력: [ref]: /$x^2$/file
출력: [ref]: /x²/file
```

일반 본문이 아닌 링크 목적지가 바뀝니다. `[link][ref]`를 뒤에 붙여도 동일합니다. `https://example.com/$x^2$/file`을 쓰는 대조 입력은 보존됐습니다. 참조형 상대 주소 정의는 유효한 Markdown입니다. [CommonMark link reference definitions](https://spec.commonmark.org/0.31.2/#link-reference-definitions)

원인: `links.go`는 `[label](destination)` 형태만 검색합니다. `math.go:13`의 별도 URL 보호는 `http://`와 `https://`만 인식하므로 상대 주소의 참조 정의는 어느 쪽에서도 보호되지 않습니다. 참조 링크를 표시용 링크로 렌더링하는 기능과 별개로, 주소 원문은 유지해야 합니다.

## 8. 금액 보호가 정상 수식을 건너뛰거나 수식 시작을 소비함 — P2

```text
입력: $\frac12$.
출력: $\frac12$.

입력: $x^2 $
출력: $x^2 $

입력: $x^2$와 $y^2$2개
출력: x²와 $y^2$2개

입력: 가격 $5, 수식 $\frac12$
출력: 가격 $5, 수식 $\frac12$
```

첫 식의 마침표 하나만으로 변환이 누락됩니다. 닫는 달러 직전 공백과 직후 숫자도 같은 판단에 걸립니다. 마지막 입력에서는 금액의 `$`부터 실제 수식의 여는 `$`까지를 후보 하나로 소비해서 실제 수식을 놓칩니다.

원인: `math.go:51`의 비중첩 정규식 매칭과 `math.go:59`의 후행 숫자·마침표·내부 끝 공백 검사입니다. `RenderLaTeX("$x^2 $")` 자체는 `x²`로 정상 변환됐으므로 공백 사례의 원인은 명령 파서가 아닙니다. 금액 대조 입력은 유지하면서 수식 경계를 판정해야 합니다.

## 9. 실패한 느슨한 수식 블록이 부분 변환됨 — P2

```text
입력:
[
(\frac12)+\unknown{x}
]

출력:
[
(1/2)+\unknown{x}
]
```

`loose_latex.go:42`에서 블록 전체의 해석이 실패해 원문을 유지하더라도, `math.go:42`의 일반 괄호 변환이 그 내부에 다시 적용됩니다. 정식 `$...$`나 `\[...\]`의 미지원 식은 보호되는 대조 사례와 다릅니다. 사다리 예시에서 `\dots`만 변환되고 `\to`가 남는 현상도 이 경로와 연결됩니다.

## 10. 불완전한 문법을 성공으로 처리함 — P2

```text
입력: $\left(x+1$
출력: (x + 1

입력: $x+1\right)$
출력: x + 1)

입력: $x^{}^2$
출력: x²
```

`RenderLaTeX`는 불완전한 식을 원문으로 돌려준다는 계약이 있으나, 짝 없는 `\left`·`\right`를 검증하지 않습니다. 빈 첫 지수 뒤에 두 번째 지수가 있어도 통과합니다.

원인: `latex_commands.go:101`은 구분자 한 개만 읽고 짝 상태를 보관하지 않습니다. `latex_scripts.go:35`는 지수 등장 여부를 별도 상태가 아니라 변환 결과가 빈 문자열인지로 판단합니다. 반면 `$\frac{1}{2$`처럼 닫히지 않은 중괄호는 원문 보존됐습니다.

## 11. 수식 내부 이스케이프가 평문에 남음 — P2

```text
입력: $x+\$+y$
RenderLaTeX: x + $ + y
RenderMath: x + \$ + y

입력: $\text{A\&B}$
출력: A\&B
```

첫 사례는 `math.go:28`의 달러 보호가 수식 밖과 안을 구별하지 않아, 파서가 처리할 `\$`를 나중에 원문 그대로 복원하기 때문입니다. 둘째는 `latex_commands.go:69`가 `\text` 내용을 `rawGroup`으로 읽고 이스케이프를 해석하지 않기 때문입니다. 전체 text-mode 지원과는 별개로, 변환된 평문에 원래 문법용 역슬래시가 남습니다.

## 12. 내부 임시 표식과 입력 문자열이 충돌함 — P3

NUL 문자를 `\x00`으로 표기하면 다음과 같습니다.

```text
입력: 원문 \x00MATHCODE0\x00와 `$x$`
출력: 원문 `$x$`와 `$x$`
```

원인: `markdown_protect.go:23`은 입력과의 충돌 검사 없이 `NUL + kind + index + NUL` 표식을 만들고, `Restore`는 입력에 원래 있던 동일 문자열까지 치환합니다. 이는 합성 NUL 입력의 로컬 함수 재현이며, 운영 입력에서 NUL이 유입되는지 또는 실제 발생하는지는 조사하지 않았습니다. 일반 수식의 의미 손상보다 우선순위가 낮습니다.

후속 조사에서는 **입력에 NUL이 없는 `\mathbf{\$5}`에서도 글꼴 변환이 임시 표식을 손상시켜 NUL을 새로 생성하는 별도 P1 문제**를 확인했습니다. 위 합성 입력 충돌의 범위를 이 현상에 적용하면 안 됩니다. [조합·저장 경로 추가 조사](2026-09-07-latex-markdown-composition-audit.md)를 참조하십시오.

## 별도 지원 범위

실행으로 원문 보존을 확인한 미지원 명령은 `\to`, `\lim`, `\implies`, `\iff`, `\lvert`·`\rvert`, `\colon`, `\mathrm`입니다. `\lim`은 내부 화살표를 지원되는 `\rightarrow`로 바꾸어도 변환되지 않았습니다. 이들은 MathJax 공식 명령 목록에도 있는 문법이지만, 외부 지원 목록을 이 저장소의 전체 구현 의무로 해석하지는 않습니다. [MathJax 지원 명령](https://docs.mathjax.org/en/latest/input/tex/macros/index.html)

동일한 `pmatrix`를 중첩한 식도 원문으로 남습니다. `latex_environments.go:18`은 같은 이름의 첫 `\end`를 닫는 위치로 선택하므로 중첩 깊이를 구분하지 못합니다. 이 사례는 의미를 손상시키는 변환과 구분해야 합니다.

`\boxed{...}`가 `[...]`로 출력되는 것은 현재 명시적 표현입니다. 첫 사다리 수식의 `[C(n, 2) = ...]`만 보고 이를 미처리된 구분자로 단정할 수 없습니다.

## 검증과 남은 한계

실행한 기존 검사:

```sh
go test ./internal/platform/plaintext/... -count=1 -timeout=60s
go test ./internal/app ./internal/bot -run 'TestAnswerMathRenderingBeforeRoomTransport|TestRoomAwareMarkdownAdapter|TestServiceRendersMathAndPreservesMarkdownAndStoredAnswer' -count=1 -timeout=60s
```

두 검사 모두 통과했습니다. 별도의 임시 Go 실행기로 `RenderLaTeX`, `RenderMath`, `RenderKakao`, `RenderPlain(RenderMath(...))`의 실제 출력을 비교해 위 현상을 확인했습니다. 기존 테스트 통과와 새 재현에서 발견한 결함은 모순되지 않습니다. 특히 기존 퍼징은 출력 길이와 최상위 미지원 명령의 보존 등을 검사하며, 분수 경계·근호 차수·복합 장식의 수학적 동치까지 검사하지 않습니다.

성능에 대한 새로운 부하 실험, 새 퍼징, 전체 저장소 검사, 운영 로그·DB·원본 생성 응답 조회, 실제 KakaoTalk 화면 확인은 수행하지 않았습니다. 이번 변경은 이 조사 문서뿐이며 구현·테스트 파일·의존성·설정·배포에는 손대지 않았습니다.

우선 수정할 범위는 분수 경계·근호·장식·노름의 의미 보존과 코드·수식·Markdown 경계입니다. 그다음 금액 경계·실패 식 보존·이스케이프를 보완하고, 필요한 명령을 실제 입력 근거에 따라 추가하는 편이 타당합니다. 단순 치환 목록 추가만으로는 위 문제를 해결할 수 없습니다.

## 주요 결과 재현용 실행기

아래 실행기는 기대값을 통과시키는 테스트가 아니라 현재 출력을 확인하는 도구입니다. 수정을 적용한 뒤에는 출력이 달라져야 합니다.

```go
package main

import (
    "fmt"

    "github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
    "github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
)

func main() {
    for _, input := range []string{
        `$\frac12\frac34$`,
        `$2\frac34$`,
        `$\sqrt[2]{9}=3$`,
        `$\sqrt[\unknown{n}]{x}$`,
        `$\sqrt[\sqrt[3]{n}]{x}$`,
        `$\overline{a+b}$`,
        `$\|x\|$`,
        "> ~~~tex\n> $\\frac12$\n> ~~~",
        "- ~~~tex\n  $\\frac12$\n  ~~~",
        `$\text{[x](y)}$`,
        `$\text{~~x~~}$`,
        `$[a](x_q)$`,
        "[ref]: /$x^2$/file\n\n[link][ref]",
        `$\frac12$.`,
        `$x^2 $`,
        `가격 $5, 수식 $\frac12$`,
        "[\n(\\frac12)+\\unknown{x}\n]",
        `$\left(x+1$`,
        `$x^{}^2$`,
        `$x+\$+y$`,
        `$\text{A\&B}$`,
        "원문 \x00MATHCODE0\x00와 `$x$`",
        `$a\to b$`,
        "~~~tex\n$\\frac12$\n~~~",
        `$\unknown{x}+\alpha$`,
    } {
        fmt.Printf("input=%q\nlatex=%q\nmath=%q\nplain=%q\n\n",
            input, latex.RenderLaTeX(input), plaintext.RenderMath(input),
            plaintext.RenderPlain(plaintext.RenderMath(input)))
    }
}
```

저장소 루트에서 다음과 같이 실행할 수 있습니다. 임시 디렉터리를 저장소 내부에 두는 이유는 Go의 `internal` import 제한 때문입니다. 생성한 임시 파일만 제거합니다.

```sh
probe_dir=$(mktemp -d ./latex-audit-XXXXXX)
trap 'rm "$probe_dir/main.go"; rmdir "$probe_dir"' EXIT
awk '/^```go$/{active=1;next} active && /^```$/{exit} active' \
  docs/current/reviews/2026-09-07-latex-markdown-followup-audit.md > "$probe_dir/main.go"
go run "$probe_dir/main.go"
```
