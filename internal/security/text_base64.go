package security

import (
	"encoding/base64"
	"strings"
	"unicode"
	"unicode/utf8"
)

func candidateBase64Encodings(s string) []*base64.Encoding {
	hasPadding := strings.ContainsRune(s, '=')
	hasURLAlphabet := strings.ContainsAny(s, "-_")
	hasStdAlphabet := strings.ContainsAny(s, "+/")

	if hasPadding {
		if hasURLAlphabet && !hasStdAlphabet {
			return []*base64.Encoding{
				base64.URLEncoding.Strict(),
				base64.StdEncoding.Strict(),
			}
		}

		return []*base64.Encoding{
			base64.StdEncoding.Strict(),
			base64.URLEncoding.Strict(),
		}
	}

	if hasURLAlphabet && !hasStdAlphabet {
		return []*base64.Encoding{
			base64.RawURLEncoding.Strict(),
			base64.RawStdEncoding.Strict(),
			base64.URLEncoding.Strict(),
			base64.StdEncoding.Strict(),
		}
	}

	return []*base64.Encoding{
		base64.RawStdEncoding.Strict(),
		base64.StdEncoding.Strict(),
		base64.RawURLEncoding.Strict(),
		base64.URLEncoding.Strict(),
	}
}

func isReadableText(data []byte) bool {
	n := len(data)
	if n == 0 {
		return false
	}

	printableCount := 0
	totalChars := 0

	i := 0
	for i < n {
		r, size := utf8.DecodeRune(data[i:])
		if r == utf8.RuneError && size == 1 {
			return false
		}

		i += size
		totalChars++

		if unicode.IsPrint(r) || unicode.IsSpace(r) {
			printableCount++
		}
	}

	return totalChars > 0 && printableCount*100 > totalChars*90
}
