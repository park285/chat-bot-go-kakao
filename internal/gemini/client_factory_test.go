package gemini

import (
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"
	"time"
)

func TestNewClientPropagatesFactoryError(t *testing.T) {
	old := newModelAPI

	defer func() { newModelAPI = old }()

	newModelAPI = func(context.Context, string, string, time.Duration, *slog.Logger) (modelAPI, error) {
		return nil, errors.New("factory failed")
	}

	_, err := NewClient(t.Context(), "test-project", "us-central1", "vision", "image-gen", time.Second, nil)
	if err == nil || !strings.Contains(err.Error(), "initialize gemini model api") || !strings.Contains(err.Error(), "factory failed") {
		t.Fatalf("NewClient() error = %v, want wrapped factory error", err)
	}
}
