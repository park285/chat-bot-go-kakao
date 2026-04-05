//nolint:nlreturn,wsl_v5 // upstream helper parity를 위해 단계별 변환을 인접하게 유지한다.
package plaintext

import (
	"regexp"
	"strings"
)

var (
	reLatexDisplayWrap = regexp.MustCompile(`(?s)\$\$(.+?)\$\$|\\\[(.+?)\\\]`)
	reLatexInlineWrap  = regexp.MustCompile(`\$(.+?)\$|\\\((.+?)\\\)`)
	reLatexAlignEnv    = regexp.MustCompile(`(?s)\\begin\{align\*?\}\s*(.*?)\s*\\end\{align\*?\}`)
	reLatexGatherEnv   = regexp.MustCompile(`(?s)\\begin\{gather\*?\}\s*(.*?)\s*\\end\{gather\*?\}`)
	reLatexCasesEnv    = regexp.MustCompile(`(?s)\\begin\{cases\}\s*(.*?)\s*\\end\{cases\}`)
	reLatexPMatrixEnv  = regexp.MustCompile(`(?s)\\begin\{pmatrix\}\s*(.*?)\s*\\end\{pmatrix\}`)
	reLatexBMatrixEnv  = regexp.MustCompile(`(?s)\\begin\{bmatrix\}\s*(.*?)\s*\\end\{bmatrix\}`)
	reLatexTextColor   = regexp.MustCompile(`\\textcolor\{[^}]+\}\{([^}]*)\}`)
	reLatexText        = regexp.MustCompile(`\\text\{([^}]*)\}`)
	reLatexOperator    = regexp.MustCompile(`\\operatorname\{([^}]*)\}`)
	reLatexLimit       = regexp.MustCompile(`\\(sum|prod)_\{([^}]*)\}\^\{([^}]*)\}`)
	reLatexIntegral    = regexp.MustCompile(`\\(o?int)(?:_([A-Za-z]))?`)
	reLatexSubBraced   = regexp.MustCompile(`_\{([^}]*)\}`)
	reLatexSubSingle   = regexp.MustCompile(`_([A-Za-z0-9+\-=()])`)
	reLatexSupBraced   = regexp.MustCompile(`\^\{([^}]*)\}`)
	reLatexSupSingle   = regexp.MustCompile(`\^([A-Za-z0-9+\-=()])`)
	reLatexFont        = regexp.MustCompile(`\\(mathbf|mathbb|mathcal|mathfrak)\{([^}]*)\}`)
	reLatexDecoration  = regexp.MustCompile(`\\(overline|widehat|widetilde|vec|bar|dot|ddot|hat|tilde)\{([^}]*)\}`)
	reLatexBoxed       = regexp.MustCompile(`\\boxed\{([^}]*)\}`)
	reLatexLineBreak   = regexp.MustCompile(`\\\\`)
	reLatexWhitespace  = regexp.MustCompile(`\s+`)
	reLatexOperators   = regexp.MustCompile(`\s*([+\-=<>≤≥≈≠×÷·∫∮ΣΠ→←↔⇒⇐⟺∪∩∈∉⊂⊃⊆⊇])\s*`)
)

var latexSymbolReplacer = strings.NewReplacer(
	`\alpha`, "α",
	`\beta`, "β",
	`\gamma`, "γ",
	`\Gamma`, "Γ",
	`\delta`, "δ",
	`\Delta`, "Δ",
	`\epsilon`, "ε",
	`\theta`, "θ",
	`\Theta`, "Θ",
	`\lambda`, "λ",
	`\Lambda`, "Λ",
	`\mu`, "μ",
	`\pi`, "π",
	`\Pi`, "Π",
	`\sigma`, "σ",
	`\Sigma`, "Σ",
	`\phi`, "φ",
	`\Phi`, "Φ",
	`\omega`, "ω",
	`\Omega`, "Ω",
	`\times`, "×",
	`\cdot`, "·",
	`\pm`, "±",
	`\mp`, "∓",
	`\div`, "÷",
	`\neq`, "≠",
	`\leq`, "≤",
	`\geq`, "≥",
	`\le`, "≤",
	`\ge`, "≥",
	`\approx`, "≈",
	`\rightarrow`, "→",
	`\leftarrow`, "←",
	`\leftrightarrow`, "↔",
	`\Rightarrow`, "⇒",
	`\Leftarrow`, "⇐",
	`\Leftrightarrow`, "⟺",
	`\infty`, "∞",
	`\partial`, "∂",
	`\nabla`, "∇",
	`\forall`, "∀",
	`\exists`, "∃",
	`\in`, "∈",
	`\notin`, "∉",
	`\subseteq`, "⊆",
	`\supseteq`, "⊇",
	`\subset`, "⊂",
	`\supset`, "⊃",
	`\cup`, "∪",
	`\cap`, "∩",
	`\therefore`, "∴",
	`\because`, "∵",
	`\left(`, "(",
	`\right)`, ")",
	`\left[`, "[",
	`\right]`, "]",
	`\left\{`, "{",
	`\right\}`, "}",
	`\left|`, "|",
	`\right|`, "|",
	`\cdots`, "…",
	`\ldots`, "…",
	`\quad`, " ",
	`\qquad`, "  ",
)

