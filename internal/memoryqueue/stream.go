// Package memoryqueue는 Valkey 스트림 기반 캡처 태스크 큐 헬퍼를 제공한다.
package memoryqueue

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"math/rand/v2"
	"sort"
	"strconv"
	"strings"
	"sync/atomic"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
)

// CaptureTask는 메모리 캡처 스트림에 저장되는 페이로드이다.
type CaptureTask struct {
	CaptureID   string    `json:"captureId"`
	RoomID      string    `json:"roomId"`
	UserID      string    `json:"userId"`
	ThreadID    string    `json:"threadId,omitempty"`
	Prompt      string    `json:"prompt"`
	Answer      string    `json:"answer"`
	ModelAnswer string    `json:"modelAnswer"`
	Model       string    `json:"model"`
	When        time.Time `json:"when"`
	Attempts    int       `json:"attempts"`
	LastError   string    `json:"lastError,omitempty"`
	FailedAt    time.Time `json:"failedAt,omitzero"`
}

// DLQItem은 dead-letter queue 항목과 디코딩된 태스크를 나타낸다.
type DLQItem struct {
	ID   string      `json:"id"`
	Task CaptureTask `json:"task"`
}

type failureTarget struct {
	streamKey string
	action    string
}

const (
	consumerRetryBaseDelay = 500 * time.Millisecond
	consumerRetryMaxDelay  = 30 * time.Second
)

const requeueDLQLua = `
local dlqKey = KEYS[1]
local streamKey = KEYS[2]
local entryId = ARGV[1]
local numFields = tonumber(ARGV[2])
local xaddArgs = {'XADD', streamKey, '*'}
for i = 1, numFields do
  xaddArgs[#xaddArgs+1] = ARGV[2 + (i-1)*2 + 1]
  xaddArgs[#xaddArgs+1] = ARGV[2 + (i-1)*2 + 2]
end
redis.call(unpack(xaddArgs))
redis.call('XDEL', dlqKey, entryId)
return 1
`

func consumerRetryDelay(consecutiveErrors int) time.Duration {
	if consecutiveErrors < 0 {
		consecutiveErrors = 0
	}

	base := min(consumerRetryBaseDelay<<uint(consecutiveErrors), consumerRetryMaxDelay)
	jitter := time.Duration(rand.Int64N(int64(base / 2))) //nolint:gosec // jitter에 암호학적 난수 불필요.

	return base/2 + jitter
}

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

// ConsumerOptions configures a stream consumer.
type ConsumerOptions struct {
	StreamKey  string
	DLQKey     string
	Group      string
	Consumer   string
	Block      time.Duration
	MaxRetries int
	ClaimIdle  time.Duration
	Logger     *slog.Logger
}

// Processor handles one capture task from the stream.
type Processor interface {
	Process(ctx context.Context, task CaptureTask) error
}

// Consumer reads capture tasks from a Valkey stream group.
type Consumer struct {
	client        valkey.Client
	streamKey     string
	dlqKey        string
	group         string
	consumer      string
	block         time.Duration
	maxRetries    int
	claimIdle     time.Duration
	logger        *slog.Logger
	processor     Processor
	lastConsumeAt atomic.Int64
}

// NewConsumer creates a Consumer with defaulted options.
func NewConsumer(client valkey.Client, processor Processor, opts ...ConsumerOptions) *Consumer {
	opt := ConsumerOptions{}

	if len(opts) > 0 {
		opt = opts[0]
	}

	withDefaultConsumerOptions(&opt)

	return &Consumer{
		client:     client,
		streamKey:  strings.TrimSpace(opt.StreamKey),
		dlqKey:     strings.TrimSpace(opt.DLQKey),
		group:      strings.TrimSpace(opt.Group),
		consumer:   strings.TrimSpace(opt.Consumer),
		block:      opt.Block,
		maxRetries: opt.MaxRetries,
		claimIdle:  opt.ClaimIdle,
		logger:     opt.Logger,
		processor:  processor,
	}
}

