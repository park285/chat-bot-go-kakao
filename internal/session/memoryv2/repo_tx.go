package memoryv2

import (
	"context"
	"fmt"

	"github.com/valkey-io/valkey-go"
)

func runTransaction(
	ctx context.Context,
	client valkey.Client,
	routingKey string,
	build func(valkey.Builder) []valkey.Completed,
) ([]valkey.ValkeyMessage, error) {
	var execResults []valkey.ValkeyMessage

	err := client.Dedicated(func(dedicated valkey.DedicatedClient) error {
		builder := dedicated.B()
		if err := dedicated.Do(ctx, builder.Exists().Key(routingKey).Build()).Error(); err != nil && !valkey.IsValkeyNil(err) {
			return fmt.Errorf("route transaction to %s: %w", routingKey, err)
		}

		commands := build(builder)
		multi := make([]valkey.Completed, 0, len(commands)+2)

		multi = append(multi, builder.Multi().Build())
		multi = append(multi, commands...)
		multi = append(multi, builder.Exec().Build())

		results := dedicated.DoMulti(ctx, multi...)
		if len(results) != len(multi) {
			return fmt.Errorf("transaction result count = %d, want %d", len(results), len(multi))
		}

		for index, result := range results {
			if err := result.Error(); err != nil && !valkey.IsValkeyNil(err) {
				return fmt.Errorf("transaction response %d: %w", index, err)
			}
		}

		exec, err := results[len(results)-1].ToArray()
		if err != nil {
			return fmt.Errorf("transaction exec: %w", err)
		}

		if len(exec) != len(commands) {
			return fmt.Errorf("transaction exec result count = %d, want %d", len(exec), len(commands))
		}

		if err := firstMessageError(exec...); err != nil {
			return fmt.Errorf("transaction command: %w", err)
		}

		execResults = exec

		return nil
	})
	if err != nil {
		return nil, fmt.Errorf("run valkey transaction: %w", err)
	}

	return execResults, nil
}

func firstMessageError(messages ...valkey.ValkeyMessage) error {
	for index := range messages {
		if err := messages[index].Error(); err != nil && !valkey.IsValkeyNil(err) {
			return fmt.Errorf("message error: %w", err)
		}
	}

	return nil
}
