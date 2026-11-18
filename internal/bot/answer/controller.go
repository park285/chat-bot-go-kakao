package answer

import (
	"context"
)

type Controller struct {
	Deps Deps

	PrepareGeneration func(context.Context) GenerationPreparation
}
