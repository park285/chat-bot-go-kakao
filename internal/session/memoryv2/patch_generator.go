package memoryv2

type PatchGenerator interface {
	GeneratePatch(in PatchGenInput) (Patch, error)
}

type PatchGenInput struct {
	ExistingState CanonicalState
	ExistingIndex ExistingIndex
	Turns         []Turn
}
