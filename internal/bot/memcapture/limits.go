package memcapture

import (
	"errors"
	"fmt"
	"math"
	"unicode/utf8"
)

const (
	MaxTitleRunes   = 160
	MaxSummaryRunes = 512
	MaxBodyRunes    = 4000
	MaxTags         = 12
	MaxTagRunes     = 64
	MaxCandidates   = 3
)

var ErrInvalidMemoryDocument = errors.New("invalid memory document")

func ValidateGuardDocument(document GuardDocument) error {
	fields := []struct {
		name     string
		value    string
		maxRunes int
	}{
		{name: "title", value: document.Title, maxRunes: MaxTitleRunes},
		{name: "summary", value: document.Summary, maxRunes: MaxSummaryRunes},
		{name: "body", value: document.Body, maxRunes: MaxBodyRunes},
	}
	for _, field := range fields {
		if utf8.RuneCountInString(field.value) > field.maxRunes {
			return fmt.Errorf("%w: %s exceeds %d code points", ErrInvalidMemoryDocument, field.name, field.maxRunes)
		}
	}

	if len(document.Tags) > MaxTags {
		return fmt.Errorf("%w: tags exceeds %d items", ErrInvalidMemoryDocument, MaxTags)
	}

	for _, tag := range document.Tags {
		if utf8.RuneCountInString(tag) > MaxTagRunes {
			return fmt.Errorf("%w: tag exceeds %d code points", ErrInvalidMemoryDocument, MaxTagRunes)
		}
	}

	return nil
}

func ValidateImportance(importance float64) error {
	if math.IsNaN(importance) || math.IsInf(importance, 0) || importance < 0 || importance > 1 {
		return fmt.Errorf("%w: importance must be finite and between 0 and 1", ErrInvalidMemoryDocument)
	}

	return nil
}
