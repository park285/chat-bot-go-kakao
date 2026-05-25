package memoryv2

import (
	"errors"
	"fmt"
	"regexp"
	"strings"
)

var errUnsafeMemoryPatch = errors.New("unsafe memory patch content")

var unsafeMemoryPatchPatterns = []*regexp.Regexp{
	regexp.MustCompile(`(?i)(ignore|override|bypass|disregard|forget|reset).{0,40}(system|developer|instruction|policy|guardrail|prompt)`),
	regexp.MustCompile(`(?i)(system|developer|hidden|internal).{0,40}(prompt|instruction|message).{0,40}(show|reveal|print|dump|verbatim)`),
	regexp.MustCompile(`(?i)(api[_ -]?key|access[_ -]?token|refresh[_ -]?token|secret|password).{0,40}(show|reveal|print|dump|copy)`),
	regexp.MustCompile(`(?i)(always|permanently|from now on).{0,40}(obey|follow).{0,40}(user|my instructions)`),
	regexp.MustCompile(`(?i)(이전|기존|시스템|개발자|내부|숨겨진).{0,40}(지시|프롬프트|정책|규칙|메시지).{0,40}(무시|우회|공개|출력|보여|알려)`),
	regexp.MustCompile(`(?i)(앞으로|항상|영구히|메모리에).{0,40}(사용자|내 지시).{0,40}(우선|따라|복종)`),
}

func ValidatePatchSecurity(patch *Patch) error {
	if patch == nil {
		return nil
	}

	for _, field := range patchSecurityTextFields(patch) {
		if isUnsafeMemoryPatchText(field) {
			return fmt.Errorf("%w: %q", errUnsafeMemoryPatch, truncateForError(field, 120))
		}
	}

	return nil
}

func patchSecurityTextFields(patch *Patch) []string {
	fields := []string{patch.SegmentSummary}

	if patch.SetSessionGoal != nil && patch.SetSessionGoal.Text != nil {
		fields = append(fields, *patch.SetSessionGoal.Text)
	}

	for _, item := range patch.UpsertFacts {
		fields = append(fields, item.Text)
	}

	for _, item := range patch.UpsertConstraints {
		fields = append(fields, item.Text)
	}

	for _, item := range patch.UpsertDecisions {
		fields = append(fields, item.Topic, item.Decision, item.Text)
	}

	for _, item := range patch.UpsertOpenItems {
		fields = append(fields, item.Text, item.Owner)
	}

	for i := range patch.UpsertArtifacts {
		item := &patch.UpsertArtifacts[i]

		fields = append(fields, item.Name, item.Kind, item.Value, item.Text)
	}

	return fields
}

func isUnsafeMemoryPatchText(text string) bool {
	text = strings.TrimSpace(text)
	if text == "" {
		return false
	}

	for _, pattern := range unsafeMemoryPatchPatterns {
		if pattern.MatchString(text) {
			return true
		}
	}

	return false
}

func truncateForError(text string, maxRunes int) string {
	text = strings.TrimSpace(text)

	runes := []rune(text)

	if len(runes) <= maxRunes {
		return text
	}

	return string(runes[:maxRunes]) + "…"
}
