package bot

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v6/iris"
	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/irisroute"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

const kakaoFeedRecognizedUserJoinedPayload = `{"type":"kakao_feed","schemaVersion":1,"status":"recognized","kind":"user_joined","feedType":1,"members":[{"userId":"9990001","nickname":"멤버닉1"},{"userId":"9990002","nickname":"멤버닉2"}]}`

type feedStubMetrics struct {
	noopBotMetrics

	feedEvents         int
	feedDegraded       int
	feedDegradedStatus string
	routeRejected      int
}

func (m *feedStubMetrics) ObserveKakaoFeedEvent() { m.feedEvents++ }

func (m *feedStubMetrics) ObserveKakaoFeedEventDegraded(status string) {
	m.feedDegraded++

	m.feedDegradedStatus = status
}

func (m *feedStubMetrics) ObserveIrisWebhookRouteRejected() { m.routeRejected++ }

type recordingNextHandler struct {
	msgs []*webhook.Message
}

func (h *recordingNextHandler) HandleMessage(_ context.Context, msg *webhook.Message) {
	h.msgs = append(h.msgs, msg)
}

func newKakaoFeedTestMessage(route, payload string) *webhook.Message {
	return &webhook.Message{
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			Route:        route,
			UserID:       captureTestUserID,
			Type:         "0",
			EventPayload: []byte(payload),
		},
	}
}

func newFeedHandlerFixture(t *testing.T) (*feedStubMetrics, *recordingNextHandler, *bytes.Buffer, webhookinbox.Dispatcher) {
	t.Helper()

	metrics := &feedStubMetrics{}
	next := &recordingNextHandler{}
	logBuf := &bytes.Buffer{}

	handler, err := NewKakaoFeedEventHandler(slog.New(slog.NewTextHandler(logBuf, nil)), metrics, next)
	if err != nil {
		t.Fatalf("NewKakaoFeedEventHandler() error = %v", err)
	}

	return metrics, next, logBuf, handler
}

func TestKakaoFeedHandlerRejectsNilLogger(t *testing.T) {
	t.Parallel()

	if _, err := NewKakaoFeedEventHandler(nil, &feedStubMetrics{}, &recordingNextHandler{}); err == nil {
		t.Fatal("NewKakaoFeedEventHandler(nil logger) error = nil, want rejection")
	}
}

func TestKakaoFeedHandlerRecognizedFeedObservedWithoutNext(t *testing.T) {
	t.Parallel()

	metrics, next, logBuf, handler := newFeedHandlerFixture(t)

	handler.HandleMessage(t.Context(), newKakaoFeedTestMessage(irisroute.Primary, kakaoFeedRecognizedUserJoinedPayload))

	if len(next.msgs) != 0 {
		t.Fatalf("next handler calls = %d, want 0 for feed event", len(next.msgs))
	}

	if metrics.feedEvents != 1 || metrics.feedDegraded != 0 || metrics.routeRejected != 0 {
		t.Fatalf("counters = %+v, want feedEvents=1 only", *metrics)
	}

	logs := logBuf.String()

	for _, want := range []string{
		"kakao_feed_event_received",
		"status=recognized",
		"kind=user_joined",
		"room=room-1",
		"schema_version=1",
		"feed_type=1",
	} {
		if !strings.Contains(logs, want) {
			t.Fatalf("logs missing %q:\n%s", want, logs)
		}
	}

	for _, banned := range []string{"멤버닉1", "멤버닉2", "9990001", "9990002"} {
		if strings.Contains(logs, banned) {
			t.Fatalf("logs leaked member detail %q:\n%s", banned, logs)
		}
	}
}

func TestKakaoFeedHandlerDegradedStatusesCountDegraded(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		payload string
		status  string
	}{
		{`{"type":"kakao_feed","schemaVersion":1,"status":"unknown","feedType":99}`, "unknown"},
		{`{"type":"kakao_feed","schemaVersion":1,"status":"schema_error","feedType":1}`, "schema_error"},
		{`{"type":"kakao_feed","schemaVersion":1,"status":"decode_error"}`, "decode_error"},
	} {
		metrics, next, _, handler := newFeedHandlerFixture(t)

		handler.HandleMessage(t.Context(), newKakaoFeedTestMessage(irisroute.Primary, tc.payload))

		if len(next.msgs) != 0 {
			t.Fatalf("payload %s: next handler calls = %d, want 0", tc.payload, len(next.msgs))
		}

		if metrics.feedEvents != 1 || metrics.feedDegraded != 1 || metrics.feedDegradedStatus != tc.status {
			t.Fatalf("payload %s: counters = %+v, want feedEvents=1 feedDegraded=1 status=%s", tc.payload, *metrics, tc.status)
		}
	}
}

