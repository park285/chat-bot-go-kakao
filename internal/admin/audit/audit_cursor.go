package audit

import (
	"encoding/base64"
	"fmt"
	"strconv"
	"strings"
)

const auditCursorPrefix = "offset:"

func normalizeAuditListOptions(options AuditListOptions) (normalizedAuditListOptions, error) {
	limit := options.Limit
	if limit <= 0 {
		limit = 50
	}

	if limit > AuditListMaxLimit {
		limit = AuditListMaxLimit
	}

	offset := options.Offset
	if strings.TrimSpace(options.Cursor) != "" {
		parsed, err := DecodeAuditCursor(options.Cursor)
		if err != nil {
			return normalizedAuditListOptions{}, fmt.Errorf("decode audit cursor: %w", err)
		}

		offset = parsed
	}

	if offset < 0 {
		offset = 0
	}

	return normalizedAuditListOptions{limit: limit, offset: offset}, nil
}

func EncodeAuditCursor(offset int) string {
	if offset < 0 {
		offset = 0
	}

	raw := fmt.Sprintf("%s%d", auditCursorPrefix, offset)

	return base64.RawURLEncoding.EncodeToString([]byte(raw))
}

func DecodeAuditCursor(raw string) (int, error) {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return 0, nil
	}

	decoded, err := base64.RawURLEncoding.DecodeString(raw)
	if err != nil {
		return 0, ErrInvalidAuditCursor
	}

	text := string(decoded)
	offsetText, ok := strings.CutPrefix(text, auditCursorPrefix)

	if !ok || offsetText == "" {
		return 0, ErrInvalidAuditCursor
	}

	offset, err := strconv.Atoi(offsetText)
	if err != nil || offset < 0 {
		return 0, ErrInvalidAuditCursor
	}

	return offset, nil
}
