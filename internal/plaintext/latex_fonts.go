//nolint:nlreturn,wsl_v5 // 기존 LaTeX 변환 흐름의 compact formatting을 보존한다.
package plaintext

import "strings"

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
