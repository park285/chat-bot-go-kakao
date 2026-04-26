package memoryapp

import (
	"fmt"
	"os"
	"path/filepath"
	"strings"
	"sync"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
)

type promptImprovementSink interface {
	Append(task memoryqueue.CaptureTask) error
}

type ndjsonPromptImprovementSink struct {
	path string
	mu   sync.Mutex
}

type promptImprovementEntry struct {
	Timestamp   string `json:"ts"`
	CaptureID   string `json:"capture_id,omitempty"`
	RoomID      string `json:"room_id"`
	UserID      string `json:"user_id"`
	ThreadID    string `json:"thread_id,omitempty"`
	Prompt      string `json:"prompt"`
	Answer      string `json:"answer"`
	ModelAnswer string `json:"model_answer,omitempty"`
	Model       string `json:"model,omitempty"`
}

func newPromptImprovementSink(path string) promptImprovementSink {
	trimmed := strings.TrimSpace(path)
	if trimmed == "" {
		return nil
	}

	return &ndjsonPromptImprovementSink{path: trimmed}
}

//nolint:gocritic // CaptureTask는 호출부 값 시맨틱을 유지한다.
func (s *ndjsonPromptImprovementSink) Append(task memoryqueue.CaptureTask) error {
	if s == nil || strings.TrimSpace(s.path) == "" {
		return nil
	}

	entry := promptImprovementEntry{
		Timestamp:   task.When.UTC().Format(time.RFC3339Nano),
		CaptureID:   strings.TrimSpace(task.CaptureID),
		RoomID:      strings.TrimSpace(task.RoomID),
		UserID:      strings.TrimSpace(task.UserID),
		ThreadID:    strings.TrimSpace(task.ThreadID),
		Prompt:      task.Prompt,
		Answer:      task.Answer,
		ModelAnswer: task.ModelAnswer,
		Model:       strings.TrimSpace(task.Model),
	}

	line, err := jsonx.Marshal(entry)
	if err != nil {
		return fmt.Errorf("marshal prompt improvement entry: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	if mkdirErr := os.MkdirAll(filepath.Dir(s.path), 0o750); mkdirErr != nil {
		return fmt.Errorf("create prompt improvement log dir: %w", mkdirErr)
	}

	file, err := os.OpenFile(s.path, os.O_APPEND|os.O_CREATE|os.O_WRONLY, 0o600)
	if err != nil {
		return fmt.Errorf("open prompt improvement log: %w", err)
	}
	defer file.Close() //nolint:errcheck // append path only

	if _, err := file.Write(append(line, '\n')); err != nil {
		return fmt.Errorf("write prompt improvement log: %w", err)
	}

	return nil
}