var latexSuperscriptMap = map[rune]rune{
	'0': '⁰', '1': '¹', '2': '²', '3': '³', '4': '⁴',
	'5': '⁵', '6': '⁶', '7': '⁷', '8': '⁸', '9': '⁹',
	'+': '⁺', '-': '⁻', '=': '⁼', '(': '⁽', ')': '⁾',
	'a': 'ᵃ', 'b': 'ᵇ', 'c': 'ᶜ', 'd': 'ᵈ', 'e': 'ᵉ',
	'f': 'ᶠ', 'g': 'ᵍ', 'h': 'ʰ', 'i': 'ⁱ', 'j': 'ʲ',
	'k': 'ᵏ', 'l': 'ˡ', 'm': 'ᵐ', 'n': 'ⁿ', 'o': 'ᵒ',
	'p': 'ᵖ', 'r': 'ʳ', 's': 'ˢ', 't': 'ᵗ', 'u': 'ᵘ',
	'v': 'ᵛ', 'w': 'ʷ', 'x': 'ˣ', 'y': 'ʸ', 'z': 'ᶻ',
}

var latexSubscriptMap = map[rune]rune{
	'0': '₀', '1': '₁', '2': '₂', '3': '₃', '4': '₄',
	'5': '₅', '6': '₆', '7': '₇', '8': '₈', '9': '₉',
	'+': '₊', '-': '₋', '=': '₌', '(': '₍', ')': '₎',
	'a': 'ₐ', 'e': 'ₑ', 'h': 'ₕ', 'i': 'ᵢ', 'j': 'ⱼ',
	'k': 'ₖ', 'l': 'ₗ', 'm': 'ₘ', 'n': 'ₙ', 'o': 'ₒ',
	'p': 'ₚ', 'r': 'ᵣ', 's': 'ₛ', 't': 'ₜ', 'u': 'ᵤ',
	'v': 'ᵥ', 'x': 'ₓ',
}

var latexDecorationMap = map[string]string{
	"overline":  "\u0304",
	"widehat":   "\u0302",
	"widetilde": "\u0303",
	"vec":       "\u20d7",
	"bar":       "\u0304",
	"dot":       "\u0307",
	"ddot":      "\u0308",
	"hat":       "\u0302",
	"tilde":     "\u0303",
}

var (
	latexMathbbUpper   = makeLatexFontMap("ABCDEFGHIJKLMNOPQRSTUVWXYZ", "𝔸𝔹ℂ𝔻𝔼𝔽𝔾ℍ𝕀𝕁𝕂𝕃𝕄ℕ𝕆ℙℚℝ𝕊𝕋𝕌𝕍𝕎𝕏𝕐ℤ")
	latexMathbbLower   = makeLatexFontMap("abcdefghijklmnopqrstuvwxyz", "𝕒𝕓𝕔𝕕𝕖𝕗𝕘𝕙𝕚𝕛𝕜𝕝𝕞𝕟𝕠𝕡𝕢𝕣𝕤𝕥𝕦𝕧𝕨𝕩𝕪𝕫")
	latexMathcalUpper  = makeLatexFontMap("ABCDEFGHIJKLMNOPQRSTUVWXYZ", "𝒜ℬ𝒞𝒟ℰℱ𝒢ℋℐ𝒥𝒦ℒℳ𝒩𝒪𝒫𝒬ℛ𝒮𝒯𝒰𝒱𝒲𝒳𝒴𝒵")
	latexMathcalLower  = makeLatexFontMap("abcdefghijklmnopqrstuvwxyz", "𝒶𝒷𝒸𝒹𝑒𝒻𝑔𝒽𝒾𝒿𝓀𝓁𝓂𝓃𝑜𝓅𝓆𝓇𝓈𝓉𝓊𝓋𝓌𝓍𝓎𝓏")
	latexMathfrakUpper = makeLatexFontMap("ABCDEFGHIJKLMNOPQRSTUVWXYZ", "𝔄𝔅ℭ𝔇𝔈𝔉𝔊ℌℑ𝔍𝔎𝔏𝔐𝔑𝔒𝔓𝔔ℜ𝔖𝔗𝔘𝔙𝔚𝔛𝔜ℨ")
	latexMathfrakLower = makeLatexFontMap("abcdefghijklmnopqrstuvwxyz", "𝔞𝔟𝔠𝔡𝔢𝔣𝔤𝔥𝔦𝔧𝔨𝔩𝔪𝔫𝔬𝔭𝔮𝔯𝔰𝔱𝔲𝔳𝔴𝔵𝔶𝔷")
)

