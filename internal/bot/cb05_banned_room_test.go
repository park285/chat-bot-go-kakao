package bot

import (
	"testing"
	"time"

	webhook "github.com/park285/iris-client-go/webhook"
)

const testBannedRoom = "banned-room"

func TestCB05BannedRoomIDsRejected_c1d90ea4(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedRoomIDs: []string{testBannedRoom}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: testBannedRoom, JSON: &webhook.MessageJSON{UserID: "user-allowed"}})

	if generator.calls != 0 || len(replier.messages) != 0 || metrics.ignored != 1 || metrics.askAccepted != 0 {
		t.Fatalf("generator=%d messages=%#v ignored=%d askAccepted=%d", generator.calls, replier.messages, metrics.ignored, metrics.askAccepted)
	}
}

func TestCB05NonBannedRoomAccepted_c1d90ea4(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "ok"}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedRoomIDs: []string{testBannedRoom}})

	meta := &messageContext{RoomID: "room-allowed", UserID: "user-allowed"}
	if svc.rejectIfBanned(meta) {
		t.Fatal("non-banned room was rejected")
	}

	bannedMeta := &messageContext{RoomID: testBannedRoom, UserID: "user-allowed"}
	if !svc.rejectIfBanned(bannedMeta) {
		t.Fatal("banned room was not rejected")
	}
}
