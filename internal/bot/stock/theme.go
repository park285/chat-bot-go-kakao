package stock

import "github.com/go-analyze/charts"

const (
	summaryWidth     = 965
	summaryHeight    = 603
	priceWidth       = 1200
	priceHeight      = 944
	indicatorsWidth  = 1323
	indicatorsHeight = 864
)

var cardTheme = struct {
	summaryBackground charts.Color
	chartBackground   charts.Color
	primaryText       charts.Color
	secondaryText     charts.Color
	mutedText         charts.Color
	grid              charts.Color
	positive          charts.Color
	negative          charts.Color
	ma20              charts.Color
	ma60              charts.Color
	bollinger         charts.Color
	bollingerFill     charts.Color
	rsi               charts.Color
	rsiFill           charts.Color
	macd              charts.Color
	signal            charts.Color
	badge             charts.Color
	rangeTrack        charts.Color
}{
	summaryBackground: charts.ColorFromHex("#0f0f0f"),
	chartBackground:   charts.ColorFromHex("#111723"),
	primaryText:       charts.ColorFromHex("#f4f5f7"),
	secondaryText:     charts.ColorFromHex("#c4c7ce"),
	mutedText:         charts.ColorFromHex("#777c87"),
	grid:              charts.ColorFromHex("#27303e"),
	positive:          charts.ColorFromHex("#ff2f5d"),
	negative:          charts.ColorFromHex("#008cff"),
	ma20:              charts.ColorFromHex("#ffae00"),
	ma60:              charts.ColorFromHex("#b33fc0"),
	bollinger:         charts.ColorFromHex("#1c92b8"),
	bollingerFill:     charts.ColorFromHex("#1c92b842"),
	rsi:               charts.ColorFromHex("#286cff"),
	rsiFill:           charts.ColorFromHex("#286cff16"),
	macd:              charts.ColorFromHex("#ff9900"),
	signal:            charts.ColorFromHex("#d7dbe3"),
	badge:             charts.ColorFromHex("#555b66"),
	rangeTrack:        charts.ColorFromHex("#333333"),
}