// RenderLaTeX는 upstream helper 기준으로 LaTeX 표기를 읽기 쉬운 텍스트로 바꾼다.
func RenderLaTeX(input string) string {
	trimmed := strings.TrimSpace(input)
	if trimmed == "" {
		return input
	}

	text := renderLatexEnvironments(trimmed)
	text = reLatexDisplayWrap.ReplaceAllStringFunc(text, func(match string) string {
		parts := reLatexDisplayWrap.FindStringSubmatch(match)
		return renderLatexExpression(firstNonEmptyString(parts[1], parts[2]))
	})
	text = reLatexInlineWrap.ReplaceAllStringFunc(text, func(match string) string {
		parts := reLatexInlineWrap.FindStringSubmatch(match)
		return renderLatexExpression(firstNonEmptyString(parts[1], parts[2]))
	})

	if looksLikeLatexExpression(text) {
		return renderLatexExpression(text)
	}

	return strings.TrimSpace(text)
}

func renderLatexEnvironments(input string) string {
	text := reLatexAlignEnv.ReplaceAllStringFunc(input, func(match string) string {
		return renderLatexLinearEnvironment("align", reLatexAlignEnv.FindStringSubmatch(match)[1])
	})
	text = reLatexGatherEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexLinearEnvironment("gather", reLatexGatherEnv.FindStringSubmatch(match)[1])
	})
	text = reLatexCasesEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexCasesEnvironment(reLatexCasesEnv.FindStringSubmatch(match)[1])
	})
	text = reLatexPMatrixEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexMatrix("p", reLatexPMatrixEnv.FindStringSubmatch(match)[1])
	})
	return reLatexBMatrixEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexMatrix("b", reLatexBMatrixEnv.FindStringSubmatch(match)[1])
	})
}

func renderLatexLinearEnvironment(name, body string) string {
	lines := splitLatexRows(body)
	rendered := make([]string, 0, len(lines))
	for _, line := range lines {
		line = strings.TrimSpace(line)
		if line == "" {
			continue
		}

		if name == "align" {
			parts := strings.Split(line, "&")
			if len(parts) >= 2 {
				left := renderLatexExpression(strings.TrimSpace(parts[0]))
				right := renderLatexExpression(strings.TrimSpace(strings.Join(parts[1:], "&")))
				rendered = append(rendered, "│ "+left+" = "+right)
				continue
			}
		}

		rendered = append(rendered, "│ "+renderLatexExpression(strings.ReplaceAll(line, "&", "")))
	}

	return "┌─ " + name + " ─────\n\n\n" + strings.Join(rendered, "\n") + "\n└────────────"
}

func renderLatexCasesEnvironment(body string) string {
	lines := splitLatexRows(body)
	rendered := make([]string, 0, len(lines))
	for _, line := range lines {
		line = strings.TrimSpace(line)
		if line == "" {
			continue
		}

		parts := strings.Split(line, "&")
		expr := renderLatexExpression(strings.TrimSpace(parts[0]))
		if len(parts) == 1 {
			rendered = append(rendered, "│ "+expr)
			continue
		}

		cond := strings.TrimSpace(strings.Join(parts[1:], "&"))
		cond = strings.ReplaceAll(cond, `\text{if }`, "")
		rendered = append(rendered, "│ "+expr+" if "+renderLatexExpression(cond))
	}

	return "┌─ cases ─────\n\n\n" + strings.Join(rendered, "\n") + "\n└────────────"
}

