package webhookinbox

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
)

func TestRepositoryValidatesRetentionBeforeRuntimeStarts(t *testing.T) {
	t.Parallel()

	// 생성자는 쿼리를 실행하지 않는다. 연결되지 않은 pool로도 설정 오류를 즉시 판정한다.
	pool := &pgxpool.Pool{}
	if _, err := NewRepository(pool, WithInboxPolicy(time.Minute, time.Hour)); err == nil {
		t.Fatal("repository accepted retention shorter than the common replay horizon")
	}

	if _, err := NewRepository(nil); err == nil {
		t.Fatal("repository accepted a missing pool")
	}

	if _, err := NewRepository(pool, WithInboxPolicy(time.Minute, 7*24*time.Hour)); err != nil {
		t.Fatalf("valid startup policy: %v", err)
	}
}
