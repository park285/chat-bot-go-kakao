package irisreply

type DeliveryOutcome uint8

const (
	DeliveryUnknown DeliveryOutcome = iota
	DeliveryFresh
	DeliveryDuplicate
	DeliveryConflict
)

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
