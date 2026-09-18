package irisreply

import (
	"fmt"

	"github.com/park285/iris-client-go/v2/iris"
)

// RequireConfirmation은 확인된 fresh/duplicate만 성공으로 인정한다.
// 종단 conflict는 ErrPermanent를 보존하고 unknown·invalid는 비영구 오류로 남긴다.
func (o DeliveryOutcome) RequireConfirmation() error {
	if o == DeliveryFresh || o == DeliveryDuplicate {
		return nil
	}

	// DeliveryConflict는 sender가 원본 409 HTTPError를 소거한 뒤의 terminal 판정이라, 여기서
	// ErrPermanent를 다시 실어주지 않으면 mention inbox 등의 permanent 분류가 재시도로 오분류한다.
	if o == DeliveryConflict {
		return fmt.Errorf("unconfirmed reply delivery outcome %d: %w", o, iris.ErrPermanent)
	}

	return fmt.Errorf("unconfirmed reply delivery outcome: %d", o)
}
