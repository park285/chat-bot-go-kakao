package draw

import (
	"context"
	"fmt"
	"time"

	"github.com/valkey-io/valkey-go"
)

func storeDrawStateTransaction(
	ctx context.Context,
	client valkey.CommandClient,
	keys []string,
	raw string,
	ttl time.Duration,
) error {
	commands := make([]valkey.Completed, 0, len(keys)+2)

	commands = append(commands, client.B().Multi().Build())

	for _, key := range keys {
		commands = append(commands, client.B().Set().Key(key).Value(raw).Px(ttl).Build())
	}

	commands = append(commands, client.B().Exec().Build())

	responses := client.DoMulti(ctx, commands...)
	if len(responses) != len(commands) {
		return fmt.Errorf(
			"validate draw state transaction start: draw state transaction response count %d, want %d",
			len(responses),
			len(commands),
		)
	}

	if startErr := validateDrawStateTransactionStart(responses, len(commands)); startErr != nil {
		return fmt.Errorf("validate draw state transaction start: %w", startErr)
	}

	if queueErr := validateDrawStateTransactionQueue(responses, keys); queueErr != nil {
		return fmt.Errorf("validate queued draw state records: %w", queueErr)
	}

	if resultsErr := validateDrawStateTransactionResults(responses[len(responses)-1], keys); resultsErr != nil {
		return fmt.Errorf("validate executed draw state records: %w", resultsErr)
	}

	return nil
}

func validateDrawStateTransactionStart(responses []valkey.ValkeyResult, commandCount int) error {
	if len(responses) != commandCount {
		return fmt.Errorf("draw state transaction response count %d, want %d", len(responses), commandCount)
	}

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

func validateDrawStateTransactionQueue(responses []valkey.ValkeyResult, keys []string) error {
	if responses == nil {
		return fmt.Errorf("draw state transaction response count 0, want at least %d", len(keys)+2)
	}

	if len(responses) < len(keys)+2 {
		return fmt.Errorf("draw state transaction response count %d, want at least %d", len(responses), len(keys)+2)
	}

	for i, key := range keys {
		response := responses[i+1]
		if responseErr := response.Error(); responseErr != nil {
			return fmt.Errorf("queue draw state record %q: %w", key, responseErr)
		}

		status, statusErr := response.ToString()
		if statusErr != nil {
			return fmt.Errorf("read queued draw state record %q response: %w", key, statusErr)
		}

		if status != "QUEUED" {
			return fmt.Errorf("queued draw state record %q response %q, want QUEUED", key, status)
		}
	}

	return nil
}

func validateDrawStateTransactionResults(exec valkey.ValkeyResult, keys []string) error {
	if execErr := exec.Error(); execErr != nil {
		return fmt.Errorf("execute draw state transaction: %w", execErr)
	}

	results, resultsErr := exec.ToArray()
	if resultsErr != nil {
		return fmt.Errorf("read draw state transaction results: %w", resultsErr)
	}

	if len(results) != len(keys) {
		return fmt.Errorf("draw state transaction result count %d, want %d", len(results), len(keys))
	}

	for i, key := range keys {
		if resultErr := results[i].Error(); resultErr != nil {
			return fmt.Errorf("execute draw state record %q: %w", key, resultErr)
		}

		status, statusErr := results[i].ToString()
		if statusErr != nil {
			return fmt.Errorf("read executed draw state record %q response: %w", key, statusErr)
		}

		if status != "OK" {
			return fmt.Errorf("executed draw state record %q response %q, want OK", key, status)
		}
	}

	return nil
}
