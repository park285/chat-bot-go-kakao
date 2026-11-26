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

func WriteImageEditCompleted(tb testing.TB, w http.ResponseWriter, b64JSON, usage string) {
	tb.Helper()

	w.Header().Set("Content-Type", "text/event-stream")

	event := `{"type":"image_edit.completed","b64_json":"` + b64JSON + `"`

	if usage != "" {
		event += `,"usage":` + usage
	}

	WriteResponse(tb, w, "event: image_edit.partial_image\n"+`data: {"type":"image_edit.partial_image","b64_json":"cGFydGlhbA==","partial_image_index":0}`+"\n\n"+
		"event: image_edit.completed\ndata: "+event+"}\n\n")
}
