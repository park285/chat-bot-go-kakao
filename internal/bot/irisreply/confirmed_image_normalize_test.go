package irisreply

import (
	"log/slog"
	"testing"

	iris "github.com/park285/iris-client-go/v6/iris"
	"github.com/stretchr/testify/require"
)

func TestConfirmedImageAdmissionRequiresCanonicalReceipt(t *testing.T) {
	for _, state := range []string{"", "sent", "delivered", "success", "completed", "async", "pending", "accepted", " handoff_completed ", "HANDOFF_COMPLETED", "outcome_unknown", "failed"} {
		t.Run(state, func(t *testing.T) {
			fake := &fakeConfirmedIrisSender{}
			sender := NewConfirmedIrisImageReplySender(fake, slog.New(slog.DiscardHandler))
			accepted := &iris.ReplyAcceptedResponse{Success: true, Delivery: state, RequestID: "req"}
			err := sender.confirmAccepted(t.Context(), accepted)
			require.Error(t, err)
			require.NotErrorIs(t, err, iris.ErrRetryable)
			require.Empty(t, fake.statusRequests)
			require.Equal(t, state, accepted.Delivery)
		})
	}
}
