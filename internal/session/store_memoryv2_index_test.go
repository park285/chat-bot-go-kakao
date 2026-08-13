package session

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestAppendIndexesManagedSessionsOnly(t *testing.T) {
	t.Parallel()

	const managedSID = "01JQZ0R8V5N2QX8T4WYK3ZB7HD"

	for _, testCase := range []struct {
		name       string
		appendPair func(t *testing.T, store *Store) error
		wantIndex  []string
	}{
		{
			name: "room scope append",
			appendPair: func(t *testing.T, store *Store) error {
				t.Helper()

				return store.AppendTurnPairIdempotent(t.Context(), "room-1", "thread-1", "user-1", "질문", "답변", cliproxy.TokenUsage{}, "", "idem-scope")
			},
			wantIndex: nil,
		},
		{
			name: "managed session append",
			appendPair: func(t *testing.T, store *Store) error {
				t.Helper()

				return store.AppendTurnPairManagedIdempotent(t.Context(), managedSID, "room-1", "user-1", "질문", "답변", cliproxy.TokenUsage{}, "", "idem-managed")
			},
			wantIndex: []string{managedSID},
		},
	} {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			store := newTestStore(t)
			if err := testCase.appendPair(t, store); err != nil {
				t.Fatalf("append error = %v", err)
			}

			index, err := store.client.Do(
				t.Context(),
				store.client.B().Zrange().Key(memoryv2.SessionIndexKey("room-1", "user-1")).Min("0").Max("-1").Build(),
			).AsStrSlice()
			if err != nil {
				t.Fatalf("Zrange(index) error = %v", err)
			}

			if len(index) != len(testCase.wantIndex) {
				t.Fatalf("index = %#v, want %#v", index, testCase.wantIndex)
			}

			for i, want := range testCase.wantIndex {
				if index[i] != want {
					t.Fatalf("index[%d] = %q, want %q", i, index[i], want)
				}
			}
		})
	}
}