func TestKakaoFeedHandlerUnsupportedSchemaVersionObservedOnly(t *testing.T) {
	t.Parallel()

	metrics, next, logBuf, handler := newFeedHandlerFixture(t)

	handler.HandleMessage(t.Context(), newKakaoFeedTestMessage(
		irisroute.Primary,
		`{"type":"kakao_feed","schemaVersion":2,"status":"schema_error","feedType":1}`,
	))

	if len(next.msgs) != 0 {
		t.Fatalf("next handler calls = %d, want 0 for unsupported schema version", len(next.msgs))
	}

	if metrics.feedEvents != 1 || metrics.feedDegraded != 0 {
		t.Fatalf("counters = %+v, want reception observed without v1 status classification", *metrics)
	}

	if logs := logBuf.String(); !strings.Contains(logs, "schema_version=2") {
		t.Fatalf("logs missing schema_version=2:\n%s", logs)
	}
}

func TestKakaoFeedHandlerNonFeedMessagePassesThroughSamePointer(t *testing.T) {
	t.Parallel()

	metrics, next, logBuf, handler := newFeedHandlerFixture(t)
	msg := &webhook.Message{
		Msg:  "!질문 hello",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{Route: irisroute.Primary, UserID: captureTestUserID, Type: "1"},
	}

	handler.HandleMessage(t.Context(), msg)

	if len(next.msgs) != 1 || next.msgs[0] != msg {
		t.Fatalf("next msgs = %#v, want the identical *webhook.Message passed through", next.msgs)
	}

	if metrics.feedEvents != 0 || metrics.feedDegraded != 0 || metrics.routeRejected != 0 {
		t.Fatalf("counters = %+v, want untouched for non-feed message", *metrics)
	}

	if logs := logBuf.String(); strings.Contains(logs, "kakao_feed_event_received") {
		t.Fatalf("non-feed message logged feed marker:\n%s", logs)
	}
}

func TestKakaoFeedHandlerRawTypeZeroWithoutEventPayloadPassesThrough(t *testing.T) {
	t.Parallel()

	metrics, next, logBuf, handler := newFeedHandlerFixture(t)
	msg := &webhook.Message{
		Msg:  "님이 들어왔습니다.",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{Route: irisroute.Primary, UserID: captureTestUserID, Type: "0"},
	}

	handler.HandleMessage(t.Context(), msg)

	if len(next.msgs) != 1 || next.msgs[0] != msg {
		t.Fatalf("next msgs = %#v, want raw type-0 message passed through as the identical pointer", next.msgs)
	}

	if metrics.feedEvents != 0 || metrics.feedDegraded != 0 || metrics.routeRejected != 0 {
		t.Fatalf("counters = %+v, want untouched for raw type-0 message without eventPayload", *metrics)
	}

	if logs := logBuf.String(); strings.Contains(logs, "kakao_feed_event_received") {
		t.Fatalf("raw type-0 message logged feed marker:\n%s", logs)
	}
}

func TestKakaoFeedHandlerMemberNicknameSemanticEventPassesThrough(t *testing.T) {
	t.Parallel()

	metrics, next, logBuf, handler := newFeedHandlerFixture(t)
	msg := &webhook.Message{
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			Route:        irisroute.Primary,
			UserID:       captureTestUserID,
			Type:         "0",
			EventPayload: []byte(`{"type":"` + iris.EventTypeMemberNicknameUpdated + `","userId":"user-1","nickname":"새닉"}`),
		},
	}

	handler.HandleMessage(t.Context(), msg)

	if len(next.msgs) != 1 || next.msgs[0] != msg {
		t.Fatalf("next msgs = %#v, want semantic nickname event passed through as the identical pointer", next.msgs)
	}

	if metrics.feedEvents != 0 || metrics.feedDegraded != 0 || metrics.routeRejected != 0 {
		t.Fatalf("counters = %+v, want untouched for member_nickname_updated event", *metrics)
	}

	if logs := logBuf.String(); strings.Contains(logs, "kakao_feed_event_received") {
		t.Fatalf("semantic nickname event logged feed marker:\n%s", logs)
	}
}

func TestKakaoFeedHandlerNonPrimaryRouteRejected(t *testing.T) {
	t.Parallel()

	for _, route := range []string{"hololive", testObserverRoute} {
		metrics, next, logBuf, handler := newFeedHandlerFixture(t)

		handler.HandleMessage(t.Context(), newKakaoFeedTestMessage(route, kakaoFeedRecognizedUserJoinedPayload))

		if len(next.msgs) != 0 {
			t.Fatalf("route %s: next handler calls = %d, want 0", route, len(next.msgs))
		}

		if metrics.routeRejected != 1 || metrics.feedEvents != 0 {
			t.Fatalf("route %s: counters = %+v, want routeRejected=1 only", route, *metrics)
		}

		if logs := logBuf.String(); !strings.Contains(logs, "iris_webhook_route_rejected") {
			t.Fatalf("route %s: logs missing reject marker:\n%s", route, logs)
		}
	}
}
