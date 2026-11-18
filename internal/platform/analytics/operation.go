package analytics

import "context"

type operationKey struct{}

func WithOperation(ctx context.Context, operation string) context.Context {
	return context.WithValue(ctx, operationKey{}, operation)
}

func Operation(ctx context.Context, fallback string) string {
	if operation, ok := ctx.Value(operationKey{}).(string); ok && label(operation) {
		return operation
	}

	return fallback
}
