package bot

import "testing"

func TestLegacyImageAliasMetricDistinguishesCurrentImageCommand(t *testing.T) {
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, metrics, Options{})

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!이미지 이 사진 뭐야?", RoomID: captureTestRoomID, UserID: captureTestUserID})
	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!질문 이미지 이 사진 뭐야?", RoomID: captureTestRoomID, UserID: captureTestUserID})

	if metrics.legacyImageAliases != 1 {
		t.Fatalf("legacy image aliases = %d, want 1", metrics.legacyImageAliases)
	}
}
