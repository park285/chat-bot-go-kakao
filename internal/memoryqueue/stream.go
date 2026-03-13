package memoryqueue

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"
)

type CaptureTask struct {
	RoomID    string    `json:"roomId"`
	UserID    string    `json:"userId"`
	ThreadID  string    `json:"threadId,omitempty"`
	Prompt    string    `json:"prompt"`
	Answer    string    `json:"answer"`
	When      time.Time `json:"when"`
	Attempts  int       `json:"attempts"`
	LastError string    `json:"lastError,omitempty"`
	FailedAt  time.Time `json:"failedAt,omitempty"`
}

type DLQItem struct {
	ID   string      `json:"id"`
	Task CaptureTask `json:"task"`
}

type Publisher struct {
	client    valkey.Client
	streamKey string
}

func NewPublisher(client valkey.Client, streamKey string) *Publisher {
	return &Publisher{client: client, streamKey: strings.TrimSpace(streamKey)}
}

func (p *Publisher) Publish(ctx context.Context, task CaptureTask) error {
	if p == nil || p.client == nil {
		return errors.New("memory queue publisher unavailable")
	}
	if strings.TrimSpace(p.streamKey) == "" {
		return errors.New("memory queue stream key is empty")
	}
	fields := taskFields(task)
	cmd := p.client.B().Xadd().Key(p.streamKey).Id("*").FieldValue()
	for key, value := range fields {
		cmd = cmd.FieldValue(key, value)
	}
	if err := p.client.Do(ctx, cmd.Build()).Error(); err != nil {
		return fmt.Errorf("xadd capture task: %w", err)
	}
	return nil
}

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

type Processor interface {
	Process(ctx context.Context, task CaptureTask) error
}

type Consumer struct {
	client     valkey.Client
	streamKey  string
	dlqKey     string
	group      string
	consumer   string
	block      time.Duration
	maxRetries int
	claimIdle  time.Duration
	logger     *slog.Logger
	processor  Processor
}

func NewConsumer(client valkey.Client, processor Processor, opt ConsumerOptions) *Consumer {
	if opt.Block <= 0 {
		opt.Block = time.Second
	}
	if opt.MaxRetries < 1 {
		opt.MaxRetries = 5
	}
	if opt.ClaimIdle <= 0 {
		opt.ClaimIdle = time.Minute
	}
	if strings.TrimSpace(opt.Consumer) == "" {
		opt.Consumer = opt.Group
	}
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

func (c *Consumer) Run(ctx context.Context) error {
	if c == nil || c.client == nil || c.processor == nil {
		return errors.New("memory queue consumer unavailable")
	}
	if err := c.ensureGroup(ctx); err != nil {
		return err
	}
	if err := c.drainPending(ctx, 10); err != nil {
		return err
	}
	for {
		if ctx.Err() != nil {
			return ctx.Err()
		}
		reclaimed, err := c.reclaim(ctx, 10)
		if err != nil {
			return err
		}
		if reclaimed > 0 {
			continue
		}
		if _, err := c.consume(ctx, ">", 10, c.block); err != nil {
			return err
		}
	}
}

func (c *Consumer) drainPending(ctx context.Context, count int64) error {
	for {
		processed, err := c.consume(ctx, "0", count, 0)
		if err != nil {
			return err
		}
		if processed == 0 {
			return nil
		}
	}
}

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
			continue
		}
		items = append(items, DLQItem{ID: entry.ID, Task: task})
	}
	return items, nil
}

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
		return fmt.Errorf("dlq entry not found")
	}
	task, err := parseTask(entries[0].FieldValues)
	if err != nil {
		return err
	}
	task.Attempts = 0
	task.LastError = ""
	task.FailedAt = time.Time{}
	if err := NewPublisher(c.client, c.streamKey).Publish(ctx, task); err != nil {
		return err
	}
	if err := c.client.Do(ctx, c.client.B().Xdel().Key(c.dlqKey).Id(id).Build()).Error(); err != nil {
		return fmt.Errorf("delete dlq entry: %w", err)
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
	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return 0, nil
		}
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
	processed := 0
	for _, entry := range entries {
		if err := c.handleEntry(ctx, entry); err != nil {
			return processed, err
		}
		processed++
	}
	return processed, nil
}