func withDefaultConsumerOptions(opt *ConsumerOptions) {
	if opt == nil {
		return
	}

	opt.Block = defaults.PositiveDuration(opt.Block, time.Second)
	opt.MaxRetries = defaults.PositiveInt(opt.MaxRetries, 5)

	opt.ClaimIdle = defaults.PositiveDuration(opt.ClaimIdle, time.Minute)
	if strings.TrimSpace(opt.Consumer) == "" {
		opt.Consumer = opt.Group
	}
}

// Run starts consuming the configured stream until the context is done.
func (c *Consumer) Run(ctx context.Context) error {
	if c == nil || c.client == nil || c.processor == nil {
		return errors.New("memory queue consumer unavailable")
	}

	if err := c.ensureGroup(ctx); err != nil {
		return fmt.Errorf("ensure capture consumer group: %w", err)
	}

	if err := c.drainPending(ctx, 10); err != nil {
		return fmt.Errorf("drain pending capture tasks: %w", err)
	}

	consecutiveErrors := 0

	for {
		if err := c.runOnce(ctx, &consecutiveErrors); err != nil {
			return fmt.Errorf("run capture consumer iteration: %w", err)
		}
	}
}

func (c *Consumer) runOnce(ctx context.Context, consecutiveErrors *int) error {
	if ctx.Err() != nil {
		return fmt.Errorf("memory queue consumer context done: %w", ctx.Err())
	}

	if err := c.consumeOnce(ctx); err != nil {
		if retryErr := c.handleConsumeError(ctx, consecutiveErrors, err); retryErr != nil {
			return fmt.Errorf("handle capture consumer retry: %w", retryErr)
		}

		return nil
	}

	*consecutiveErrors = 0

	return nil
}

func (c *Consumer) handleConsumeError(ctx context.Context, consecutiveErrors *int, consumeErr error) error {
	if ctx.Err() != nil {
		return fmt.Errorf("memory queue consumer context done: %w", ctx.Err())
	}

	*consecutiveErrors++

	wait := consumerRetryDelay(*consecutiveErrors)

	if c.logger != nil {
		c.logger.Warn("memory_capture_consumer_transient_error", slog.Int("consecutive_errors", *consecutiveErrors), slog.Duration("retry_delay", wait), slog.Any("error", consumeErr))
	}

	select {
	case <-ctx.Done():
		return fmt.Errorf("memory queue consumer context done: %w", ctx.Err())
	case <-time.After(wait):
		return nil
	}
}

func (c *Consumer) consumeOnce(ctx context.Context) error {
	reclaimed, err := c.reclaim(ctx, 10)
	if err != nil {
		return fmt.Errorf("reclaim capture tasks: %w", err)
	}

	c.lastConsumeAt.Store(time.Now().Unix())

	if reclaimed > 0 {
		return nil
	}

	if _, err := c.consume(ctx, ">", 10, c.block); err != nil {
		return fmt.Errorf("consume capture tasks: %w", err)
	}

	c.lastConsumeAt.Store(time.Now().Unix())

	return nil
}

// IsHealthy reports whether the consumer has successfully consumed within maxIdle.
func (c *Consumer) IsHealthy(maxIdle time.Duration) bool {
	last := c.lastConsumeAt.Load()
	if last == 0 {
		return false
	}

	return time.Since(time.Unix(last, 0)) < maxIdle
}

func (c *Consumer) drainPending(ctx context.Context, count int64) error {
	for {
		processed, err := c.consume(ctx, "0", count, 0)
		if err != nil {
			return fmt.Errorf("consume pending capture tasks: %w", err)
		}

		if processed == 0 {
			return nil
		}
	}
}

// ListDLQ returns decoded items from the dead-letter stream.
func (c *Consumer) ListDLQ(ctx context.Context, limit int) ([]DLQItem, error) {
	if limit <= 0 {
		limit = 50
	}

	resp := c.client.Do(ctx, c.client.B().Xrange().Key(c.dlqKey).Start("-").End("+").Count(int64(limit)).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return nil, fmt.Errorf("xrange dlq: %w", err)
	}

	entries, err := resp.AsXRange()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return nil, nil
		}

		return nil, fmt.Errorf("decode dlq xrange: %w", err)
	}

	items := make([]DLQItem, 0, len(entries))
	for _, entry := range entries {
		task, err := parseTask(entry.FieldValues)
		if err != nil {
			if c.logger != nil {
				c.logger.Warn("memory_dlq_entry_malformed", slog.String("entry_id", entry.ID), slog.Any("error", err))
			}

			continue
		}

		items = append(items, DLQItem{ID: entry.ID, Task: task})
	}

	return items, nil
}

