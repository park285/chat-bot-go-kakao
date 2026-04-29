package memoryqueue

import (
	"context"
	"errors"
	"fmt"
	"strconv"
	"strings"

	"github.com/valkey-io/valkey-go"
)

// Publisher appends capture tasks to a Valkey stream.
type Publisher struct {
	client    valkey.Client
	streamKey string
	maxLen    int64 // 0이면 트리밍 없음.
}

// PublisherOption은 Publisher 생성 시 선택적 설정을 적용하는 함수 타입.
type PublisherOption func(*Publisher)

// WithMaxLen은 XADD 시 근사 MAXLEN 트리밍 임계값을 설정한다.
func WithMaxLen(n int64) PublisherOption {
	return func(p *Publisher) {
		p.maxLen = n
	}
}

// NewPublisher creates a Publisher for the provided stream key.
func NewPublisher(client valkey.Client, streamKey string, opts ...PublisherOption) *Publisher {
	p := &Publisher{client: client, streamKey: strings.TrimSpace(streamKey)}

	for _, opt := range opts {
		opt(p)
	}

	return p
}

// Publish appends one capture task to the configured stream.
func (p *Publisher) Publish(ctx context.Context, task CaptureTask) error { //nolint:gocritic // hugeParam: 호출부 값 시맨틱 유지 위해 값 전달 사용.
	if p == nil || p.client == nil {
		return errors.New("memory queue publisher unavailable")
	}

	if strings.TrimSpace(p.streamKey) == "" {
		return errors.New("memory queue stream key is empty")
	}

	fields := taskFields(&task)

	if err := p.client.Do(ctx, p.buildXaddCmd(fields)).Error(); err != nil {
		return fmt.Errorf("xadd capture task: %w", err)
	}

	return nil
}

// buildXaddCmd은 maxLen 설정에 따라 XADD 커맨드를 조립한다.
func (p *Publisher) buildXaddCmd(fields map[string]string) valkey.Completed {
	xaddKey := p.client.B().Xadd().Key(p.streamKey)

	if p.maxLen > 0 {
		cmd := xaddKey.Maxlen().Almost().Threshold(strconv.FormatInt(p.maxLen, 10)).Id("*").FieldValue()

		for key, value := range fields {
			cmd = cmd.FieldValue(key, value)
		}

		return cmd.Build()
	}

	cmd := xaddKey.Id("*").FieldValue()

	for key, value := range fields {
		cmd = cmd.FieldValue(key, value)
	}

	return cmd.Build()
}
