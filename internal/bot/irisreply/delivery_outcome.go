package irisreply

// DeliveryOutcome은 확인된 text/markdown reply admission의 결과를 나타낸다.
type DeliveryOutcome uint8

const (
	// DeliveryUnknown은 확인 가능한 admission 결과가 없음을 나타낸다.
	DeliveryUnknown DeliveryOutcome = iota
	// DeliveryFresh는 이번 요청이 새 reply로 admission되었음을 나타낸다.
	DeliveryFresh
	// DeliveryDuplicate는 동일한 ClientRequestID와 semantic payload가 이미 admission되었음을 나타낸다.
	DeliveryDuplicate
	// DeliveryConflict는 동일한 ClientRequestID의 새 send가 수용되지 않았음을
	// Iris의 검증된 terminal code로 확인한 비성공 결과다.
	DeliveryConflict
)

// String은 telemetry와 log에 사용할 bounded outcome label을 반환한다.
func (o DeliveryOutcome) String() string {
	switch o {
	case DeliveryFresh:
		return "fresh"
	case DeliveryDuplicate:
		return "duplicate"
	case DeliveryConflict:
		return "conflict"
	case DeliveryUnknown:
		return "unknown"
	default:
		return "unknown"
	}
}
