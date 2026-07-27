package memoryv2

import (
	"strings"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func stateOpenItemIndex(items []memtypes.OpenItem) map[string]struct{} {
	index := make(map[string]struct{}, len(items))
	for i := range items {
		index[items[i].ID] = struct{}{}
	}

	return index
}

func stateArtifactIndex(items []memtypes.ArtifactItem) map[string]struct{} {
	index := make(map[string]struct{}, len(items))
	for i := range items {
		index[items[i].ID] = struct{}{}
	}

	return index
}

func validStatus(status string) bool {
	switch strings.TrimSpace(status) {
	case StatusActive, StatusSuperseded, StatusResolved, StatusArchived:
		return true
	default:
		return false
	}
}

func validPriority(priority string) bool {
	switch strings.TrimSpace(priority) {
	case PriorityHigh, PriorityNormal:
		return true
	default:
		return false
	}
}

func validOwner(owner string) bool {
	switch strings.TrimSpace(owner) {
	case OwnerUser, OwnerAssistant, OwnerShared, OwnerUnknown:
		return true
	default:
		return false
	}
}
