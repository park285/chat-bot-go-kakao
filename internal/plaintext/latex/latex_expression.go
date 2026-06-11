//nolint:nlreturn,wsl_v5 // 기존 LaTeX 변환 흐름의 compact formatting을 보존한다.
package latex

import "strings"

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

var (
	latexBraceStripper     = strings.NewReplacer("{", "", "}", "", `\`, "")
	latexBigOperatorJoiner = strings.NewReplacer("Σ [", "Σ[", "Π [", "Π[")
)

func cleanupLatexText(input string) string {
	text := latexBraceStripper.Replace(input)
	text = reLatexOperators.ReplaceAllString(text, " $1 ")
	text = reLatexWhitespace.ReplaceAllString(text, " ")
	text = latexBigOperatorJoiner.Replace(text)
	return strings.TrimSpace(text)
}
