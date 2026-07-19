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
	// DeliveryConflict는 동일한 ClientRequestID의 payload가 일치한다는 증거 없이
	// Iris가 409를 반환한 비성공 결과다.
	DeliveryConflict
)
