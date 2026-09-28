package profile

import (
	"context"
	"errors"
	"testing"

	iris "github.com/park285/iris-client-go/v3/iris"
)

type fakeProjectionStore struct {
	lookupResults []NicknameLookupResult
	lookupHit     bool
	lookupErr     error

	negativeHit bool
	negativeErr error

	lookupCalls   int
	negativeCalls int
	writeCalls    int
	advanceHead   int64

	wroteComplete bool
	wroteHead     int64
}

func (f *fakeProjectionStore) Lookup(_ context.Context, _, _ string) ([]NicknameLookupResult, bool, error) {
	f.lookupCalls++

	if f.lookupErr != nil {
		return nil, false, f.lookupErr
	}

	return f.lookupResults, f.lookupHit, nil
}

func (f *fakeProjectionStore) NegativeLookup(_ context.Context, _, _ string) (bool, error) {
	f.negativeCalls++

	if f.negativeErr != nil {
		return false, f.negativeErr
	}

	return f.negativeHit, nil
}

func (f *fakeProjectionStore) WriteThrough(_ context.Context, _ string, resp irisNicknameSearchResult) error {
	f.writeCalls++

	f.wroteComplete = resp.complete
	f.wroteHead = resp.durableHeadSourceLogID

	return nil
}

func (f *fakeProjectionStore) AdvanceHead(_ context.Context, _ string, sourceLogID int64) error {
	f.advanceHead = sourceLogID

	return nil
}

func newSearchClientWithProjection(t *testing.T, client IrisRoomClient, store NicknameProjectionStore) *irisProfileLookup {
	t.Helper()

	return requireConcreteIrisProfileLookup(t, client, WithNicknameProjection(store, nil))
}

func TestSearchUsesProjectionHitWithoutCallingIris(t *testing.T) {
	t.Parallel()

	want := []NicknameLookupResult{{UserID: "123", Nickname: testCurrentNick}}
	store := &fakeProjectionStore{lookupResults: want, lookupHit: true}
	client := &stubNicknameHistorySearchClient{resp: &iris.NicknameHistorySearchResponse{Complete: true}}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v", err)
	}

	if store.lookupCalls != 1 {
		t.Fatalf("projection lookup calls = %d, want 1", store.lookupCalls)
	}

	if client.searchCalls != 0 {
		t.Fatalf("iris search calls = %d, want 0 (projection hit short-circuits)", client.searchCalls)
	}

	if len(got) != 1 || got[0].UserID != "123" {
		t.Fatalf("results = %#v, want projection result", got)
	}
}

func TestProjectionPositiveHitPrecedesNativeSearchAPICapability(t *testing.T) {
	t.Parallel()

	want := []NicknameLookupResult{{UserID: "456", Nickname: testCurrentNick}}
	store := &fakeProjectionStore{lookupResults: want, lookupHit: true}
	client := &stubIrisRoomClient{}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v, want projection hit success before native API check", err)
	}

	if store.lookupCalls != 1 {
		t.Fatalf("projection lookup calls = %d, want 1", store.lookupCalls)
	}

	if len(client.byTypeEventType) != 0 {
		t.Fatalf("projection hit used legacy GetRoomEventsByType fallback: %#v", client.byTypeEventType)
	}

	if len(got) != len(want) {
		t.Fatalf("results len = %d, want %d", len(got), len(want))
	}

	if got[0].UserID != "456" || got[0].Nickname != testCurrentNick {
		t.Fatalf("results = %#v, want projection result", got)
	}
}

func TestProjectionEmptyHitFallsBackToIris_ab805d3f(t *testing.T) {
	t.Parallel()

	store := &fakeProjectionStore{lookupResults: []NicknameLookupResult{}, lookupHit: true}
	client := &stubNicknameHistorySearchClient{
		resp: &iris.NicknameHistorySearchResponse{
			Complete:               true,
			DurableHeadSourceLogID: 165595,
			Matches: []iris.NicknameHistorySearchMatch{
				{
					UserID:         123,
					LatestNickname: testCurrentNick,
					History: []iris.NicknameHistoryEntry{
						{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: 2000},
					},
				},
			},
		},
	}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v", err)
	}

	if client.searchCalls != 1 {
		t.Fatalf("iris search calls = %d, want 1 (empty projection hit is not authoritative)", client.searchCalls)
	}

	if len(got) != 1 || got[0].UserID != "123" {
		t.Fatalf("results = %#v, want Iris-confirmed match", got)
	}
}

func TestProjectionNegativeHitSkipsIris(t *testing.T) {
	t.Parallel()

	store := &fakeProjectionStore{lookupHit: false, negativeHit: true}
	client := &stubNicknameHistorySearchClient{resp: &iris.NicknameHistorySearchResponse{Complete: true}}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v", err)
	}

	if store.negativeCalls != 1 {
		t.Fatalf("negative lookup calls = %d, want 1", store.negativeCalls)
	}

	if client.searchCalls != 0 {
		t.Fatalf("iris search calls = %d, want 0 (authoritative negative hit short-circuits)", client.searchCalls)
	}

	if got != nil {
		t.Fatalf("results = %#v, want nil authoritative-empty", got)
	}
}