// RequeueDLQ republishes one dead-letter item back to the main stream.
func (c *Consumer) RequeueDLQ(ctx context.Context, id string) error {
	resp := c.client.Do(ctx, c.client.B().Xrange().Key(c.dlqKey).Start(id).End(id).Count(1).Build())
	if err := resp.Error(); err != nil {
		return fmt.Errorf("load dlq entry: %w", err)
	}

	entries, err := resp.AsXRange()
	if err != nil {
		return fmt.Errorf("decode dlq entry: %w", err)
	}

	if len(entries) == 0 {
		return errors.New("dlq entry not found")
	}

	task, err := parseTask(entries[0].FieldValues)
	if err != nil {
		return fmt.Errorf("parse dlq task %s: %w", id, err)
	}

	task.Attempts = 0
	task.LastError = ""
	task.FailedAt = time.Time{}

	if err := c.atomicRequeue(ctx, id, &task); err != nil {
		return fmt.Errorf("requeue dlq task %s: %w", id, err)
	}

	return nil
}

func (c *Consumer) atomicRequeue(ctx context.Context, dlqEntryID string, task *CaptureTask) error {
	fields := taskFields(task)

	args := []string{dlqEntryID, strconv.Itoa(len(fields))}

	keys := make([]string, 0, len(fields))
	for k := range fields {
		keys = append(keys, k)
	}

	sort.Strings(keys)

	for _, k := range keys {
		args = append(args, k, fields[k])
	}

	evalCmd := c.client.B().Arbitrary("EVAL", requeueDLQLua, "2").Args(c.dlqKey, c.streamKey).Args(args...).Build()
	if err := c.client.Do(ctx, evalCmd).Error(); err != nil {
		return fmt.Errorf("atomic requeue dlq task %s: %w", dlqEntryID, err)
	}

	return nil
}

func (c *Consumer) ensureGroup(ctx context.Context) error {
	cmd := c.client.B().XgroupCreate().Key(c.streamKey).Group(c.group).Id("0").Mkstream().Build()
	if err := c.client.Do(ctx, cmd).Error(); err != nil {
		msg := strings.ToUpper(strings.TrimSpace(err.Error()))
		if strings.Contains(msg, "BUSYGROUP") {
			return nil
		}

		return fmt.Errorf("create capture consumer group: %w", err)
	}

	return nil
}

func (c *Consumer) reclaim(ctx context.Context, count int64) (int, error) {
	resp := c.client.Do(ctx, c.client.B().Xautoclaim().Key(c.streamKey).Group(c.group).Consumer(c.consumer).MinIdleTime(strconv.FormatInt(c.claimIdle.Milliseconds(), 10)).Start("0-0").Count(count).Build())
	if err := ignoreNilValkey(resp.Error()); err != nil {
		return 0, fmt.Errorf("xautoclaim capture stream: %w", err)
	}

	parts, err := resp.ToArray()
	if err != nil {
		return 0, fmt.Errorf("decode xautoclaim capture stream: %w", err)
	}

	if len(parts) < 2 {
		return 0, nil
	}

	entries, err := parts[1].AsXRange()
	if err != nil {
		return 0, fmt.Errorf("decode claimed capture entries: %w", err)
	}

	processed, err := c.processEntries(ctx, entries)
	if err != nil {
		return processed, fmt.Errorf("process reclaimed capture tasks: %w", err)
	}

	return processed, nil
}

