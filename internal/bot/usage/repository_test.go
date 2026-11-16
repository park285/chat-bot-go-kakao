package usage

import (
	"math"
	"strings"
	"testing"
)

func TestCanonicalTokens(t *testing.T) {
	tests := []struct {
		name                 string
		total, input, output int64
		want                 int64
		wantErr              bool
	}{
		{name: "total is authoritative", total: 9, input: 100, output: 200, want: 9},
		{name: "negative component rejected with total", total: 9, input: -1, wantErr: true},
		{name: "components fallback", input: 4, output: 5, want: 9},
		{name: "zero usage", want: 0},
		{name: "negative total", total: -1, wantErr: true},
		{name: "negative component", input: -1, wantErr: true},
		{name: "overflow", input: math.MaxInt64, output: 1, wantErr: true},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			got, err := CanonicalTokens(test.total, test.input, test.output)
			if (err != nil) != test.wantErr {
				t.Fatalf("CanonicalTokens() error = %v, wantErr %v", err, test.wantErr)
			}

			if got != test.want {
				t.Fatalf("CanonicalTokens() = %d, want %d", got, test.want)
			}
		})
	}
}

func TestRepositoryRejectsInvalidInputsBeforeDatabase(t *testing.T) {
	repository := NewRepository(nil)

	if _, err := repository.Get(t.Context(), " "); err == nil {
		t.Fatal("Get() error = nil with blank user id")
	}

	for _, mutate := range []func(*StagedReply){
		func(staged *StagedReply) { staged.CanonicalMessageID = "" },
		func(staged *StagedReply) { staged.UserID = "" },
		func(staged *StagedReply) { staged.TotalTokens = -1 },
	} {
		staged := validStagedReplyForTest()
		mutate(&staged)

		if _, err := repository.StageReply(t.Context(), staged); err == nil || !strings.Contains(err.Error(), "validate staged question reply") {
			t.Fatalf("StageReply(%#v) error = %v, want validation failure before database", staged, err)
		}
	}
}

func TestRepositoryWithNilPoolReportsUnavailable(t *testing.T) {
	repository := NewRepository(nil)
	staged := validStagedReplyForTest()

	if _, err := repository.Get(t.Context(), staged.UserID); err == nil {
		t.Fatal("Get() error = nil with unavailable repository")
	}

	if _, err := repository.StageReply(t.Context(), staged); err == nil {
		t.Fatal("StageReply() error = nil with unavailable repository")
	}
}

func validStagedReplyForTest() StagedReply {
	return StagedReply{
		CanonicalMessageID: "message:1", UserID: "user-1", RoomID: "room-1",
		ClientRequestID: "request-1", ReplyText: "reply",
	}
}
