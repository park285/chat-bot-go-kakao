package image

import (
	"testing"

	iris "github.com/park285/iris-client-go/v3/iris"
)

func TestNormalizeReplyAcceptedResponse(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		in           *iris.ReplyAcceptedResponse
		wantSuccess  bool
		wantDelivery string
	}{
		{
			name:         "nil response is a no-op",
			in:           nil,
			wantSuccess:  false,
			wantDelivery: "",
		},
		{
			name:         "empty request id is left untouched",
			in:           &iris.ReplyAcceptedResponse{Success: false, Delivery: "", RequestID: ""},
			wantSuccess:  false,
			wantDelivery: "",
		},
		{
			name:         "minimal 202 with omitted delivery and success is treated as queued accept",
			in:           &iris.ReplyAcceptedResponse{Success: false, Delivery: "", RequestID: "req-omitted"},
			wantSuccess:  true,
			wantDelivery: replyDeliveryQueued,
		},
		{
			name:         "explicit sync rejection keeps success false",
			in:           &iris.ReplyAcceptedResponse{Success: false, Delivery: "sync", RequestID: "req-x"},
			wantSuccess:  false,
			wantDelivery: "sync",
		},
		{
			name:         "genuine accept is preserved",
			in:           &iris.ReplyAcceptedResponse{Success: true, Delivery: "sent", RequestID: "req-1"},
			wantSuccess:  true,
			wantDelivery: "sent",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			NormalizeReplyAcceptedResponse(tt.in)

			if tt.in == nil {
				return
			}

			if tt.in.Success != tt.wantSuccess {
				t.Fatalf("Success = %v, want %v", tt.in.Success, tt.wantSuccess)
			}

			if tt.in.Delivery != tt.wantDelivery {
				t.Fatalf("Delivery = %q, want %q", tt.in.Delivery, tt.wantDelivery)
			}
		})
	}
}
