package webhookinbox

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/v4/iris"
)

func TestRepositoryValidatesRetentionBeforeRuntimeStarts(t *testing.T) {
	t.Parallel()

	// 생성자는 쿼리를 실행하지 않는다. 연결되지 않은 pool로도 설정 오류를 즉시 판정한다.
	pool := &pgxpool.Pool{}
	if _, err := NewRepository(pool, InboxPolicy{Lease: time.Minute, TerminalRetention: time.Hour}); err == nil {
		t.Fatal("repository accepted retention shorter than the Iris admission retention")
	}

	if _, err := NewRepository(pool, InboxPolicy{Lease: time.Minute, TerminalRetention: iris.ReplyAdmissionRetention}); err == nil {
		t.Fatal("repository accepted retention equal to the Iris admission retention")
	}

	if _, err := NewRepository(pool, InboxPolicy{TerminalRetention: 8 * 24 * time.Hour}); err == nil {
		t.Fatal("repository accepted a missing claim lease")
	}

	if _, err := NewRepository(nil, testInboxPolicy); err == nil {
		t.Fatal("repository accepted a missing pool")
	}

	if _, err := NewRepository(pool, InboxPolicy{Lease: time.Minute, TerminalRetention: 8 * 24 * time.Hour}); err != nil {
		t.Fatalf("valid startup policy: %v", err)
	}
}
