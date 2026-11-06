package irisreply

import (
	"fmt"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func sdkCodedHTTPError(t *testing.T, status int, code string) error {
	t.Helper()

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(status)

		if _, err := fmt.Fprintf(w, `{"code":%q}`, code); err != nil {
			t.Errorf("write SDK error fixture: %v", err)
		}
	})))

	defer server.Close()

	client := testutil.NewIrisClient(t, server, "test-token")

	defer func() { require.NoError(t, client.Close()) }()

	_, err := client.SendMessageAccepted(t.Context(), "test-room", "test-message", iris.WithClientRequestID("coded-error-fixture"))
	require.Error(t, err)

	return err
}
