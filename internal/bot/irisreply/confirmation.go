package irisreply

import (
	"fmt"

	"github.com/park285/iris-client-go/v5/iris"
)

func (o DeliveryOutcome) RequireConfirmation() error {
	if o == DeliveryFresh || o == DeliveryDuplicate {
		return nil
	}

	if o == DeliveryConflict {
		return fmt.Errorf("unconfirmed reply delivery outcome %d: %w", o, iris.ErrPermanent)
	}

	return fmt.Errorf("unconfirmed reply delivery outcome: %d", o)
}
