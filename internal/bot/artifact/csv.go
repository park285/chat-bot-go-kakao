package artifact

import (
	"bytes"
	"encoding/csv"
	"errors"
	"fmt"
	"strings"
	"unicode"
)

func normalizeCSV(source string) ([]byte, error) {
	reader := csv.NewReader(strings.NewReader(source))

	reader.FieldsPerRecord = -1

	records, err := reader.ReadAll()
	if err != nil {
		return nil, fmt.Errorf("parse CSV: %w", err)
	}

	if len(records) == 0 {
		return nil, errors.New("CSV must contain at least one row")
	}

	if len(records) > maxCSVRows {
		return nil, fmt.Errorf("CSV rows exceed %d", maxCSVRows)
	}

	for rowIndex := range records {
		if len(records[rowIndex]) > maxCSVColumns {
			return nil, fmt.Errorf("CSV row %d columns exceed %d", rowIndex, maxCSVColumns)
		}

		for columnIndex := range records[rowIndex] {
			records[rowIndex][columnIndex] = escapeSpreadsheetFormula(records[rowIndex][columnIndex])
		}
	}

	var output bytes.Buffer

	writer := csv.NewWriter(&output)

	if err := writer.WriteAll(records); err != nil {
		return nil, fmt.Errorf("write CSV: %w", err)
	}

	return output.Bytes(), nil
}

func escapeSpreadsheetFormula(value string) string {
	trimmed := strings.TrimLeftFunc(value, isSpreadsheetFormulaPadding)
	if trimmed == "" || strings.HasPrefix(trimmed, "'") {
		return value
	}

	switch trimmed[0] {
	case '=', '+', '-', '@':
		return "'" + value
	default:
		return value
	}
}

func isSpreadsheetFormulaPadding(char rune) bool {
	return unicode.IsSpace(char) || char == '\uFEFF' || char == '\u200B' || char == '\u200C' || char == '\u200D' || char == '\u2060'
}
