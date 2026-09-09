package stock

import "github.com/go-analyze/charts"

const (
	summaryWidth  = 880
	summaryHeight = 560
)

var cardTheme = struct {
	summaryBackground charts.Color
	primaryText       charts.Color
	secondaryText     charts.Color
	mutedText         charts.Color
	grid              charts.Color
	positive          charts.Color
	negative          charts.Color
	badge             charts.Color
	rangeTrack        charts.Color
}{
	summaryBackground: charts.ColorFromHex("#ffffff"),
	primaryText:       charts.ColorFromHex("#191f28"),
	secondaryText:     charts.ColorFromHex("#4e5968"),
	mutedText:         charts.ColorFromHex("#6b7684"),
	grid:              charts.ColorFromHex("#e5e8eb"),
	positive:          charts.ColorFromHex("#d92d4c"),
	negative:          charts.ColorFromHex("#2466cf"),
	badge:             charts.ColorFromHex("#f2f4f6"),
	rangeTrack:        charts.ColorFromHex("#e5e8eb"),
}
