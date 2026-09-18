package bot

import (
	"log/slog"
	"testing"
)

func TestNewMentionInboxDeliverySharesRuntimeBannedSets(t *testing.T) {
	opts := &Options{
		MentionInboxEnabled:    true,
		MentionInboxRepository: &mentionInboxRepositoryStub{},
		BannedUserIDs:          []string{"user-1"},
		BannedRoomIDs:          []string{captureTestRoomID},
	}
	runtime := newServiceRuntimeConfig(opts, nil)
	delivery := newMentionInboxDelivery(opts, runtime, slog.New(slog.DiscardHandler))

	if delivery == nil {
		t.Fatal("delivery = nil, want constructed delivery")
	}

	if _, ok := delivery.Deps.BannedUserIDs["user-1"]; !ok {
		t.Fatalf("bannedUserIDs = %#v, want normalized user-1", delivery.Deps.BannedUserIDs)
	}

	if _, ok := delivery.Deps.BannedRoomIDs[captureTestRoomID]; !ok {
		t.Fatalf("bannedRoomIDs = %#v, want normalized %s", delivery.Deps.BannedRoomIDs, captureTestRoomID)
	}

	runtime.bannedUserIDs["user-added-after"] = struct{}{}
	runtime.bannedRoomIDs["room-added-after"] = struct{}{}

	if _, ok := delivery.Deps.BannedUserIDs["user-added-after"]; !ok {
		t.Fatal("bannedUserIDs = distinct copy, want the runtime map instance shared")
	}

	if _, ok := delivery.Deps.BannedRoomIDs["room-added-after"]; !ok {
		t.Fatal("bannedRoomIDs = distinct copy, want the runtime map instance shared")
	}
}
