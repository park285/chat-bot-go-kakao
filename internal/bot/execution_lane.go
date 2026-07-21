package bot

import (
	"context"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	executionPartitionSeparator = "\x1f"
	executionFallbackPrefix     = "room-thread" + executionPartitionSeparator
)

// ExecutionLane is the independent ordering/admission lane for paid work.
//
// The concurrency contract is:
//   - different users may run in parallel;
//   - one user's standard and draw work may run in parallel;
//   - one user's work in the same lane remains ordered;
//   - when user identity is unavailable, all lanes fall back to the room/thread
//     boundary and therefore remain conservatively serialized.
type ExecutionLane string

const (
	// ExecutionLaneStandard orders ordinary command and conversation work.
	ExecutionLaneStandard ExecutionLane = "standard"
	// ExecutionLaneDraw orders image generation and image edit work.
	ExecutionLaneDraw ExecutionLane = "draw"
)

// Keep private aliases for package-local call sites while making the domain
// type available to adapters and contract tests.
type executionLane = ExecutionLane

const (
	executionLaneStandard = ExecutionLaneStandard
	executionLaneDraw     = ExecutionLaneDraw
)

// ExecutionPartition is the canonical result consumed by both the durable
// inbox and the paid-work limiter. Callers must not rebuild its keys.
//
// Identified work uses the legacy-compatible raw key
// "<user-id>\x1f<lane>". Identity-less work has no persisted ordering
// partition; the durable inbox falls back to ordering_key, while the limiter
// uses the same room/thread fallback boundary in memory.
type ExecutionPartition struct {
	identity             string
	lane                 ExecutionLane
	orderingPartitionKey string
	paidWorkKey          string
}

// Identity returns the normalized user identity, or an empty string for fallback work.
func (p ExecutionPartition) Identity() string {
	return p.identity
}

// Lane returns the execution lane selected for the work.
func (p ExecutionPartition) Lane() ExecutionLane {
	return p.lane
}

// OrderingPartitionKey returns the legacy-compatible raw key hashed by the durable inbox.
func (p ExecutionPartition) OrderingPartitionKey() string {
	return p.orderingPartitionKey
}

// PaidWorkKey returns the in-memory limiter key for this execution partition.
func (p ExecutionPartition) PaidWorkKey() string {
	return p.paidWorkKey
}

// IsFallback reports whether the partition uses the identity-less room/thread boundary.
func (p ExecutionPartition) IsFallback() bool {
	return p.Valid() && p.identity == ""
}

// Valid reports whether the resolver produced a usable execution partition.
func (p ExecutionPartition) Valid() bool {
	return p.lane.valid() && p.paidWorkKey != ""
}

// ResolveExecutionPartition is the only production builder for execution
// partition keys. The identified key encoding is persisted indirectly as a
// SHA-256 digest, so changing it requires an explicit data migration.
func ResolveExecutionPartition(userID, roomID, threadID string, lane ExecutionLane) (ExecutionPartition, bool) {
	if !lane.valid() {
		return ExecutionPartition{}, false
	}

	identity := strings.TrimSpace(userID)
	if identity != "" {
		key := identity + executionPartitionSeparator + string(lane)

		return ExecutionPartition{
			identity:             identity,
			lane:                 lane,
			orderingPartitionKey: key,
			paidWorkKey:          key,
		}, true
	}

	return ExecutionPartition{
		lane:        lane,
		paidWorkKey: executionFallbackPrefix + executionRoomThreadScope(roomID, threadID),
	}, true
}

type executionPartitionContextKey struct{}

// withExecutionPartition carries the canonical webhook resolver result into
// downstream managed jobs. This prevents the paid-work limiter from deriving
// lane or fallback scope independently from durable inbox admission.
func withExecutionPartition(ctx context.Context, partition ExecutionPartition) context.Context {
	if !partition.Valid() {
		return ctx
	}

	if ctx == nil {
		ctx = context.Background()
	}

	return context.WithValue(ctx, executionPartitionContextKey{}, partition)
}

func executionPartitionFromContext(ctx context.Context) (ExecutionPartition, bool) {
	if ctx == nil {
		return ExecutionPartition{}, false
	}

	partition, ok := ctx.Value(executionPartitionContextKey{}).(ExecutionPartition)

	return partition, ok && partition.Valid()
}

func (lane ExecutionLane) valid() bool {
	return lane == ExecutionLaneStandard || lane == ExecutionLaneDraw
}

func executionRoomThreadScope(roomID, threadID string) string {
	roomID = strings.TrimSpace(roomID)
	threadID = strings.TrimSpace(threadID)

	if roomID != "" && threadID != "" {
		return roomID + executionPartitionSeparator + threadID
	}

	return roomID
}

func executionLaneForMessage(text string) ExecutionLane {
	return executionLaneForCommand(parse.ParseCommand(text).Kind)
}

func executionLaneForCommand(kind parse.CommandKind) ExecutionLane {
	switch kind {
	case parse.CommandDrawImage, parse.CommandDrawImageEdit:
		return ExecutionLaneDraw
	default:
		return ExecutionLaneStandard
	}
}
