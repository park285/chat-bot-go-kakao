package bot

import (
	"testing"

	webhook "github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const testBannedRoom = "banned-room"

func TestCB05BannedRoomIDsRejected_c1d90ea4(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{}, BannedRoomIDs: []string{testBannedRoom}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: testBannedRoom, JSON: &webhook.MessageJSON{UserID: "user-allowed"}})

	if generator.calls != 0 || len(replier.messages) != 0 || metrics.ignored != 1 || metrics.askAccepted != 0 {
		t.Fatalf("generator=%d messages=%#v ignored=%d askAccepted=%d", generator.calls, replier.messages, metrics.ignored, metrics.askAccepted)
	}
}

func TestCB05NonBannedRoomAccepted_c1d90ea4(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: "ok"}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{AsyncOptions: AsyncOptions{}, BannedRoomIDs: []string{testBannedRoom}})

	meta := &types.MessageContext{RoomID: "room-allowed", UserID: "user-allowed"}
	if svc.rejectIfBanned(meta) {
		t.Fatal("non-banned room was rejected")
	}

	bannedMeta := &types.MessageContext{RoomID: testBannedRoom, UserID: "user-allowed"}
	if !svc.rejectIfBanned(bannedMeta) {
		t.Fatal("banned room was not rejected")
	}
}
