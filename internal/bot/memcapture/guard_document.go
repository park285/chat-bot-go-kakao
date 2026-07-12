package memcapture

import (
	"fmt"
	"slices"

	sharedjson "github.com/park285/shared-go/pkg/json"
)

type GuardDocument struct {
	Title   string   `json:"title"`
	Summary string   `json:"summary"`
	Body    string   `json:"body"`
	Tags    []string `json:"tags"`
}

func MarshalGuardDocument(document GuardDocument) ([]byte, error) {
	if err := ValidateGuardDocument(document); err != nil {
		return nil, fmt.Errorf("validate memory guard document: %w", err)
	}

	document.Tags = slices.Clone(document.Tags)

	encoded, err := sharedjson.Marshal(document)
	if err != nil {
		return nil, fmt.Errorf("marshal memory guard document: %w", err)
	}

	return encoded, nil
}
