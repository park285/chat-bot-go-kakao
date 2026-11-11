package draw

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"fmt"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	testThreadID          = "thread-1"
	testOpenChatID        = "open-chat-1"
	testImageChatLogID    = "image-chat-log-1"
	testDrawCommand       = "!그림 cat"
	testDrawAccepted      = "draw_accepted"
	testDrawEditAccepted  = "draw_edit_accepted"
	testAlreadyProcessing = "already_processing"
	testMentionNickname   = "홍길동"
	testMentionUserID     = "123456789"
	testMentionMessage    = "@홍길동 "
)

type stubImageCreator struct {
	result             *DrawImageResult
	err                error
	calls              int
	prompts            []string
	systemInstructions []string
	editCalls          int
	editRequests       []DrawImageEditRequest
	deadline           time.Time
	hasDeadline        bool
}

func (s *stubImageCreator) GenerateImage(ctx context.Context, promptText, systemInstruction string) (*DrawImageResult, error) {
	s.calls++

	s.prompts = append(s.prompts, promptText)
	s.systemInstructions = append(s.systemInstructions, systemInstruction)
	s.deadline, s.hasDeadline = ctx.Deadline()

	if s.err != nil {
		return nil, s.err
	}

	return s.result, nil
}

func (s *stubImageCreator) GenerateImageEdit(ctx context.Context, req *DrawImageEditRequest) (*DrawImageResult, error) {
	s.editCalls++

	if req != nil {
		s.editRequests = append(s.editRequests, *req)
	}

	s.deadline, s.hasDeadline = ctx.Deadline()
	if s.err != nil {
		return nil, s.err
	}

	return s.result, nil
}

type recordingImageReplier struct {
	mu       sync.Mutex
	commands []bottypes.ImageReplyCommand
	err      error
	sent     chan struct{}
}

func (s *recordingImageReplier) SendImageReply(_ context.Context, cmd bottypes.ImageReplyCommand) error {
	s.mu.Lock()

	s.commands = append(s.commands, cmd)
	s.mu.Unlock()

	if s.sent != nil {
		s.sent <- struct{}{}
	}

	return s.err
}

func (s *recordingImageReplier) snapshot() []bottypes.ImageReplyCommand {
	s.mu.Lock()
	defer s.mu.Unlock()

	return append([]bottypes.ImageReplyCommand(nil), s.commands...)
}

type asyncTaskQueue struct {
	reject bool
	wg     sync.WaitGroup
}

// submit은 core EnqueueDrawJob 계약대로 복제한 meta로 작업을 실행하고 Settle → Release를 한 번 호출한다.
func (q *asyncTaskQueue) submit(ctx context.Context, meta *bottypes.MessageContext, job bottypes.ManagedChildJob) bool {
	jobMeta := *meta
	settle := func(outcome workerpool.JobOutcome) {
		if job.Release != nil {
			defer job.Release()
		}

		job.Settle(context.WithoutCancel(ctx), &jobMeta, outcome)
	}

	if q.reject {
		settle(workerpool.JobOutcomeRejected)

		return false
	}

	q.wg.Go(func() {
		jobCtx := context.WithoutCancel(ctx)
		cancel := func() {}

		if job.Timeout > 0 {
			jobCtx, cancel = context.WithTimeout(jobCtx, job.Timeout)
		}

		defer cancel()

		outcome := workerpool.JobOutcomeSuccess

		func() {
			defer func() {
				if recover() != nil {
					outcome = workerpool.JobOutcomePanic
				}
			}()

			job.Run(jobCtx, &jobMeta)
		}()

		settle(outcome)
	})

	return true
}

func (q *asyncTaskQueue) wait(t *testing.T) {
	t.Helper()

	done := make(chan struct{})

	go func() {
		q.wg.Wait()
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("draw task queue did not drain")
	}
}

type blockingImageCreator struct {
	result      *DrawImageResult
	started     chan struct{}
	release     chan struct{}
	startedOnce sync.Once
	releaseOnce sync.Once
}

func newBlockingImageCreator(result *DrawImageResult) *blockingImageCreator {
	return &blockingImageCreator{
		result:  result,
		started: make(chan struct{}),
		release: make(chan struct{}),
	}
}

func (s *blockingImageCreator) GenerateImage(ctx context.Context, _, _ string) (*DrawImageResult, error) {
	s.startedOnce.Do(func() { close(s.started) })

	select {
	case <-s.release:
		return s.result, nil
	case <-ctx.Done():
		return nil, fmt.Errorf("blocking image creator context done: %w", ctx.Err())
	}
}

func (s *blockingImageCreator) Release() {
	s.releaseOnce.Do(func() { close(s.release) })
}

func waitForBlockingImageCreatorStarted(t *testing.T, creator *blockingImageCreator) {
	t.Helper()

	select {
	case <-creator.started:
	case <-time.After(time.Second):
		t.Fatal("image generation did not start")
	}
}

func drawLogEntries(t *testing.T, buf *bytes.Buffer) []map[string]any {
	t.Helper()

	lines := strings.Split(strings.TrimSpace(buf.String()), "\n")
	if len(lines) == 1 && lines[0] == "" {
		return nil
	}

	entries := make([]map[string]any, 0, len(lines))
	for _, line := range lines {
		var entry map[string]any

		require.NoError(t, jsonv2.Unmarshal([]byte(line), &entry))

		entries = append(entries, entry)
	}

	return entries
}
