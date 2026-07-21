package types

import (
	"hash/maphash"
	"strings"
)

const (
	executionPartitionSeparator = "\x1f"
	executionFallbackPrefix     = "room-thread"
)

// ExecutionLane은 서로 독립적으로 실행할 수 있는 작업 순서 lane이다.
type ExecutionLane string

const (
	// ExecutionLaneStandard는 일반 대화와 상태 변경 명령을 직렬화한다.
	ExecutionLaneStandard ExecutionLane = "standard"
	// ExecutionLaneDraw는 이미지 생성과 이미지 수정을 직렬화한다.
	ExecutionLaneDraw ExecutionLane = "draw"
)

// ExecutionPartition은 durable inbox와 paid-work limiter가 공유하는 불변 실행 경계다.
// 필드를 비공개로 유지해 resolver 외부에서 key를 임의 조립하지 못하게 한다.
//
// Resolver는 key 문자열을 미리 만들지 않는다. webhook 변환 hot path에서는
// 정규화된 원본 좌표만 값으로 전달하고, 실제 DB persistence 또는 외부 표현이
// 필요한 시점에만 호환 문자열을 materialize한다.
type ExecutionPartition struct {
	identity string
	roomID   string
	threadID string
	lane     ExecutionLane
	fallback bool
}

// ExecutionPartitionKey는 paid-work limiter가 사용하는 allocation-free comparable key다.
// 외부 패키지는 생성할 수 없고 ExecutionPartition.PaidWorkCoordinate로만 얻는다.
type ExecutionPartitionKey struct {
	identity string
	roomID   string
	threadID string
	lane     ExecutionLane
	fallback bool
}

// ResolveExecutionPartition은 실행 partition을 만드는 유일한 생성자다.
// identified key의 raw encoding은 기존 persisted digest 호환성을 위해
// "<trimmed-user-id>\x1f<lane>" 형식을 유지한다.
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

	return ExecutionPartition{
		roomID:   strings.TrimSpace(roomID),
		threadID: strings.TrimSpace(threadID),
		lane:     lane,
		fallback: true,
	}, true
}

// Identity는 정규화된 사용자 identity를 반환한다. fallback partition이면 빈 문자열이다.
func (p ExecutionPartition) Identity() string {
	return p.identity
}

// Lane은 partition의 실행 lane을 반환한다.
func (p ExecutionPartition) Lane() ExecutionLane {
	return p.lane
}

// OrderingPartitionKey는 durable inbox가 persistence 전에 digest할 raw key를 반환한다.
// identity-less fallback은 기존 ordering_key 직렬화를 사용하므로 빈 문자열을 반환한다.
func (p ExecutionPartition) OrderingPartitionKey() string {
	if !p.Valid() || p.fallback {
		return ""
	}

	return buildIdentifiedExecutionPartitionKey(p.identity, p.lane)
}

// PaidWorkCoordinate는 limiter map과 shard hash에 직접 사용하는 comparable key를 반환한다.
func (p ExecutionPartition) PaidWorkCoordinate() ExecutionPartitionKey {
	if !p.Valid() {
		return ExecutionPartitionKey{}
	}

	return ExecutionPartitionKey{
		identity: p.identity,
		roomID:   p.roomID,
		threadID: p.threadID,
		lane:     p.lane,
		fallback: p.fallback,
	}
}

// PaidWorkKey는 진단과 compatibility test를 위한 canonical 문자열 표현을 반환한다.
func (p ExecutionPartition) PaidWorkKey() string {
	return p.PaidWorkCoordinate().String()
}

// IsFallback은 identity-less room/thread fallback partition인지 반환한다.
func (p ExecutionPartition) IsFallback() bool {
	return p.Valid() && p.fallback
}

// Valid는 resolver가 완전한 partition을 생성했는지 반환한다.
func (p ExecutionPartition) Valid() bool {
	return executionPartitionFieldsValid(p.identity, p.roomID, p.threadID, p.lane, p.fallback)
}

// Valid는 limiter key가 완전한지 반환한다.
func (k ExecutionPartitionKey) Valid() bool {
	return executionPartitionFieldsValid(k.identity, k.roomID, k.threadID, k.lane, k.fallback)
}

// Hash는 문자열 조립 없이 limiter shard 선택용 hash를 계산한다.
func (k ExecutionPartitionKey) Hash(seed maphash.Seed) uint64 {
	if !k.Valid() {
		return 0
	}

	var hash maphash.Hash
	hash.SetSeed(seed)

	if k.fallback {
		_, _ = hash.WriteString(executionFallbackPrefix)
		_, _ = hash.WriteString(executionPartitionSeparator)
		_, _ = hash.WriteString(k.roomID)
		if k.roomID != "" && k.threadID != "" {
			_, _ = hash.WriteString(executionPartitionSeparator)
			_, _ = hash.WriteString(k.threadID)
		}
	} else {
		_, _ = hash.WriteString(k.identity)
		_, _ = hash.WriteString(executionPartitionSeparator)
		_, _ = hash.WriteString(string(k.lane))
	}

	return hash.Sum64()
}

// String은 기존 limiter key encoding과 동일한 진단 표현을 반환한다.
func (k ExecutionPartitionKey) String() string {
	if !k.Valid() {
		return ""
	}
	if k.fallback {
		return buildFallbackExecutionPartitionKey(k.roomID, k.threadID)
	}

	return buildIdentifiedExecutionPartitionKey(k.identity, k.lane)
}

// Valid는 지원되는 execution lane인지 반환한다.
func (lane ExecutionLane) Valid() bool {
	return lane == ExecutionLaneStandard || lane == ExecutionLaneDraw
}

func executionPartitionFieldsValid(identity, roomID, threadID string, lane ExecutionLane, fallback bool) bool {
	if !lane.Valid() {
		return false
	}
	if fallback {
		return identity == ""
	}

	return identity != "" && roomID == "" && threadID == ""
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
