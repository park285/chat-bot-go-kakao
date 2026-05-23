package memoryapp

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
)

func TestNDJSONPromptImprovementSinkAppend(t *testing.T) {
	t.Parallel()

	path := filepath.Join(t.TempDir(), "prompt-improvement.ndjson")

	sink := newPromptImprovementSink(path)
	if sink == nil {
		t.Fatal("newPromptImprovementSink() = nil")
	}

	err := sink.Append(memoryqueue.CaptureTask{
		CaptureID:   "capture-1",
		RoomID:      "room-1",
		UserID:      "user-1",
		ThreadID:    "thread-1",
		Prompt:      "질문",
		Answer:      "저장용 답변",
		ModelAnswer: "원본 모델 답변",
		Model:       "gpt-5.4",
		When:        time.Date(2026, time.April, 7, 0, 0, 0, 0, time.UTC),
	})
	if err != nil {
		t.Fatalf("Append() error = %v", err)
	}

	//nolint:gosec // 테스트가 만든 temp file 경로만 읽는다.
	raw, err := os.ReadFile(path)
	if err != nil {
		t.Fatalf("ReadFile() error = %v", err)
	}

	text := string(raw)

	for _, want := range []string{
		`"capture_id":"capture-1"`,
		`"prompt":"질문"`,
		`"answer":"저장용 답변"`,
		`"model_answer":"원본 모델 답변"`,
		`"model":"gpt-5.4"`,
	} {
		if !strings.Contains(text, want) {
			t.Fatalf("log = %q, want substring %q", text, want)
		}
	}
}
