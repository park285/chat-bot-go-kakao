package types

import (
	"hash/maphash"
	"strings"
)

const (
	executionPartitionSeparator = "\x1f"
	executionFallbackPrefix     = "room-thread"
)

type ExecutionLane string

const (
	ExecutionLaneStandard ExecutionLane = "standard"
	ExecutionLaneDraw     ExecutionLane = "draw"
)

type ExecutionPartition struct {
	identity string
	roomID   string
	threadID string
	lane     ExecutionLane
	fallback bool
}

type ExecutionPartitionKey struct {
	identity string
	roomID   string
	threadID string
	lane     ExecutionLane
	fallback bool
}

func ResolveExecutionPartition(userID, roomID, threadID string, lane ExecutionLane) (ExecutionPartition, bool) {
	if !lane.Valid() {
		return ExecutionPartition{}, false
	}

	identity := strings.TrimSpace(userID)
	if identity != "" {
		return ExecutionPartition{
			identity: identity,
			lane:     lane,
		}, true
	}

	roomID = strings.TrimSpace(roomID)
	threadID = strings.TrimSpace(threadID)

	if roomID == "" || threadID == "" {
		threadID = ""
	}

	return ExecutionPartition{
		roomID:   roomID,
		threadID: threadID,
		lane:     lane,
		fallback: true,
	}, true
}

func (p ExecutionPartition) Identity() string {
	return p.identity
}

func (p ExecutionPartition) Lane() ExecutionLane {
	return p.lane
}

func (p ExecutionPartition) OrderingPartitionKey() string {
	if !p.Valid() {
		return ""
	}

	return p.PaidWorkCoordinate().String()
}

func (p ExecutionPartition) PaidWorkCoordinate() ExecutionPartitionKey {
	if !p.Valid() {
		return ExecutionPartitionKey{}
	}

	if p.fallback {
		return ExecutionPartitionKey{
			roomID:   p.roomID,
			threadID: p.threadID,
			fallback: true,
		}
	}

	return ExecutionPartitionKey{
		identity: p.identity,
		lane:     p.lane,
	}
}

func (p ExecutionPartition) IsFallback() bool {
	return p.Valid() && p.fallback
}

func (p ExecutionPartition) Valid() bool {
	if !p.lane.Valid() {
		return false
	}

	if p.fallback {
		return p.identity == ""
	}

	return p.identity != "" && p.roomID == "" && p.threadID == ""
}

func (k ExecutionPartitionKey) Valid() bool {
	if k.fallback {
		return k.identity == "" && k.lane == ""
	}

	return k.identity != "" && k.roomID == "" && k.threadID == "" && k.lane.Valid()
}

func (k ExecutionPartitionKey) Hash(seed maphash.Seed) uint64 {
	if !k.Valid() {
		return 0
	}

	return maphash.Comparable(seed, k)
}

func (k ExecutionPartitionKey) String() string {
	if !k.Valid() {
		return ""
	}

	if k.fallback {
		return buildFallbackExecutionPartitionKey(k.roomID, k.threadID)
	}

	return buildIdentifiedExecutionPartitionKey(k.identity, k.lane)
}

func (lane ExecutionLane) Valid() bool {
	return lane == ExecutionLaneStandard || lane == ExecutionLaneDraw
}

func buildIdentifiedExecutionPartitionKey(identity string, lane ExecutionLane) string {
	var key strings.Builder

	key.Grow(len(identity) + len(executionPartitionSeparator) + len(lane))
	key.WriteString(identity)
	key.WriteString(executionPartitionSeparator)
	key.WriteString(string(lane))

	return key.String()
}

func buildFallbackExecutionPartitionKey(roomID, threadID string) string {
	capacity := len(executionFallbackPrefix) + len(executionPartitionSeparator) + len(roomID)
	includeThread := roomID != "" && threadID != ""

	if includeThread {
		capacity += len(executionPartitionSeparator) + len(threadID)
	}

	var key strings.Builder

	key.Grow(capacity)
	key.WriteString(executionFallbackPrefix)
	key.WriteString(executionPartitionSeparator)
	key.WriteString(roomID)

	if includeThread {
		key.WriteString(executionPartitionSeparator)
		key.WriteString(threadID)
	}

	return key.String()
}
