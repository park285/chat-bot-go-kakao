package image

import (
	"context"
	"net/http"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

func TestConfirmedImageReplyPreHandoffConflictReissuesClientRequestID(t *testing.T) {
	t.Parallel()

	base := testImageReplyBase
	failed := iris.HTTPErrorCodeClientRequestIDFailed

	cases := []struct {
		name      string
		failed    map[string]string
		duplicate map[string]bool
		wantIDs   []string
	}{
		{
			name:    "first reissue accepted",
			failed:  map[string]string{base: failed},
			wantIDs: []string{base, base + ":r1"},
		},
		{
			name:    "second reissue accepted",
			failed:  map[string]string{base: failed, base + ":r1": failed},
			wantIDs: []string{base, base + ":r1", base + ":r2"},
		},
		{
			name:      "reissued generation already admitted by earlier replay",
			failed:    map[string]string{base: failed},
			duplicate: map[string]bool{base + ":r1": true},
			wantIDs:   []string{base, base + ":r1"},
		},
	}

	for _, testCase := range cases {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			server, recorder := newReissueImageServer(t, respondConflict(testCase.failed, testCase.duplicate))
			defer server.Close()

			command := reissueImageCommand()

			require.NoError(t, newReissueImageSender(t, server.URL).SendImageReply(t.Context(), command))
			require.Equal(t, testCase.wantIDs, recorder.clientRequestIDs())

			for _, request := range recorder.snapshot() {
				require.Equal(t, command.RoomID, request.room)
				require.Equal(t, "image", request.replyType)
				require.Equal(t, [][]byte{command.ImageData}, request.payloads)
			}
		})
	}
}

func TestConfirmedImageReplyExhaustedLadderStaysTerminal(t *testing.T) {
	t.Parallel()

	base := testImageReplyBase
	failed := iris.HTTPErrorCodeClientRequestIDFailed
	server, recorder := newReissueImageServer(t, respondConflict(map[string]string{
		base:            failed,
		base + ":r1":    failed,
		base + ":r2":    failed,
		base + ":r1:r1": failed,
		base + ":r2:r1": failed,
	}, nil))

	defer server.Close()

	err := newReissueImageSender(t, server.URL).SendImageReply(t.Context(), reissueImageCommand())

	require.Error(t, err)
	require.Equal(t, []string{base, base + ":r1", base + ":r2"}, recorder.clientRequestIDs())
}

func TestConfirmedImageReplyKeepsNonPreHandoffConflictsTerminal(t *testing.T) {
	t.Parallel()

	base := testImageReplyBase

	for _, code := range []string{
		iris.HTTPErrorCodeClientRequestIDAlreadyExists,
		iris.HTTPErrorCodeClientRequestIDOutcomeUnknown,
		iris.HTTPErrorCodeClientRequestIDPayloadMismatch,
	} {
		t.Run(code, func(t *testing.T) {
			t.Parallel()

			server, recorder := newReissueImageServer(t, respondConflict(map[string]string{
				base:         iris.HTTPErrorCodeClientRequestIDFailed,
				base + ":r1": code,
			}, nil))
			defer server.Close()

			err := newReissueImageSender(t, server.URL).SendImageReply(t.Context(), reissueImageCommand())

			require.Error(t, err)
			require.Equal(t, []string{base, base + ":r1"}, recorder.clientRequestIDs())
		})
	}
}

func TestConfirmedMultipleImagesReplyReissuesBatchClientRequestID(t *testing.T) {
	t.Parallel()

	first := reissueImageCommand()
	second := reissueImageCommand()

	second.ImageData = []byte{0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A, 0x02}
	second.ClientRequestID = testImageReplyBase + "-2"

	commands := []draw.ImageReplyCommand{first, second}
	base := draw.BatchClientRequestID(commands)

	server, recorder := newReissueImageServer(t, respondConflict(map[string]string{
		base: iris.HTTPErrorCodeClientRequestIDFailed,
	}, nil))

	defer server.Close()

	require.NoError(t, newReissueImageSender(t, server.URL).SendImageReplies(t.Context(), commands))
	require.Equal(t, []string{base, base + ":r1"}, recorder.clientRequestIDs())

	for _, request := range recorder.snapshot() {
		require.Equal(t, "image_multiple", request.replyType)
		require.Equal(t, [][]byte{first.ImageData, second.ImageData}, request.payloads)
	}
}

func TestReissuedClientRequestIDRejectsUnusableBase(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name       string
		base       string
		generation int
		wantID     string
		wantOK     bool
	}{
		{name: "first generation", base: "chatbotgo:abc:answer", generation: 1, wantID: "chatbotgo:abc:answer:r1", wantOK: true},
		{name: "empty base", base: "   ", generation: 1},
		{name: "zero generation", base: "chatbotgo:abc:answer"},
		{name: "over max bytes", base: strings.Repeat("a", 158), generation: 1},
	}

	for _, testCase := range cases {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			opts := NewReplySendOptions(testCase.base, nil)
			sendOpts, ok := opts.forGeneration(testCase.generation)

			require.Equal(t, testCase.wantOK, ok)

			if testCase.wantOK {
				require.Len(t, sendOpts, 1)
			} else {
				require.Nil(t, sendOpts)
			}
		})
	}
}

func TestSendWithClientRequestIDReissueStopsOnCanceledContext(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	defer cancel()

	attempts := 0
	accepted, err := SendWithClientRequestIDReissue(
		ctx,
		NewReplySendOptions("confirmed-reply-1", nil),
		func(_ context.Context, _ []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
			attempts++

			cancel()

			return nil, &iris.HTTPError{
				StatusCode: http.StatusConflict,
				Body:       `{"code":"` + iris.HTTPErrorCodeClientRequestIDFailed + `"}`,
			}
		},
	)

	require.Nil(t, accepted)
	require.ErrorIs(t, err, context.Canceled)
	require.Equal(t, 1, attempts)
}

func TestSendWithClientRequestIDReissueKeepsOptionsWhenBaseIsUnusable(t *testing.T) {
	t.Parallel()

	attempts := 0
	conflict := &iris.HTTPError{
		StatusCode: http.StatusConflict,
		Body:       `{"code":"` + iris.HTTPErrorCodeClientRequestIDFailed + `"}`,
	}

	accepted, err := SendWithClientRequestIDReissue(
		t.Context(),
		NewReplySendOptions("", nil),
		func(_ context.Context, _ []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
			attempts++

			return nil, conflict
		},
	)

	require.Nil(t, accepted)
	require.ErrorIs(t, err, conflict)
	require.Equal(t, 1, attempts)
	require.True(t, IsUnrecoverableClientRequestIDConflict(err))
}
