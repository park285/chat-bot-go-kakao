package bot

import (
	"strings"
	"unicode/utf8"
)

const maxReplyPartRunes = 8_000

func splitReplyText(text string, limit int) []string {
	if utf8.RuneCountInString(text) <= limit {
		return []string{text}
	}

	splitter := replySplitter{limit: limit}

	for _, line := range strings.SplitAfter(text, "\n") {
		splitter.add(line)
	}

	return splitter.finish()
}

type replySplitter struct {
	limit   int
	parts   []string
	current strings.Builder
	runes   int
	fence   string
}

func (s *replySplitter) add(line string) {
	for utf8.RuneCountInString(line) > s.room() {
		if s.runes > s.prefixRunes() {
			s.flush()

			continue
		}

		head, tail := splitRunes(line, s.room())
		s.write(head)
		s.flush()

		line = tail
	}

	s.write(line)
	s.trackFence(line)
}

func (s *replySplitter) room() int {
	return s.limit - s.closingRunes() - s.runes
}

func (s *replySplitter) prefixRunes() int {
	if s.fence == "" {
		return 0
	}

	return utf8.RuneCountInString(s.fence) + 1
}

func (s *replySplitter) closingRunes() int {
	if s.fence == "" {
		return 0
	}

	return utf8.RuneCountInString(fenceMarker(s.fence)) + 1
}

func (s *replySplitter) write(text string) {
	s.current.WriteString(text)

	s.runes += utf8.RuneCountInString(text)
}

func (s *replySplitter) trackFence(line string) {
	trimmed := strings.TrimSpace(line)
	marker := fenceMarker(trimmed)

	switch {
	case marker == "":
	case s.fence == "" && utf8.RuneCountInString(marker) > s.limit/4:
	case s.fence == "" && utf8.RuneCountInString(trimmed) > s.limit/4:
		s.fence = marker
	case s.fence == "":
		s.fence = trimmed
	case strings.HasPrefix(trimmed, fenceMarker(s.fence)) && strings.TrimLeft(trimmed, marker[:1]) == "":
		s.fence = ""
	}
}

func (s *replySplitter) flush() {
	part := strings.TrimRight(s.current.String(), "\n")
	if s.fence != "" {
		part += "\n" + fenceMarker(s.fence)
	}

	if strings.TrimSpace(part) != "" {
		s.parts = append(s.parts, part)
	}

	s.current.Reset()

	s.runes = 0

	if s.fence != "" {
		s.write(s.fence + "\n")
	}
}

func (s *replySplitter) finish() []string {
	if strings.TrimSpace(s.current.String()) != "" && s.runes > s.prefixRunes() {
		s.parts = append(s.parts, strings.TrimRight(s.current.String(), "\n"))
	}

	return s.parts
}

func fenceMarker(line string) string {
	for _, char := range []string{"`", "~"} {
		run := len(line) - len(strings.TrimLeft(line, char))
		if run >= 3 {
			return line[:run]
		}
	}

	return ""
}

func splitRunes(text string, count int) (string, string) {
	index := 0

	for range count {
		_, size := utf8.DecodeRuneInString(text[index:])

		index += size
	}

	return text[:index], text[index:]
}
