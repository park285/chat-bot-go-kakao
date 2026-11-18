package testutil

import (
	"net/http"
	"testing"
)

func WriteResponsesCompleted(tb testing.TB, w http.ResponseWriter, response string) {
	tb.Helper()

	w.Header().Set("Content-Type", "text/event-stream")
	WriteResponse(tb, w, "event: response.completed\n"+`data: {"type":"response.completed","response":`+response+"}\n\n")
}
