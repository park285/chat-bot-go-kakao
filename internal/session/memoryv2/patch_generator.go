package memoryv2

import memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"

type PatchGenerator interface {
	GeneratePatch(in PatchGenInput) (memtypes.Patch, error)
}

type PatchGenInput struct {
	ExistingState memtypes.CanonicalState
	ExistingIndex memtypes.ExistingIndex
	Turns         []memtypes.Turn
}
