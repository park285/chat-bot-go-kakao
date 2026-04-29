package memoryqueue

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"sync/atomic"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
)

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

func (c *Consumer) ack(ctx context.Context, entryID string) error {
	if err := c.client.Do(ctx, c.client.B().Xack().Key(c.streamKey).Group(c.group).Id(entryID).Build()).Error(); err != nil {
		return fmt.Errorf("xack capture task %s: %w", entryID, err)
	}

	return nil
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