func (c *Consumer) consume(ctx context.Context, id string, count int64, block time.Duration) (int, error) {
	resp := c.xreadgroup(ctx, id, count, block)
	if err := ignoreNilValkey(resp.Error()); err != nil {
		return 0, fmt.Errorf("xreadgroup capture stream: %w", err)
	}

	streams, err := resp.AsXRead()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return 0, nil
		}

		return 0, fmt.Errorf("decode xreadgroup capture stream: %w", err)
	}

	entries := streams[c.streamKey]
	if len(entries) == 0 {
		return 0, nil
	}

	processed, err := c.processEntries(ctx, entries)
	if err != nil {
		return processed, fmt.Errorf("process consumed capture tasks: %w", err)
	}

	return processed, nil
}

func (c *Consumer) handleEntry(ctx context.Context, entry valkey.XRangeEntry) error {
	task, err := parseTask(entry.FieldValues)
	if err != nil {
		if c.logger != nil {
			c.logger.Warn("memory_capture_task_malformed", slog.String("entry_id", entry.ID), slog.Any("error", err))
		}

		if ackErr := c.ack(ctx, entry.ID); ackErr != nil {
			return fmt.Errorf("ack malformed capture task %s: %w", entry.ID, ackErr)
		}

		return nil
	}

	if err := c.processor.Process(ctx, task); err != nil {
		if handleErr := c.handleFailedEntry(ctx, entry.ID, &task, err); handleErr != nil {
			return fmt.Errorf("handle failed capture task %s: %w", entry.ID, handleErr)
		}

		return nil
	}

	if c.logger != nil {
		c.logger.Info("memory_capture_task_processed", slog.String("entry_id", entry.ID), slog.String("room", task.RoomID), slog.String("user_id", task.UserID))
	}

	if err := c.ack(ctx, entry.ID); err != nil {
		return fmt.Errorf("ack processed capture task %s: %w", entry.ID, err)
	}

	return nil
}

func (c *Consumer) handleFailedEntry(ctx context.Context, entryID string, task *CaptureTask, processErr error) error {
	failedTask(task, processErr)

	if c.logger != nil {
		c.logger.Warn("memory_capture_task_failed", slog.String("entry_id", entryID), slog.String("room", task.RoomID), slog.String("user_id", task.UserID), slog.Int("attempt", task.Attempts), slog.Int("max_retries", c.maxRetries), slog.Any("error", processErr))
	}

	if err := c.publishRetryTask(ctx, task, processErr); err != nil {
		return fmt.Errorf("publish failed capture task %s: %w", entryID, err)
	}

	if err := c.ack(ctx, entryID); err != nil {
		return fmt.Errorf("ack failed capture task %s: %w", entryID, err)
	}

	return nil
}

func (c *Consumer) publishRetryTask(ctx context.Context, task *CaptureTask, processErr error) error {
	target := c.failureTarget(task.Attempts)
	if err := NewPublisher(c.client, target.streamKey).Publish(ctx, *task); err != nil {
		return fmt.Errorf("%s after %w: %w", target.action, processErr, err)
	}

	if c.logger != nil {
		if target.streamKey == c.dlqKey {
			c.logger.Warn("memory_capture_task_dlq", slog.String("room", task.RoomID), slog.String("user_id", task.UserID), slog.Int("attempt", task.Attempts))
		} else {
			c.logger.Info("memory_capture_task_requeued", slog.String("room", task.RoomID), slog.String("user_id", task.UserID), slog.Int("attempt", task.Attempts))
		}
	}

	return nil
}

func (c *Consumer) ack(ctx context.Context, entryID string) error {
	if err := c.client.Do(ctx, c.client.B().Xack().Key(c.streamKey).Group(c.group).Id(entryID).Build()).Error(); err != nil {
		return fmt.Errorf("xack capture task %s: %w", entryID, err)
	}

	return nil
}

func failedTask(task *CaptureTask, processErr error) {
	if task == nil {
		return
	}

	task.Attempts++

	task.LastError = processErr.Error()
	task.FailedAt = time.Now().UTC()
}

func (c *Consumer) failureTarget(attempts int) failureTarget {
	if attempts >= c.maxRetries {
		return failureTarget{streamKey: c.dlqKey, action: "publish capture task to dlq"}
	}

	return failureTarget{streamKey: c.streamKey, action: "requeue capture task"}
}

