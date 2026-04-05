package memoryv2

import "unicode/utf8"

type TokenEstimator interface {
	Estimate(text string) int
}

type RoughEstimator struct{}

func (RoughEstimator) Estimate(text string) int {
	count := utf8.RuneCountInString(text)
	if count <= 0 {
		return 0
	}

	return (count + 2) / 3
}