func TestProjectionNegativeLookupErrorFallsBackToIris(t *testing.T) {
	t.Parallel()

	store := &fakeProjectionStore{lookupHit: false, negativeErr: errors.New("neg boom")}
	client := &stubNicknameHistorySearchClient{
		resp: &iris.NicknameHistorySearchResponse{
			Complete:               true,
			DurableHeadSourceLogID: 9,
			Matches: []iris.NicknameHistorySearchMatch{
				{UserID: 5, LatestNickname: testCurrentNick, History: []iris.NicknameHistoryEntry{
					{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: 1},
				}},
			},
		},
	}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v (negative lookup error must not fail command)", err)
	}

	if client.searchCalls != 1 {
		t.Fatalf("iris search calls = %d, want 1 (negative lookup error falls back)", client.searchCalls)
	}

	if len(got) != 1 || got[0].UserID != "5" {
		t.Fatalf("results = %#v, want iris fallback result", got)
	}
}

func TestProjectionMissFallsBackToIrisAndWritesThrough(t *testing.T) {
	t.Parallel()

	store := &fakeProjectionStore{lookupHit: false}
	client := &stubNicknameHistorySearchClient{
		resp: &iris.NicknameHistorySearchResponse{
			Complete:               true,
			DurableHeadSourceLogID: 165595,
			Matches: []iris.NicknameHistorySearchMatch{
				{
					UserID:         123,
					LatestNickname: testCurrentNick,
					History: []iris.NicknameHistoryEntry{
						{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: 2000},
					},
				},
			},
		},
	}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v", err)
	}

	if client.searchCalls != 1 {
		t.Fatalf("iris search calls = %d, want 1 (projection miss falls back)", client.searchCalls)
	}

	if store.writeCalls != 1 {
		t.Fatalf("write-through calls = %d, want 1", store.writeCalls)
	}

	if !store.wroteComplete || store.wroteHead != 165595 {
		t.Fatalf("write-through complete=%v head=%d, want true/165595", store.wroteComplete, store.wroteHead)
	}

	if len(got) != 1 || got[0].UserID != "123" {
		t.Fatalf("results = %#v, want iris result", got)
	}
}

func TestProjectionTruncatedIrisIsNotCachedAsComplete(t *testing.T) {
	t.Parallel()

	store := &fakeProjectionStore{lookupHit: false}
	client := &stubNicknameHistorySearchClient{
		resp: &iris.NicknameHistorySearchResponse{
			Complete:               true,
			Truncated:              true,
			DurableHeadSourceLogID: 165595,
			Matches: []iris.NicknameHistorySearchMatch{
				{
					UserID:         123,
					LatestNickname: testCurrentNick,
					History: []iris.NicknameHistoryEntry{
						{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: 2000},
					},
				},
			},
		},
	}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v (truncated is a successful partial result, not an error)", err)
	}

	if store.wroteComplete {
		t.Fatal("write-through marked complete=true for a truncated result set; a capped set must not be cached as authoritative")
	}

	if len(got) != 1 || got[0].UserID != "123" {
		t.Fatalf("results = %#v, want truncated partial result still returned to user", got)
	}
}

func TestProjectionLookupErrorFallsBackNeverNotFound(t *testing.T) {
	t.Parallel()

	store := &fakeProjectionStore{lookupErr: errors.New("db boom")}
	client := &stubNicknameHistorySearchClient{
		resp: &iris.NicknameHistorySearchResponse{
			Complete:               true,
			DurableHeadSourceLogID: 42,
			Matches: []iris.NicknameHistorySearchMatch{
				{UserID: 7, LatestNickname: testCurrentNick, History: []iris.NicknameHistoryEntry{
					{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: 1},
				}},
			},
		},
	}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v (projection db error must not fail user command)", err)
	}

	if client.searchCalls != 1 {
		t.Fatalf("iris search calls = %d, want 1 (projection error falls back to Iris)", client.searchCalls)
	}

	if len(got) != 1 || got[0].UserID != "7" {
		t.Fatalf("results = %#v, want iris fallback result", got)
	}
}

func TestProjectionIncompleteIrisStillReturnsErrorNotNotFound(t *testing.T) {
	t.Parallel()

	store := &fakeProjectionStore{lookupHit: false}
	client := &stubNicknameHistorySearchClient{resp: &iris.NicknameHistorySearchResponse{Complete: false}}
	lookup := newSearchClientWithProjection(t, client, store)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err == nil {
		t.Fatal("SearchNicknameByExact() error = nil, want error on incomplete Iris (never not_found)")
	}

	if got != nil {
		t.Fatalf("results = %#v, want nil on Iris incomplete", got)
	}

	if store.writeCalls != 0 {
		t.Fatalf("write-through calls = %d, want 0 (no write-through on incomplete)", store.writeCalls)
	}
}

func TestNilProjectionBehavesUnchanged(t *testing.T) {
	t.Parallel()

	client := &stubNicknameHistorySearchClient{
		resp: &iris.NicknameHistorySearchResponse{
			Complete: true,
			Matches: []iris.NicknameHistorySearchMatch{
				{UserID: 123, LatestNickname: testCurrentNick, History: []iris.NicknameHistoryEntry{
					{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: 2000},
				}},
			},
		},
	}
	lookup := requireIrisProfileLookup(t, client)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v", err)
	}

	if client.searchCalls != 1 {
		t.Fatalf("iris search calls = %d, want 1", client.searchCalls)
	}

	if len(got) != 1 || got[0].UserID != "123" {
		t.Fatalf("results = %#v, want unchanged iris fast-path result", got)
	}
}
