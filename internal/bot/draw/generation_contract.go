package draw

import "errors"

var (
	ErrImageGenerationRefused  = errors.New("image generation refused")
	ErrNoImageGenerated        = errors.New("image generation returned no image")
	ErrImageEditUnsupported    = errors.New("image edit unsupported")
	ErrInsufficientImageBudget = errors.New("insufficient image generation budget")
)