func (c *Consumer) consume(ctx context.Context, id string, count int64, block time.Duration) (int, error) {
	var resp valkey.ValkeyResult
	if block > 0 {
		resp = c.client.Do(ctx, c.client.B().Xreadgroup().Group(c.group, c.consumer).Count(count).Block(block.Milliseconds()).Streams().Key(c.streamKey).Id(id).Build())
	} else {
		resp = c.client.Do(ctx, c.client.B().Xreadgroup().Group(c.group, c.consumer).Count(count).Streams().Key(c.streamKey).Id(id).Build())
	}
	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return 0, nil
		}
		return 0, fmt.Errorf("xreadgroup capture stream: %w", err)
	}
	streams, err := resp.AsXRead()
	if err != nil {
		return 0, fmt.Errorf("decode xreadgroup capture stream: %w", err)
	}
	entries := streams[c.streamKey]
	if len(entries) == 0 {
		return 0, nil
	}
	processed := 0
	for _, entry := range entries {
		if err := c.handleEntry(ctx, entry); err != nil {
			return processed, err
		}
		processed++
	}
	return processed, nil
}

func (c *Consumer) handleEntry(ctx context.Context, entry valkey.XRangeEntry) error {
	task, err := parseTask(entry.FieldValues)
	if err != nil {
		if c.logger != nil {
			c.logger.Warn("skip malformed capture task", slog.String("entry_id", entry.ID), slog.Any("error", err))
		}
		return c.ack(ctx, entry.ID)
	}
	if err := c.processor.Process(ctx, task); err == nil {
		return c.ack(ctx, entry.ID)
	} else {
		task.Attempts++
		task.LastError = err.Error()
		task.FailedAt = time.Now().UTC()
		if task.Attempts >= c.maxRetries {
			if dlqErr := NewPublisher(c.client, c.dlqKey).Publish(ctx, task); dlqErr != nil {
				return fmt.Errorf("publish capture task to dlq after %w: %w", err, dlqErr)
			}
		} else {
			if publishErr := NewPublisher(c.client, c.streamKey).Publish(ctx, task); publishErr != nil {
				return fmt.Errorf("requeue capture task after %w: %w", err, publishErr)
			}
		}
		return c.ack(ctx, entry.ID)
	}
}

func (c *Consumer) ack(ctx context.Context, entryID string) error {
	if err := c.client.Do(ctx, c.client.B().Xack().Key(c.streamKey).Group(c.group).Id(entryID).Build()).Error(); err != nil {
		return fmt.Errorf("xack capture task %s: %w", entryID, err)
	}
	return nil
}

func parseTask(fields map[string]string) (CaptureTask, error) {
	var task CaptureTask
	if when := strings.TrimSpace(fields["when"]); when != "" {
		parsed, err := time.Parse(time.RFC3339Nano, when)
		if err != nil {
			return task, fmt.Errorf("parse when: %w", err)
		}
		task.When = parsed.UTC()
	}
	task.RoomID = strings.TrimSpace(fields["roomId"])
	task.UserID = strings.TrimSpace(fields["userId"])
	task.ThreadID = strings.TrimSpace(fields["threadId"])
	task.Prompt = fields["prompt"]
	task.Answer = fields["answer"]
	task.LastError = fields["lastError"]
	if failedAt := strings.TrimSpace(fields["failedAt"]); failedAt != "" {
		parsed, err := time.Parse(time.RFC3339Nano, failedAt)
		if err != nil {
			return task, fmt.Errorf("parse failedAt: %w", err)
		}
		task.FailedAt = parsed.UTC()
	}
	if attempts := strings.TrimSpace(fields["attempts"]); attempts != "" {
		parsed, err := strconv.Atoi(attempts)
		if err != nil {
			return task, fmt.Errorf("parse attempts: %w", err)
		}
		task.Attempts = parsed
	}
	if task.RoomID == "" || strings.TrimSpace(task.Prompt) == "" {
		return task, errors.New("capture task missing roomId or prompt")
	}
	if task.When.IsZero() {
		task.When = time.Now().UTC()
	}
	return task, nil
}

func taskFields(task CaptureTask) map[string]string {
	fields := map[string]string{
		"roomId":   strings.TrimSpace(task.RoomID),
		"userId":   strings.TrimSpace(task.UserID),
		"threadId": strings.TrimSpace(task.ThreadID),
		"prompt":   task.Prompt,
		"answer":   task.Answer,
		"when":     task.When.UTC().Format(time.RFC3339Nano),
		"attempts": strconv.Itoa(task.Attempts),
	}
	if trimmed := strings.TrimSpace(task.LastError); trimmed != "" {
		fields["lastError"] = trimmed
	}
	if !task.FailedAt.IsZero() {
		fields["failedAt"] = task.FailedAt.UTC().Format(time.RFC3339Nano)
	}
	return fields
}
