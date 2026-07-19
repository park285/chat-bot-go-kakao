package bot

import (
	"context"
	"fmt"
)

func (s *stubMemoryContextClient) ThreadRepliesEnabled(ctx context.Context, _ string) (bool, error) {
	s.threadReplyReads++

	if s.threadReadStart != nil {
		select {
		case s.threadReadStart <- struct{}{}:
		default:
		}
	}

	if s.threadReadBlock != nil {
		select {
		case <-s.threadReadBlock:
		case <-ctx.Done():
			return true, fmt.Errorf("wait for thread preference release: %w", ctx.Err())
		}
	}

	if !s.threadRepliesSet && s.threadRepliesErr == nil {
		return true, nil
	}

	return s.threadReplies, s.threadRepliesErr
}

func (s *stubMemoryContextClient) SetThreadRepliesEnabled(_ context.Context, _ string, enabled bool) error {
	s.setThreadCalls++

	s.setThreadReplies = enabled

	return s.setThreadErr
}
