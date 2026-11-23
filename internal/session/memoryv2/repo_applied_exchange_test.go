package memoryv2

import "testing"

func TestMarkerRemovalAllowsOnlyThatExchangeAgain(t *testing.T) {
	repo := newTestRepository(t)
	ctx := t.Context()
	p := AppendParams{SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, TTLSeconds: 60}

	for _, key := range []string{"keep", "remove"} {
		p.IdempotencyKey = key
		if err := repo.AppendExchange(ctx, p); err != nil {
			t.Fatal(err)
		}
	}

	for range 2 {
		if err := repo.RemoveAppliedExchange(ctx, testSID, " remove "); err != nil {
			t.Fatal(err)
		}
	}

	for _, key := range []string{"keep", "remove"} {
		p.IdempotencyKey = key
		if err := repo.AppendExchange(ctx, p); err != nil {
			t.Fatal(err)
		}
	}

	if got := mustLoadSnapshot(t, repo, testSID, "replayed"); got.RecentMeta.ExchangeSeq != 3 {
		t.Fatal("wrong exchange replayed")
	}
}
