package plaintext

import "strings"

type markdownLink struct{ start, labelStart, labelEnd, end int }

func markdownLinks(input string) []markdownLink {
	brackets := pairedDelimiters(input, '[', ']')
	parens := pairedDelimiters(input, '(', ')')

	var links []markdownLink

	for i := 0; i < len(input); i++ {
		labelEnd, ok := brackets[i]
		if !ok || labelEnd+1 >= len(input) || input[labelEnd+1] != '(' {
			continue
		}

		end, ok := parens[labelEnd+1]
		if !ok {
			continue
		}

		link := markdownLink{start: i, labelStart: i + 1, labelEnd: labelEnd, end: end + 1}
		if i > 0 && input[i-1] == '!' && !isEscaped(input, i-1) {
			link.start--
		}

		links = append(links, link)
		i = end
	}

	return links
}

func pairedDelimiters(input string, open, closeByte byte) map[int]int {
	pairs := make(map[int]int)

	var stack []int

	for i := 0; i < len(input); i++ {
		if input[i] == '\\' {
			i++
			continue
		}

		switch input[i] {
		case open:
			stack = append(stack, i)
		case closeByte:
			if len(stack) > 0 {
				pairs[stack[len(stack)-1]] = i
				stack = stack[:len(stack)-1]
			}
		}
	}

	return pairs
}

func protectLinkDestinations(input string, store *markdownPlaceholderStore) string {
	var output strings.Builder

	last := 0

	for _, link := range markdownLinks(input) {
		start, end := link.labelEnd+2, link.end-1
		output.WriteString(input[last:start])
		output.WriteString(store.Put(input[start:end]))

		last = end
	}

	output.WriteString(input[last:])

	return output.String()
}

func renderMarkdownLinks(input string) string {
	var output strings.Builder

	last := 0

	for _, link := range markdownLinks(input) {
		output.WriteString(input[last:link.start])

		label := strings.TrimSpace(input[link.labelStart:link.labelEnd])
		url := strings.TrimSpace(input[link.labelEnd+2 : link.end-1])

		if label == "" || strings.EqualFold(label, url) {
			output.WriteString(url)
		} else {
			output.WriteString(label + "( " + url + " )")
		}

		last = link.end
	}

	output.WriteString(input[last:])

	return output.String()
}
