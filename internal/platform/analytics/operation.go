package analytics

import "context"

type operationKey struct{}

// WithOperation는 동일 provider를 쓰는 문맥 처리와 답변 생성의 용도를 구분합니다.
func WithOperation(ctx context.Context, operation string) context.Context {
	return context.WithValue(ctx, operationKey{}, operation)
}

// Operation은 호출자가 지정한 bounded 용도 또는 provider 기본 용도를 반환합니다.
func Operation(ctx context.Context, fallback string) string {
	if operation, ok := ctx.Value(operationKey{}).(string); ok && label(operation) {
		return operation
	}

	return fallback
}
