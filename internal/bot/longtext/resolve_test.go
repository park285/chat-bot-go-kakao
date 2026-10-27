package longtext

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net/http"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/v4/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type eventReaderStub struct {
	t     *testing.T
	event iris.RoomEventRecord
	err   error
	calls int
}

func (s *eventReaderStub) GetRoomUserEventsBefore(ctx context.Context, room, user int64, limit int, before int64) ([]iris.RoomEventRecord, error) {
	s.calls++
	require.Equal(s.t, int64(1), room)
	require.Equal(s.t, int64(7), user)
	require.Equal(s.t, 1, limit)
	require.Equal(s.t, int64(101), before)

	_, bounded := ctx.Deadline()
	require.True(s.t, bounded)

	return []iris.RoomEventRecord{s.event}, s.err
}

type roundTripFunc func(*http.Request) (*http.Response, error)

func (f roundTripFunc) RoundTrip(request *http.Request) (*http.Response, error) { return f(request) }

func sourceFixture(t *testing.T) (*types.IncomingMessage, *eventReaderStub, sourcePayload) {
	t.Helper()

	message := &types.IncomingMessage{
		RoomID: "1", UserID: "7", Type: "1", ChatLogID: "log-100", Text: "!질문 " + strings.Repeat("가", 3995),
		SourceLogID: new(int64(100)), RawSourceLogID: new(int64(50)), SourceGenerationID: new(int64(3)),
	}
	payload := sourcePayload{
		SourceLogID: 100, RawSourceLogID: new(int64(50)), SourceGenerationID: new(int64(3)),
		ChatLogID: "log-100", Text: message.Text, Type: "1",
		Attachment: `{"sd":true,"s":48945,"k":"private-key","path":"/test/long.txt"}`,
	}
	reader := &eventReaderStub{t: t, event: iris.RoomEventRecord{ID: 100, ChatID: 1, UserID: 7, EventType: "1"}}
	setPayload(t, reader, payload)

	return message, reader, payload
}

func setPayload(t *testing.T, reader *eventReaderStub, payload sourcePayload) {
	t.Helper()

	encoded, err := jsonv2.Marshal(payload)
	require.NoError(t, err)

	reader.event.Payload = string(encoded)
}

func TestResolvePreservesFullText(t *testing.T) {
	t.Parallel()

	message, reader, payload := sourceFixture(t)
	full := message.Text + strings.Repeat(" 나머지 수식과 조건", 4000) + "마지막 질문"

	payload.Attachment = fmt.Sprintf(`{"sd":true,"s":%d,"path":"/test/long.txt"}`, len(full))
	setPayload(t, reader, payload)

	calls := 0
	resolver := Resolver{Events: reader, Client: &http.Client{Transport: roundTripFunc(func(req *http.Request) (*http.Response, error) {
		calls++

		require.Equal(t, "https://dn-m.talk.kakao.com/test/long.txt", req.URL.String())
		require.Empty(t, req.Header.Get("Authorization"))

		return &http.Response{StatusCode: http.StatusOK, Header: http.Header{"Content-Type": []string{"longtext/plain; charset=utf-8"}}, Body: io.NopCloser(strings.NewReader(full))}, nil
	})}}
	got, err := resolver.Resolve(t.Context(), message)
	require.NoError(t, err)
	require.Equal(t, full, got)
	require.Equal(t, 1, calls)
	require.Equal(t, 1, reader.calls)
	require.NotContains(t, message.Text, "마지막 질문")
}

func TestResolveRejectsUnboundSourceBeforeDownload(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name   string
		mutate func(*types.IncomingMessage, *eventReaderStub, *sourcePayload)
	}{
		{"room", func(_ *types.IncomingMessage, r *eventReaderStub, _ *sourcePayload) { r.event.ChatID = 2 }},
		{"user", func(_ *types.IncomingMessage, r *eventReaderStub, _ *sourcePayload) { r.event.UserID = 8 }},
		{"event", func(_ *types.IncomingMessage, r *eventReaderStub, _ *sourcePayload) { r.event.ID = 99 }},
		{"generation", func(_ *types.IncomingMessage, _ *eventReaderStub, p *sourcePayload) {
			p.SourceGenerationID = new(int64(4))
		}},
		{"raw source", func(_ *types.IncomingMessage, _ *eventReaderStub, p *sourcePayload) {
			p.RawSourceLogID = new(int64(51))
		}},
		{"chat log", func(_ *types.IncomingMessage, _ *eventReaderStub, p *sourcePayload) { p.ChatLogID = "other" }},
		{"preview", func(_ *types.IncomingMessage, _ *eventReaderStub, p *sourcePayload) { p.Text = "different" }},
		{"lookup failure", func(_ *types.IncomingMessage, r *eventReaderStub, _ *sourcePayload) {
			r.err = errors.New("unavailable")
		}},
		{"missing identity", func(m *types.IncomingMessage, _ *eventReaderStub, _ *sourcePayload) { m.SourceGenerationID = nil }},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			message, reader, payload := sourceFixture(t)
			test.mutate(message, reader, &payload)
			setPayload(t, reader, payload)

			got, err := (Resolver{Events: reader}).Resolve(t.Context(), message)
			require.ErrorIs(t, err, ErrSource)
			require.Empty(t, got)
		})
	}
}

func TestResolveUnslicedMessageDoesNotDownload(t *testing.T) {
	t.Parallel()

	for _, raw := range []string{"", `{}`, `{"sd":false,"path":"/test/long.txt"}`} {
		message, reader, payload := sourceFixture(t)

		payload.Attachment = raw
		setPayload(t, reader, payload)

		got, err := (Resolver{Events: reader}).Resolve(t.Context(), message)
		require.NoError(t, err)
		require.Equal(t, message.Text, got)
	}
}

func TestCandidateUsesUTF16PreviewBoundary(t *testing.T) {
	t.Parallel()
	require.False(t, IsCandidate(&types.IncomingMessage{Type: "1", Text: strings.Repeat("가", 3998)}))
	require.True(t, IsCandidate(&types.IncomingMessage{Type: "1", Text: strings.Repeat("가", 3999)}))
	require.True(t, IsCandidate(&types.IncomingMessage{Type: "1", Text: strings.Repeat("😀", 1999) + "가"}))
	require.False(t, IsCandidate(&types.IncomingMessage{Type: "18", Text: strings.Repeat("가", 3999)}))
}