func renderLatexMatrix(kind, body string) string {
	rows := splitLatexRows(body)
	renderedRows := make([]string, 0, len(rows))
	for _, row := range rows {
		row = strings.TrimSpace(row)
		if row == "" {
			continue
		}

		cells := strings.Split(row, "&")
		renderedCells := make([]string, 0, len(cells))
		for _, cell := range cells {
			renderedCells = append(renderedCells, renderLatexExpression(strings.TrimSpace(cell)))
		}
		renderedRows = append(renderedRows, strings.Join(renderedCells, " "))
	}

	open, closeMark := "(", ")"
	if kind == "b" {
		open, closeMark = "[", "]"
	}

	return open + " " + strings.Join(renderedRows, " | ") + " " + closeMark
}

func splitLatexRows(body string) []string {
	rows := reLatexLineBreak.Split(body, -1)
	for index := range rows {
		rows[index] = strings.Trim(rows[index], "\n")
	}
	return rows
}

func looksLikeLatexExpression(input string) bool {
	return strings.Contains(input, `\`) || strings.Contains(input, "^") || strings.Contains(input, "_")
}

func renderLatexExpression(input string) string {
	text := strings.TrimSpace(input)
	if text == "" {
		return ""
	}

	text = strings.ReplaceAll(text, `\displaystyle`, "")
	text = strings.ReplaceAll(text, `\dfrac`, `\frac`)
	text = reLatexBoxed.ReplaceAllString(text, "[$1]")
	text = reLatexTextColor.ReplaceAllString(text, "$1")
	text = reLatexText.ReplaceAllString(text, "$1")
	text = reLatexOperator.ReplaceAllString(text, "$1")
	text = convertLatexLimits(text)
	text = convertLatexFractions(text)
	text = convertLatexSqrt(text)
	text = convertLatexFonts(text)
	text = convertLatexDecorations(text)
	text = latexSymbolReplacer.Replace(text)
	text = convertLatexIntegrals(text)
	text = convertLatexScripts(text)
	text = cleanupLatexText(text)
	return strings.TrimSpace(text)
}

func convertLatexLimits(input string) string {
	return reLatexLimit.ReplaceAllStringFunc(input, func(match string) string {
		parts := reLatexLimit.FindStringSubmatch(match)
		symbol := "Σ"
		if parts[1] == "prod" {
			symbol = "Π"
		}

		upper := convertLatexScript(parts[3], latexSuperscriptMap)
		lower := convertLatexScript(parts[2], latexSubscriptMap)
		return symbol + "[" + upper + lower + "]"
	})
}

func convertLatexIntegrals(input string) string {
	return reLatexIntegral.ReplaceAllStringFunc(input, func(match string) string {
		parts := reLatexIntegral.FindStringSubmatch(match)
		symbol := "∫"
		if parts[1] == "oint" {
			symbol = "∮"
		}
		if strings.TrimSpace(parts[2]) == "" {
			return symbol
		}
		return symbol + parts[2]
	})
}

func convertLatexFractions(input string) string {
	for {
		index := strings.Index(input, `\frac`)
		if index == -1 {
			return input
		}

		rest := input[index+len(`\frac`):]
		numerator, consumedNumerator, ok := readLatexBracketContent(rest, '{', '}')
		if !ok {
			return input
		}

		denominator, consumedDenominator, ok := readLatexBracketContent(rest[consumedNumerator:], '{', '}')
		if !ok {
			return input
		}

		left := renderLatexExpression(numerator)
		right := renderLatexExpression(denominator)
		if strings.ContainsAny(left, "+-/ ") {
			left = "(" + left + ")"
		}
		if strings.ContainsAny(right, "+-/ ") {
			right = "(" + right + ")"
		}

		input = input[:index] + left + "/" + right + rest[consumedNumerator+consumedDenominator:]
	}
}

func convertLatexSqrt(input string) string {
	for {
		index := strings.Index(input, `\sqrt`)
		if index == -1 {
			return input
		}

		rest := input[index+len(`\sqrt`):]
		root := "√"
		if strings.HasPrefix(rest, "[") {
			value, consumed, ok := readLatexBracketContent(rest, '[', ']')
			if !ok {
				return input
			}

			switch value {
			case "3":
				root = "∛"
			case "4":
				root = "∜"
			default:
				root = value + "√"
			}
			rest = rest[consumed:]
		}

		value, consumed, ok := readLatexBracketContent(rest, '{', '}')
		if !ok {
			return input
		}

		input = input[:index] + root + "(" + renderLatexExpression(value) + ")" + rest[consumed:]
	}
}

func convertLatexFonts(input string) string {
	return reLatexFont.ReplaceAllStringFunc(input, func(match string) string {
		parts := reLatexFont.FindStringSubmatch(match)
		return mapLatexFont(parts[1], parts[2])
	})
}

func mapLatexFont(name, content string) string {
	switch name {
	case "mathbf":
		return mapLatexMathBold(content)
	case "mathbb":
		return mapLatexRunes(content, latexMathbbUpper, latexMathbbLower)
	case "mathcal":
		return mapLatexRunes(content, latexMathcalUpper, latexMathcalLower)
	case "mathfrak":
		return mapLatexRunes(content, latexMathfrakUpper, latexMathfrakLower)
	default:
		return content
	}
}

func mapLatexMathBold(content string) string {
	var builder strings.Builder
	for _, char := range content {
		switch {
		case 'A' <= char && char <= 'Z':
			builder.WriteRune(0x1D400 + (char - 'A'))
		case 'a' <= char && char <= 'z':
			builder.WriteRune(0x1D41A + (char - 'a'))
		default:
			builder.WriteRune(char)
		}
	}
	return builder.String()
}

func mapLatexRunes(content string, upper, lower map[rune]rune) string {
	var builder strings.Builder
	for _, char := range content {
		switch {
		case 'A' <= char && char <= 'Z':
			if mapped, ok := upper[char]; ok {
				builder.WriteRune(mapped)
			} else {
				builder.WriteRune(char)
			}
		case 'a' <= char && char <= 'z':
			if mapped, ok := lower[char]; ok {
				builder.WriteRune(mapped)
			} else {
				builder.WriteRune(char)
			}
		default:
			builder.WriteRune(char)
		}
	}
	return builder.String()
}

func makeLatexFontMap(keys, values string) map[rune]rune {
	keyRunes := []rune(keys)
	valueRunes := []rune(values)
	result := make(map[rune]rune, len(keyRunes))
	for index, key := range keyRunes {
		if index < len(valueRunes) {
			result[key] = valueRunes[index]
		}
	}
	return result
}

func convertLatexDecorations(input string) string {
	return reLatexDecoration.ReplaceAllStringFunc(input, func(match string) string {
		parts := reLatexDecoration.FindStringSubmatch(match)
		return parts[2] + latexDecorationMap[parts[1]]
	})
}

func convertLatexScripts(input string) string {
	text := reLatexSubBraced.ReplaceAllStringFunc(input, func(match string) string {
		parts := reLatexSubBraced.FindStringSubmatch(match)
		return convertLatexScript(parts[1], latexSubscriptMap)
	})
	text = reLatexSubSingle.ReplaceAllStringFunc(text, func(match string) string {
		parts := reLatexSubSingle.FindStringSubmatch(match)
		return convertLatexScript(parts[1], latexSubscriptMap)
	})
	text = reLatexSupBraced.ReplaceAllStringFunc(text, func(match string) string {
		parts := reLatexSupBraced.FindStringSubmatch(match)
		return convertLatexScript(parts[1], latexSuperscriptMap)
	})
	return reLatexSupSingle.ReplaceAllStringFunc(text, func(match string) string {
		parts := reLatexSupSingle.FindStringSubmatch(match)
		return convertLatexScript(parts[1], latexSuperscriptMap)
	})
}

func convertLatexScript(input string, mapping map[rune]rune) string {
	var builder strings.Builder
	for _, char := range strings.ToLower(input) {
		if mapped, ok := mapping[char]; ok {
			builder.WriteRune(mapped)
			continue
		}
		builder.WriteRune(char)
	}
	return builder.String()
}

//nolint:nonamedreturns // 반환값 의미를 분명히 하기 위해 이름을 유지한다.
func readLatexBracketContent(input string, open, closeMark byte) (content string, consumed int, ok bool) {
	if input == "" || input[0] != open {
		return "", 0, false
	}

	depth := 0
	for index := range len(input) {
		switch input[index] {
		case open:
			depth++
		case closeMark:
			depth--
			if depth == 0 {
				return input[1:index], index + 1, true
			}
		}
	}

	return "", 0, false
}

func cleanupLatexText(input string) string {
	text := strings.NewReplacer("{", "", "}", "", `\`, "").Replace(input)
	text = reLatexOperators.ReplaceAllString(text, " $1 ")
	text = reLatexWhitespace.ReplaceAllString(text, " ")
	text = strings.NewReplacer("Σ [", "Σ[", "Π [", "Π[").Replace(text)
	return strings.TrimSpace(text)
}
