package stock

import (
	"cmp"
	"math/big"
	"strconv"
	"strings"

	"github.com/go-analyze/charts"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func formatPrice(value string, currency tossinvest.Currency) string {
	value = groupedDecimal(strings.TrimSpace(value))

	if currency == tossinvest.CurrencyKRW {
		return value + "원"
	}

	return "$" + value
}

func formatAmount(value float64, currency tossinvest.Currency) string {
	decimals := 0

	if currency == tossinvest.CurrencyUSD {
		decimals = 2
	}

	formatted := groupedDecimal(strconv.FormatFloat(value, 'f', decimals, 64))

	if currency == tossinvest.CurrencyKRW {
		return formatted + "원"
	}

	return "$" + formatted
}

func formatChange(snapshot Snapshot) string {
	if snapshot.Change == nil || snapshot.ChangePercent == nil {
		return "전일 대비 데이터 부족"
	}

	decimals := 0
	suffix := "원"

	if snapshot.Currency == tossinvest.CurrencyUSD {
		decimals = 2
		suffix = ""
	}

	return formatSigned(*snapshot.Change, decimals) + suffix + " (" + formatSigned(*snapshot.ChangePercent, 2) + "%)"
}

func formatReturn(value *float64) string {
	if value == nil {
		return "데이터 부족"
	}

	return formatSigned(*value, 2) + "%"
}

func formatSigned(value float64, decimals int) string {
	prefix := ""

	if value >= 0 {
		prefix = "+"
	}

	return prefix + groupedDecimal(strconv.FormatFloat(value, 'f', decimals, 64))
}

func groupedDecimal(value string) string {
	sign := ""

	if rest, ok := strings.CutPrefix(value, "+"); ok {
		sign, value = "+", rest
	} else if rest, ok := strings.CutPrefix(value, "-"); ok {
		sign, value = "-", rest
	}

	integer, fraction, found := strings.Cut(value, ".")
	for index := len(integer) - 3; index > 0; index -= 3 {
		integer = integer[:index] + "," + integer[index:]
	}

	if found {
		return sign + integer + "." + fraction
	}

	return sign + integer
}

func formatMarketCap(value *big.Rat, currency tossinvest.Currency) string {
	text := new(big.Int).Quo(value.Num(), value.Denom()).String()

	if currency == tossinvest.CurrencyUSD {
		return "$" + groupedDecimal(text)
	}

	return formatKoreanWonInteger(text)
}

func formatKoreanWonInteger(value string) string {
	digits := cmp.Or(strings.TrimLeft(value, "0"), "0")

	if len(digits) <= 8 {
		return groupedDecimal(digits) + "원"
	}

	eokStart := max(0, len(digits)-12)
	eokEnd := len(digits) - 8
	jo := strings.TrimLeft(digits[:eokStart], "0")
	eok := strings.TrimLeft(digits[eokStart:eokEnd], "0")
	parts := make([]string, 0, 2)

	if jo != "" {
		parts = append(parts, groupedDecimal(jo)+"조")
	}

	if eok != "" {
		parts = append(parts, groupedDecimal(eok)+"억")
	}

	if len(parts) == 0 {
		return "0원"
	}

	return strings.Join(parts, " ")
}

func changeColor(value float64) charts.Color {
	if value < 0 {
		return cardTheme.negative
	}

	return cardTheme.positive
}

func returnColor(value *float64) charts.Color {
	if value == nil {
		return cardTheme.mutedText
	}

	return changeColor(*value)
}
