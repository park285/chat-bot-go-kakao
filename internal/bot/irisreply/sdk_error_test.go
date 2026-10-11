package irisreply

import (
	"fmt"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v3/iris"
	"github.com/stretchr/testify/require"
)

func sdkCodedHTTPError(t *testing.T, status int, code string) error {
	t.Helper()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(status)

		if _, err := fmt.Fprintf(w, `{"code":%q}`, code); err != nil {
			t.Errorf("write SDK error fixture: %v", err)
		}
	}))

	defer server.Close()

	client := iris.NewAPIClient(server.URL, "test-token", iris.WithHTTPClient(server.Client()), iris.WithTransport("http1"))

	defer func() { require.NoError(t, client.Close()) }()

	err := client.SendMessage(t.Context(), "test-room", "test-message", iris.WithClientRequestID("coded-error-fixture"))
	require.Error(t, err)

	return err
}
