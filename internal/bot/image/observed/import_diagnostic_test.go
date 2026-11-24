package observed

import (
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestObservedRefusalIdentifiesDatabaseFailureWithoutRowData(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	pool := migrateddb.New(t)

	if _, err := pool.Exec(ctx, `ALTER TABLE public.observed_image_context ADD CONSTRAINT private_import_fixture CHECK (false)`); err != nil {
		t.Fatal(err)
	}

	src := miniredis.RunT(t)
	now := time.Now().UTC().Truncate(time.Millisecond)
	src.SetTime(now)
	seedObservedAliases(t, src, now)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{src.Addr()}, DisableCache: true, ForceSingleClient: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(client.Close)

	err = pgx.BeginFunc(ctx, pool, func(tx pgx.Tx) error {
		_, copyErr := ImportValkey(ctx, client, tx)
		return copyErr
	})
	if err == nil || valkeyimport.Diagnostic(err) != "destination-write SQLSTATE=23514" || strings.Contains(err.Error(), "private_import_fixture") || strings.Contains(err.Error(), KeyPrefix) {
		t.Fatal("missing safe database phase or diagnostic contained source metadata")
	}
}

func TestObservedIndexRejectsNanosecondsWithoutChangingSource(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	client := testutil.NewValkeyClient(t)

	const (
		nanos  = 1795401062122204416
		member = KeyPrefix + "fixture:anchor:unit"
	)

	if err := client.Do(ctx, client.B().Zadd().Key(observedIndexKey).ScoreMember().ScoreMember(nanos, member).Build()).Error(); err != nil {
		t.Fatal(err)
	}

	if _, err := readObservedIndex(ctx, client); valkeyimport.Diagnostic(err) != "source-index" {
		t.Fatal("nanosecond score accepted as milliseconds")
	}

	score, err := client.Do(ctx, client.B().Zscore().Key(observedIndexKey).Member(member).Build()).AsFloat64()
	if err != nil || score != nanos {
		t.Fatal("rejected import changed the source index")
	}
}
