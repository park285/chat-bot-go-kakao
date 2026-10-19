package testutil

import (
	"net/http"
	"testing"
)

// WriteResponsesCompleted는 Responses 응답 본문을 CLIProxy 생성 경로가 받는 response.completed SSE 이벤트로 보낸다.
func WriteResponsesCompleted(tb testing.TB, w http.ResponseWriter, response string) {
	tb.Helper()

	w.Header().Set("Content-Type", "text/event-stream")
	WriteResponse(tb, w, "event: response.completed\n"+`data: {"type":"response.completed","response":`+response+"}\n\n")
}