func (c *Consumer) xreadgroup(ctx context.Context, id string, count int64, block time.Duration) valkey.ValkeyResult {
	if block > 0 {
		return c.client.Do(ctx, c.client.B().Xreadgroup().Group(c.group, c.consumer).Count(count).Block(block.Milliseconds()).Streams().Key(c.streamKey).Id(id).Build())
	}

	return c.client.Do(ctx, c.client.B().Xreadgroup().Group(c.group, c.consumer).Count(count).Streams().Key(c.streamKey).Id(id).Build())
}

func (c *Consumer) processEntries(ctx context.Context, entries []valkey.XRangeEntry) (int, error) {
	processed := 0

	for _, entry := range entries {
		if err := c.handleEntry(ctx, entry); err != nil {
			if c.logger != nil {
				c.logger.Warn("handle_entry_ack_failed",
					slog.String("entry_id", entry.ID),
					slog.Any("error", err),
				)
			}

			continue
		}

		processed++
	}

	return processed, nil
}

func ignoreNilValkey(err error) error {
	if valkey.IsValkeyNil(err) {
		return nil
	}

	return err
}

func parseTask(fields map[string]string) (CaptureTask, error) {
	var task CaptureTask

	when, err := parseOptionalTimestamp(fields["when"], "when")
	if err != nil {
		return task, fmt.Errorf("parse capture task timestamp: %w", err)
	}

	task.When = when
	task.CaptureID = strings.TrimSpace(fields["captureId"])
	task.RoomID = strings.TrimSpace(fields["roomId"])
	task.UserID = strings.TrimSpace(fields["userId"])
	task.ThreadID = strings.TrimSpace(fields["threadId"])
	task.Prompt = fields["prompt"]
	task.Answer = fields["answer"]
	task.ModelAnswer = fields["modelAnswer"]
	task.Model = strings.TrimSpace(fields["model"])
	task.LastError = fields["lastError"]

	failedAt, err := parseOptionalTimestamp(fields["failedAt"], "failedAt")
	if err != nil {
		return task, fmt.Errorf("parse capture task failedAt: %w", err)
	}

	task.FailedAt = failedAt

	attempts, err := parseOptionalInt(fields["attempts"], "attempts")
	if err != nil {
		return task, fmt.Errorf("parse capture task attempts: %w", err)
	}

	task.Attempts = attempts
	if task.RoomID == "" || strings.TrimSpace(task.Prompt) == "" {
		return task, errors.New("capture task missing roomId or prompt")
	}

	if task.When.IsZero() {
		task.When = time.Now().UTC()
	}

	return task, nil
}

func parseOptionalTimestamp(raw, field string) (time.Time, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return time.Time{}, nil
	}

	parsed, err := time.Parse(time.RFC3339Nano, trimmed)
	if err != nil {
		return time.Time{}, fmt.Errorf("parse %s: %w", field, err)
	}

	return parsed.UTC(), nil
}

func parseOptionalInt(raw, field string) (int, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return 0, nil
	}

	parsed, err := strconv.Atoi(trimmed)
	if err != nil {
		return 0, fmt.Errorf("parse %s: %w", field, err)
	}

	return parsed, nil
}

func taskFields(task *CaptureTask) map[string]string {
	if task == nil {
		return map[string]string{}
	}

	fields := map[string]string{
		"captureId":   strings.TrimSpace(task.CaptureID),
		"roomId":      strings.TrimSpace(task.RoomID),
		"userId":      strings.TrimSpace(task.UserID),
		"threadId":    strings.TrimSpace(task.ThreadID),
		"prompt":      task.Prompt,
		"answer":      task.Answer,
		"modelAnswer": task.ModelAnswer,
		"model":       strings.TrimSpace(task.Model),
		"when":        task.When.UTC().Format(time.RFC3339Nano),
		"attempts":    strconv.Itoa(task.Attempts),
	}
	if trimmed := strings.TrimSpace(task.LastError); trimmed != "" {
		fields["lastError"] = trimmed
	}

	if !task.FailedAt.IsZero() {
		fields["failedAt"] = task.FailedAt.UTC().Format(time.RFC3339Nano)
	}

	return fields
}
