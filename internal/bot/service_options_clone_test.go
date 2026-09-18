package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestWithDefaultOptionsDoesNotMutateCaller(t *testing.T) {
	t.Parallel()

	input := &Options{}
	got := withDefaultOptions(input)

	if input.GenerationTimeout != 0 {
		t.Fatalf("input GenerationTimeout = %v, want unchanged zero value", input.GenerationTimeout)
	}

	if input.ObservedImageStore != nil || input.DrawStateStore != nil || input.ChatSummaryCursorStore != nil || input.UserLocker != nil {
		t.Fatal("withDefaultOptions() wrote service-owned defaults into caller options")
	}

	if got.GenerationTimeout == 0 {
		t.Fatal("normalized GenerationTimeout was not defaulted")
	}

	if got.ObservedImageStore != nil || got.DrawStateStore != nil || got.ChatSummaryCursorStore != nil || got.UserLocker != nil {
		t.Fatal("normalization must not choose a state backend")
	}
}

func TestWithDefaultOptionsOwnsMutableInputs(t *testing.T) {
	t.Parallel()

	const optionsCloneRoomTwo = "room-2"

	schema := map[string]any{
		"properties": map[string]any{
			testActionAnswer: map[string]any{
				"enum": []any{"yes", "no"},
			},
		},
	}
	input := &Options{
		BannedUserIDs:               []string{captureTestUserID},
		DesignatedUserNames:         map[string]string{captureTestRoomID + ":" + captureTestUserID: "name"},
		MentionInboxDisabledRoomIDs: []string{optionsCloneRoomTwo},
		StructuredOutputSchema:      schema,
		Admin:                       &adminchat.Options{RoomIDs: []string{testAdminRoom}},
	}

	got := withDefaultOptions(input)

	got.BannedUserIDs[0] = "changed-user"
	got.DesignatedUserNames[captureTestRoomID+":"+captureTestUserID] = "changed-name"
	got.MentionInboxDisabledRoomIDs[0] = "changed-room"
	got.Admin.RoomIDs[0] = "changed-admin-room"

	properties := testutil.AssertType[map[string]any](t, "properties", got.StructuredOutputSchema["properties"])

	answer := testutil.AssertType[map[string]any](t, "answer", properties[testActionAnswer])

	answerEnum, ok := answer["enum"].([]any)
	if !ok {
		t.Fatalf("answer enum type = %T, want []any", answer["enum"])
	}

	answerEnum[0] = "changed-enum"

	if input.BannedUserIDs[0] != captureTestUserID {
		t.Fatalf("caller BannedUserIDs mutated: %v", input.BannedUserIDs)
	}

	if input.DesignatedUserNames[captureTestRoomID+":"+captureTestUserID] != "name" {
		t.Fatalf("caller DesignatedUserNames mutated: %v", input.DesignatedUserNames)
	}

	if input.MentionInboxDisabledRoomIDs[0] != optionsCloneRoomTwo {
		t.Fatalf("caller MentionInboxDisabledRoomIDs mutated: %v", input.MentionInboxDisabledRoomIDs)
	}

	if input.Admin.RoomIDs[0] != testAdminRoom {
		t.Fatalf("caller Admin.RoomIDs mutated: %v", input.Admin.RoomIDs)
	}

	originalProperties := testutil.AssertType[map[string]any](t, "originalProperties", input.StructuredOutputSchema["properties"])

	originalAnswer := testutil.AssertType[map[string]any](t, "originalAnswer", originalProperties[testActionAnswer])

	originalEnum, ok := originalAnswer["enum"].([]any)
	if !ok {
		t.Fatalf("original enum type = %T, want []any", originalAnswer["enum"])
	}

	if originalEnum[0] != "yes" {
		t.Fatalf("caller structured schema mutated: %#v", input.StructuredOutputSchema)
	}
}
