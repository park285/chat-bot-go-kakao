package plaintext

import "strings"

type codeFence struct {
	start, end, bodyStart, bodyEnd int
	indent, language               string
	marker                         byte
	width                          int
}

func protectCodeFences(input string, store *markdownPlaceholderStore, format func(codeFence, string) string) string {
	var output strings.Builder

	previousBlank := true

	for offset := 0; offset < len(input); {
		lineEnd := nextLineEnd(input, offset)
		line := input[offset:lineEnd]
		trimmed := strings.TrimLeft(line, " ")
		indent := len(line) - len(trimmed)
		allowIndented := previousBlank

		previousBlank = strings.TrimSpace(line) == ""

		if allowIndented && (indent >= 4 || strings.HasPrefix(line, "\t")) {
			end := indentedCodeEnd(input, lineEnd)

			output.WriteString(store.Put(strings.TrimSuffix(input[offset:end], "\n")))

			if strings.HasSuffix(input[offset:end], "\n") {
				output.WriteByte('\n')
			}

			offset = end

			continue
		}

		width := fenceWidth(trimmed)
		if width < 3 {
			output.WriteString(line)

			offset = lineEnd

			continue
		}

		fence := codeFence{start: offset, end: len(input), bodyStart: lineEnd, bodyEnd: len(input), indent: line[:indent], marker: trimmed[0], width: width, language: strings.TrimSpace(trimmed[width:])}
		closeCodeFence(input, &fence)

		value := input[fence.start:fence.end]

		if format != nil {
			value = format(fence, input)
		}

		output.WriteString(store.Put(strings.TrimSuffix(value, "\n")))

		if strings.HasSuffix(input[offset:fence.end], "\n") {
			output.WriteByte('\n')
		}

		offset = fence.end
	}

	return output.String()
}

func indentedCodeEnd(input string, start int) int {
	end := start
	for end < len(input) {
		next := nextLineEnd(input, end)
		part := input[end:next]

		if strings.TrimSpace(part) != "" && !strings.HasPrefix(part, "    ") && !strings.HasPrefix(part, "\t") {
			break
		}

		end = next
	}

	return end
}

func closeCodeFence(input string, fence *codeFence) {
	for end := fence.bodyStart; end < len(input); {
		next := nextLineEnd(input, end)
		part := strings.TrimLeft(input[end:next], " ")
		width := fenceWidth(part)

		if len(input[end:next])-len(part) <= 3 && width >= fence.width && part[0] == fence.marker && strings.TrimSpace(part[width:]) == "" {
			fence.bodyEnd, fence.end = end, next
			return
		}

		end = next
	}
}

func nextLineEnd(input string, start int) int {
	if offset := strings.IndexByte(input[start:], '\n'); offset >= 0 {
		return start + offset + 1
	}

	return len(input)
}

func fenceWidth(line string) int {
	if len(line) == 0 || line[0] != '`' && line[0] != '~' {
		return 0
	}

	width := 0
	for width < len(line) && line[width] == line[0] {
		width++
	}

	return width
}

func isEscaped(input string, index int) bool {
	count := 0

	for index--; index >= 0 && input[index] == '\\'; index-- {
		count++
	}

	return count%2 != 0
}

func protectInlineCodeSpans(input string, store *markdownPlaceholderStore) string {
	type run struct{ start, end int }

	var runs []run

	for i := 0; i < len(input); {
		if input[i] != '`' {
			i++
			continue
		}

		end := i + 1
		for end < len(input) && input[end] == '`' {
			end++
		}

		runs = append(runs, run{i, end})
		i = end
	}

	if runs == nil {
		return input
	}

	closing := make(map[int]int, len(runs))
	next := make(map[int]int)

	for i := len(runs) - 1; i >= 0; i-- {
		if i+1 < len(runs) {
			gap := input[runs[i].end:runs[i+1].start]
			if strings.Contains(gap, "\n\n") || strings.ContainsRune(gap, '\x00') {
				clear(next)
			}
		}

		width := runs[i].end - runs[i].start
		if end, ok := next[width]; ok {
			closing[i] = end
		}

		next[width] = i
	}

	var output strings.Builder

	last := 0

	for i := 0; i < len(runs); i++ {
		end, ok := closing[i]
		if !ok || isEscaped(input, runs[i].start) {
			continue
		}

		output.WriteString(input[last:runs[i].start])

		last = runs[end].end
		output.WriteString(store.Put(input[runs[i].start:last]))

		i = end
	}

	output.WriteString(input[last:])

	return output.String()
}
