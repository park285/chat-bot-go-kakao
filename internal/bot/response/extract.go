package response

import "strings"

func extractObjectCandidates(raw string) []string {
	candidates := make([]string, 0, 2)
	searchFrom := 0

	for searchFrom < len(raw) {
		start := strings.Index(raw[searchFrom:], "{")
		if start < 0 {
			break
		}

		start += searchFrom

		end, ok := balancedObjectEnd(raw[start:])
		if !ok {
			break
		}

		candidate := strings.TrimSpace(raw[start : start+end])
		if candidate != "" {
			candidates = append(candidates, candidate)
		}

		searchFrom = start + end
	}

	return candidates
}

func balancedObjectEnd(raw string) (int, bool) {
	depth := 0
	inString := false
	escaped := false

	for i, r := range raw {
		if inString {
			if escaped {
				escaped = false
				continue
			}

			switch r {
			case '\\':
				escaped = true
			case '"':
				inString = false
			}

			continue
		}

		switch r {
		case '"':
			inString = true
		case '{':
			depth++
		case '}':
			depth--
			if depth == 0 {
				return i + 1, true
			}
		}
	}

	return 0, false
}
