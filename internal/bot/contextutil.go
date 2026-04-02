//nolint:wsl_v5 // 작은 헬퍼는 분기와 반환을 바로 인접하게 둔다.
package bot

import (
	"context"
	"time"
)

func withDetachedTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	base := context.WithoutCancel(ctx)
	if timeout <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, timeout)
}
