package stock

import (
	"context"
	"errors"
	"fmt"
)

type CardGenerator struct {
	builder  *SnapshotBuilder
	renderer *Renderer
}

func NewCardGenerator(builder *SnapshotBuilder, renderer *Renderer) (*CardGenerator, error) {
	if builder == nil {
		return nil, errors.New("stock snapshot builder is required")
	}

	if renderer == nil {
		return nil, errors.New("stock card renderer is required")
	}

	return &CardGenerator{builder: builder, renderer: renderer}, nil
}

func (g *CardGenerator) Generate(ctx context.Context, query string) ([][]byte, error) {
	snapshot, err := g.builder.Build(ctx, query)
	if err != nil {
		return nil, fmt.Errorf("build stock snapshot: %w", classifyProviderError(err))
	}

	images, err := g.renderer.Render(snapshot)
	if err != nil {
		return nil, fmt.Errorf("render stock cards: %w", err)
	}

	return images, nil
}
