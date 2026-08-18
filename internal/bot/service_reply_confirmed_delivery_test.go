package bot

import (
	"errors"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
)

func TestRequireConfirmedDeliveryConflictIsPermanent(t *testing.T) {
	t.Parallel()

	err := requireConfirmedDelivery(irisreply.DeliveryConflict)
	if err == nil {
		t.Fatal("DeliveryConflict must return an error")
	}

	if !errors.Is(err, iris.ErrPermanent) {
		t.Fatalf("DeliveryConflict error = %v, want errors.Is(_, iris.ErrPermanent)", err)
	}
}

func TestRequireConfirmedDeliveryUnknownIsNotPermanent(t *testing.T) {
	t.Parallel()

	err := requireConfirmedDelivery(irisreply.DeliveryUnknown)
	if err == nil {
		t.Fatal("DeliveryUnknown must return an error")
	}

	if errors.Is(err, iris.ErrPermanent) {
		t.Fatalf("DeliveryUnknown error = %v, must not be permanent", err)
	}
}

func TestRequireConfirmedDeliverySuccessOutcomes(t *testing.T) {
	t.Parallel()

	for _, outcome := range []irisreply.DeliveryOutcome{irisreply.DeliveryFresh, irisreply.DeliveryDuplicate} {
		if err := requireConfirmedDelivery(outcome); err != nil {
			t.Fatalf("outcome %d error = %v, want nil", outcome, err)
		}
	}
}
