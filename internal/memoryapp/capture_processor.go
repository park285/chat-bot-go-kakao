package memoryapp

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
)

type captureProcessor struct {
	service *memory.Service
	sink    promptImprovementSink
}

func (p *captureProcessor) Process(ctx context.Context, task memoryqueue.CaptureTask) error { //nolint:gocritic // CaptureTask는 변경 불필요 — 값 전달 의도적.
	if p.sink != nil {
		if err := p.sink.Append(task); err != nil {
			return fmt.Errorf("append prompt improvement log: %w", err)
		}
	}

	input := memory.CaptureInput{}

	input.CaptureID = task.CaptureID
	input.RoomID = task.RoomID
	input.UserID = task.UserID
	input.ThreadID = task.ThreadID
	input.Prompt = task.Prompt
	input.Answer = task.Answer
	input.ModelAnswer = task.ModelAnswer
	input.Model = task.Model
	input.When = task.When

	if err := p.service.Capture(ctx, input); err != nil {
		return fmt.Errorf("capture memory task: %w", err)
	}

	return nil
}
