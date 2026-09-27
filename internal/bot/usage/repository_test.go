package usage

import (
	"math"
	"strings"
	"testing"
	"time"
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

func TestKSTDateUsesMidnightBoundary(t *testing.T) {
	before := kstDate(time.Date(2026, time.July, 18, 14, 59, 59, 0, time.UTC))
	after := kstDate(time.Date(2026, time.July, 18, 15, 0, 0, 0, time.UTC))

	if before.Day() != 18 || after.Day() != 19 {
		t.Fatalf("KST dates = %v and %v, want July 18 and 19", before, after)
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

	if _, err := repository.PruneBefore(t.Context(), time.Now(), MaxPruneBatch+1); err == nil {
		t.Fatal("PruneBefore() error = nil with unavailable repository")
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

	if _, err := repository.PruneBefore(t.Context(), time.Now(), 1); err == nil {
		t.Fatal("PruneBefore() error = nil with unavailable repository")
	}
}

func validStagedReplyForTest() StagedReply {
	return StagedReply{
		CanonicalMessageID: "message:1", UserID: "user-1", RoomID: "room-1",
		ClientRequestID: "request-1", ReplyText: "reply",
	}
}
