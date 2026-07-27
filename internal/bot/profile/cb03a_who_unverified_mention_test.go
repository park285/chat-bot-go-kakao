package profile

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCB03aUnverifiedMentionIDsDroppedBeforeHistoryLookup_b58ac168(t *testing.T) {
	t.Parallel()

	verifiedNick := "verified-user"
	lookup := &stubProfileLookup{
		membersByUserID: []NicknameMember{
			{UserID: "100", Nickname: verifiedNick},
		},
	}

	rt := &stubReplyRuntime{}
	ctrl := Controller{Deps: Deps{ProfileLookup: lookup, Runtime: rt}}

	mentions := []types.IncomingMentionTarget{
		{UserID: "100", Nickname: "spoofed"},
		{UserID: "999", Nickname: "attacker-fabricated"},
	}

	members, ok := ctrl.lookupWhoMentionMembers(t.Context(), &types.MessageContext{RoomID: testRoomID}, mentions)
	if !ok {
		t.Fatal("lookupWhoMentionMembers returned ok=false for a verified mention")
	}

	if len(members) != 1 {
		t.Fatalf("resolved members = %#v, want only the verified member", members)
	}

	if members[0].UserID != "100" || members[0].Nickname != verifiedNick {
		t.Fatalf("resolved member = %#v, want canonical {100, %q}", members[0], verifiedNick)
	}
}

func TestCB03aAllUnverifiedMentionsYieldNotFound_b58ac168(t *testing.T) {
	t.Parallel()

	lookup := &stubProfileLookup{membersByUserID: nil}
	rt := &stubReplyRuntime{}
	ctrl := Controller{Deps: Deps{ProfileLookup: lookup, Runtime: rt}}

	mentions := []types.IncomingMentionTarget{
		{UserID: "999", Nickname: "attacker-fabricated"},
	}

	_, ok := ctrl.lookupWhoMentionMembers(t.Context(), &types.MessageContext{RoomID: testRoomID}, mentions)
	if ok {
		t.Fatal("unverified mention IDs should not resolve to members")
	}

	if len(lookup.historyLookupUsers) != 0 {
		t.Fatalf("history lookup was driven by unverified IDs: %#v", lookup.historyLookupUsers)
	}
}
