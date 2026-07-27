package profile

import (
	"slices"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
)

func TestBuildDesignatedNameIndexMatchesReverseScan(t *testing.T) {
	t.Parallel()

	roomScoped := map[string]map[string]string{
		testRoomID: {
			"777": testDesignatedName,
			"778": testDesignatedName,
			"779": "다른고정닉",
		},
		"otherroom": {"888": "남의방고정닉"},
	}

	index, stats := designated.Build(roomScoped)
	if index == nil {
		t.Fatal("BuildDesignatedNameIndex() = nil, want index")
	}

	if stats.Entries != 4 {
		t.Fatalf("stats.Entries = %d, want 4", stats.Entries)
	}

	for _, query := range []string{testDesignatedName, "다른고정닉", "남의방고정닉", testMissingNick} {
		gotIndex := index.Lookup(testRoomID, query)
		gotScan := reverseDesignatedLookup(roomScoped[testRoomID], query)

		if !slices.Equal(gotIndex, gotScan) {
			t.Fatalf("query %q: index=%#v, scan=%#v", query, gotIndex, gotScan)
		}
	}

	if leaked := index.Lookup(testRoomID, "남의방고정닉"); len(leaked) != 0 {
		t.Fatalf("cross-room leak: %#v", leaked)
	}

	multi := index.Lookup(testRoomID, testDesignatedName)
	if !slices.Equal(multi, []string{"777", "778"}) {
		t.Fatalf("multi-match = %#v, want sorted [777 778]", multi)
	}
}

func TestBuildDesignatedNameIndexEmpty(t *testing.T) {
	t.Parallel()

	index, stats := designated.Build(nil)
	if index != nil {
		t.Fatalf("index = %#v, want nil", index)
	}

	if stats.Entries != 0 {
		t.Fatalf("stats.Entries = %d, want 0", stats.Entries)
	}
}

func TestReverseDesignatedLookupForRoomFallsBackWhenIndexNil(t *testing.T) {
	t.Parallel()

	ctrl := Controller{Deps: Deps{
		DesignatedNames: map[string]map[string]string{testRoomID: {"777": testDesignatedName}},
	}}

	got := ctrl.reverseDesignatedLookupForRoom(testRoomID, testDesignatedName)
	if !slices.Equal(got, []string{"777"}) {
		t.Fatalf("fallback lookup = %#v, want [777]", got)
	}
}

func TestReverseDesignatedLookupForRoomUsesIndexWhenPresent(t *testing.T) {
	t.Parallel()

	roomScoped := map[string]map[string]string{testRoomID: {"777": testDesignatedName}}
	index, _ := designated.Build(roomScoped)

	ctrl := Controller{Deps: Deps{
		DesignatedNames: nil,
		DesignatedIndex: index,
	}}

	got := ctrl.reverseDesignatedLookupForRoom(testRoomID, testDesignatedName)
	if !slices.Equal(got, []string{"777"}) {
		t.Fatalf("index lookup = %#v, want [777]", got)
	}
}
