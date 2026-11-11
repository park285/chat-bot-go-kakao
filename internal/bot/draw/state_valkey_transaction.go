package draw

import (
	"context"
	"fmt"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"
)

// drawStateTransactionCommand의 subject는 오류 문구에서 명령 대상을 가리키며, wantOK면 EXEC 결과가 OK여야 한다.
type drawStateTransactionCommand struct {
	command valkey.Completed
	subject string
	wantOK  bool
}

// storeDrawStateCommands는 alias 레코드 쓰기와 같은 MULTI에서 인덱스 만료 시각·크기를 갱신하는 명령을 만든다.
func storeDrawStateCommands(
	builder valkey.Builder,
	keys []string,
	raw string,
	ttl time.Duration,
	now time.Time,
) []drawStateTransactionCommand {
	commands := make([]drawStateTransactionCommand, 0, len(keys)+2)
	expiries := builder.Zadd().Key(drawStateIndexExpiryKey).ScoreMember()
	sizes := builder.Hset().Key(drawStateIndexBytesKey).FieldValue()
	expiresAt := float64(now.Add(ttl).UnixMilli())
	size := strconv.Itoa(len(raw))

	for _, key := range keys {
		commands = append(commands, drawStateTransactionCommand{
			command: builder.Set().Key(key).Value(raw).Px(ttl).Build(),
			subject: fmt.Sprintf("draw state record %q", key),
			wantOK:  true,
		})
		expiries = expiries.ScoreMember(expiresAt, key)
		sizes = sizes.FieldValue(key, size)
	}

	return append(commands,
		drawStateTransactionCommand{command: expiries.Build(), subject: "draw state index expiry"},
		drawStateTransactionCommand{command: sizes.Build(), subject: "draw state index bytes"},
	)
}

func runDrawStateTransaction(ctx context.Context, client valkey.CommandClient, commands []drawStateTransactionCommand) error {
	batch := make([]valkey.Completed, 0, len(commands)+2)

	batch = append(batch, client.B().Multi().Build())

	for _, command := range commands {
		batch = append(batch, command.command)
	}

	batch = append(batch, client.B().Exec().Build())

	responses := client.DoMulti(ctx, batch...)
	if len(responses) != len(batch) {
		return fmt.Errorf(
			"validate draw state transaction start: draw state transaction response count %d, want %d",
			len(responses),
			len(batch),
		)
	}

	if startErr := validateDrawStateTransactionStart(responses); startErr != nil {
		return fmt.Errorf("validate draw state transaction start: %w", startErr)
	}

	if queueErr := validateDrawStateTransactionQueue(responses, commands); queueErr != nil {
		return fmt.Errorf("validate queued draw state records: %w", queueErr)
	}

	if resultsErr := validateDrawStateTransactionResults(responses[len(responses)-1], commands); resultsErr != nil {
		return fmt.Errorf("validate executed draw state records: %w", resultsErr)
	}

	return nil
}

func validateDrawStateTransactionStart(responses []valkey.ValkeyResult) error {
	if startErr := responses[0].Error(); startErr != nil {
		return fmt.Errorf("start draw state transaction: %w", startErr)
	}

	status, statusErr := responses[0].ToString()
	if statusErr != nil {
		return fmt.Errorf("read draw state transaction start response: %w", statusErr)
	}

	if status != "OK" {
		return fmt.Errorf("draw state transaction start response %q, want OK", status)
	}

	return nil
}

func validateDrawStateTransactionQueue(responses []valkey.ValkeyResult, commands []drawStateTransactionCommand) error {
	for i, command := range commands {
		response := responses[i+1]
		if responseErr := response.Error(); responseErr != nil {
			return fmt.Errorf("queue %s: %w", command.subject, responseErr)
		}

		status, statusErr := response.ToString()
		if statusErr != nil {
			return fmt.Errorf("read queued %s response: %w", command.subject, statusErr)
		}

		if status != "QUEUED" {
			return fmt.Errorf("queued %s response %q, want QUEUED", command.subject, status)
		}
	}

	return nil
}

func validateDrawStateTransactionResults(exec valkey.ValkeyResult, commands []drawStateTransactionCommand) error {
	if execErr := exec.Error(); execErr != nil {
		return fmt.Errorf("execute draw state transaction: %w", execErr)
	}

	results, resultsErr := exec.ToArray()
	if resultsErr != nil {
		return fmt.Errorf("read draw state transaction results: %w", resultsErr)
	}

	if len(results) != len(commands) {
		return fmt.Errorf("draw state transaction result count %d, want %d", len(results), len(commands))
	}

	for i, command := range commands {
		if resultErr := results[i].Error(); resultErr != nil {
			return fmt.Errorf("execute %s: %w", command.subject, resultErr)
		}

		if !command.wantOK {
			continue
		}

		status, statusErr := results[i].ToString()
		if statusErr != nil {
			return fmt.Errorf("read executed %s response: %w", command.subject, statusErr)
		}

		if status != "OK" {
			return fmt.Errorf("executed %s response %q, want OK", command.subject, status)
		}
	}

	return nil
}
