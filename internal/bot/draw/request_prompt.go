package draw

import (
	"fmt"
	"slices"
	"strings"
	"unicode"
)

func isDrawEditPrompt(prompt string) bool {
	normalized := strings.ToLower(strings.TrimSpace(prompt))
	if normalized == "" {
		return false
	}

	koreanEditTokens := []string{
		"수정", "고쳐", "바꿔", "바꾸", "변경", "추가", "넣어", "넣고", "빼", "삭제", "제거", "지워",
	}
	for _, token := range koreanEditTokens {
		if strings.Contains(normalized, token) {
			return true
		}
	}

	referenceTokens := []string{"방금", "이전", "아까", "그 이미지", "이 이미지", "이미지에서", "출력한"}
	for _, token := range referenceTokens {
		if strings.Contains(normalized, token) {
			return true
		}
	}

	words := drawPromptWords(normalized)
	if len(words) == 0 {
		return false
	}

	switch words[0] {
	case actionEdit, "modify":
		return true
	}

	if len(words) > 1 && words[0] == "make" && words[1] == "it" {
		return true
	}

	englishReferenceTokens := []string{
		"this image", "that image", "the image", "previous image", "last image", "existing image",
		"this photo", "that photo", "the photo", "previous photo", "last photo",
		"this picture", "that picture", "the picture", "previous picture", "last picture",
	}
	if !hasDrawPromptReference(normalized, englishReferenceTokens) {
		return false
	}

	return hasDrawPromptWord(words, actionEdit, "modify", "change", "replace", "add", "remove")
}

func drawPromptWords(prompt string) []string {
	return strings.FieldsFunc(prompt, func(r rune) bool {
		return !unicode.IsLetter(r) && !unicode.IsDigit(r)
	})
}

func hasDrawPromptReference(prompt string, references []string) bool {
	for _, reference := range references {
		if strings.Contains(prompt, reference) {
			return true
		}
	}

	return false
}

func hasDrawPromptWord(words []string, targets ...string) bool {
	for _, word := range words {
		if slices.Contains(targets, word) {
			return true
		}
	}

	return false
}

func shouldUsePreviousDrawState(meta *MessageMeta, prompt string) bool {
	if hasThreadDrawContext(meta) {
		return true
	}

	return isDrawEditPrompt(prompt)
}

func hasThreadDrawContext(meta *MessageMeta) bool {
	if meta == nil {
		return false
	}

	if strings.TrimSpace(meta.ObservedThreadID) != "" {
		return true
	}

	if meta.ThreadScope > 0 && strings.TrimSpace(meta.ThreadID) != "" {
		return true
	}

	if isOpenChat(meta) && strings.TrimSpace(meta.ChatLogID) != "" {
		return true
	}

	return false
}

func buildDrawRefreshPrompt(state *ImageState, latestPrompt string) string {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	return strings.TrimSpace(fmt.Sprintf(`Create a fresh, clean image using the provided reference image only as visual guidance.
Minimize artifacts from repeated image edits: stippling, grain, noisy texture, blur, muddy detail, and accumulated distortion.
Preserve the stable subject identity, composition, pose, style, clothing, and important visible details; apply the latest requested changes.

Previous consolidated prompt:
%s

Latest requested change:
%s`, previous, strings.TrimSpace(latestPrompt)))
}
