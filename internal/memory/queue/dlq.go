package queue

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"slices"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"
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

	args := make([]string, 0, 2+2*len(fields))

	args = append(args, dlqEntryID, strconv.Itoa(len(fields)))

	keys := make([]string, 0, len(fields))
	for k := range fields {
		keys = append(keys, k)
	}

	slices.Sort(keys)

	for _, k := range keys {
		args = append(args, k, fields[k])
	}

	evalCmd := c.client.B().Arbitrary("EVAL", requeueDLQLua, "2").Args(c.dlqKey, c.streamKey).Args(args...).Build()
	if err := c.client.Do(ctx, evalCmd).Error(); err != nil {
		return fmt.Errorf("atomic requeue dlq task %s: %w", dlqEntryID, err)
	}

	return nil
}
