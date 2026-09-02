package draw

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	drawStateTTL                       = 24 * time.Hour
	drawStateKeyPrefix                 = "bot:draw:state:"
	drawStateMaxImageBytes             = 20 << 20
	drawStateMaxEncodedRecordBytes     = 28 << 20
	drawStateMaxStoreKeys              = 2
	drawStateMaxUserRecords            = 8
	drawStateMaxUserEncodedBytes       = 112 << 20
	drawStateMaxRecords                = 2000
	drawStateMaxTotalEncodedBytes      = 256 << 20
	drawStateMaxCoordinationFieldBytes = 1024
	drawStateMaxMIMETypeBytes          = 128
	drawStateMaxFutureSkew             = 2 * time.Minute
)

var (
	ErrDrawStateCoordinationKey  = errors.New("draw state coordination key unavailable")
	ErrDrawStateLimitExceeded    = errors.New("draw state limit exceeded")
	ErrNoValidDrawStateCandidate = errors.New("no valid draw state candidate")
	errInvalidDrawState          = errors.New("invalid draw state")
)

type drawStateLimits struct {
	maxImageBytes         int
	maxEncodedRecordBytes int
	maxStoreKeys          int
	maxUserRecords        int
	maxUserEncodedBytes   int
	maxRecords            int
	maxTotalEncodedBytes  int
	maxTTL                time.Duration
}

type preparedDrawStateRecord struct {
	keys    []string
	record  drawStateRecord
	raw     []byte
	userKey string
}

type drawStateUsage struct {
	records      int
	encodedBytes int
	userRecords  int
	userBytes    int
}

type ImageState struct {
	Prompt    string
	Image     types.ImageDownloadResult
	EditCount int
	StoredAt  time.Time
}

type StateRepository interface {
	Store(ctx context.Context, state *ImageState, meta *types.MessageContext) error
	Get(ctx context.Context, meta *types.MessageContext) (*ImageState, bool, error)
}

type drawStateMeta struct {
	RoomID           string `json:"roomId"`
	ThreadID         string `json:"threadId"`
	ThreadScope      int    `json:"threadScope"`
	ObservedThreadID string `json:"observedThreadId"`
	ChatLogID        string `json:"chatLogId"`
	RoomType         string `json:"roomType"`
	RoomLinkID       string `json:"roomLinkId"`
	UserID           string `json:"userId"`
}

type drawStateImageRecord struct {
	Data     []byte `json:"data"`
	MIMEType string `json:"mimeType"`
}

type drawStateRecord struct {
	Prompt       string               `json:"prompt"`
	Image        drawStateImageRecord `json:"image"`
	EditCount    int                  `json:"editCount"`
	Meta         drawStateMeta        `json:"meta"`
	StoredAt     time.Time            `json:"storedAt"`
	encodedBytes int                  `json:"-"`
	userKey      string               `json:"-"`
}

func defaultDrawStateLimits() drawStateLimits {
	return drawStateLimits{
		maxImageBytes:         drawStateMaxImageBytes,
		maxEncodedRecordBytes: drawStateMaxEncodedRecordBytes,
		maxStoreKeys:          drawStateMaxStoreKeys,
		maxUserRecords:        drawStateMaxUserRecords,
		maxUserEncodedBytes:   drawStateMaxUserEncodedBytes,
		maxRecords:            drawStateMaxRecords,
		maxTotalEncodedBytes:  drawStateMaxTotalEncodedBytes,
		maxTTL:                drawStateTTL,
	}
}

func normalizeDrawStateLimits(limits drawStateLimits) drawStateLimits {
	defaults := defaultDrawStateLimits()

	if limits.maxImageBytes <= 0 {
		limits.maxImageBytes = defaults.maxImageBytes
	}

	if limits.maxEncodedRecordBytes <= 0 {
		limits.maxEncodedRecordBytes = defaults.maxEncodedRecordBytes
	}

	if limits.maxStoreKeys <= 0 {
		limits.maxStoreKeys = defaults.maxStoreKeys
	}

	if limits.maxUserRecords <= 0 {
		limits.maxUserRecords = defaults.maxUserRecords
	}

	if limits.maxUserEncodedBytes <= 0 {
		limits.maxUserEncodedBytes = defaults.maxUserEncodedBytes
	}

	if limits.maxRecords <= 0 {
		limits.maxRecords = defaults.maxRecords
	}

	if limits.maxTotalEncodedBytes <= 0 {
		limits.maxTotalEncodedBytes = defaults.maxTotalEncodedBytes
	}

	if limits.maxTTL <= 0 {
		limits.maxTTL = defaults.maxTTL
	}

	return limits
}

func prepareDrawStateRecord(
	state *ImageState,
	meta *types.MessageContext,
	now time.Time,
	ttl time.Duration,
	limits drawStateLimits,
) (preparedDrawStateRecord, error) {
	limits = normalizeDrawStateLimits(limits)

	if err := validateDrawStateTTL(ttl, limits); err != nil {
		return preparedDrawStateRecord{}, fmt.Errorf("validate draw state TTL: %w", err)
	}

	if err := validateDrawStateInput(state, meta, limits); err != nil {
		return preparedDrawStateRecord{}, fmt.Errorf("validate draw state input: %w", err)
	}

	if meta == nil {
		return preparedDrawStateRecord{}, fmt.Errorf("validate draw state input: validate draw state metadata: %w", ErrDrawStateCoordinationKey)
	}

	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		return preparedDrawStateRecord{}, fmt.Errorf("resolve draw state keys: %w", err)
	}

	if len(keys) == 0 || len(keys) > limits.maxStoreKeys {
		return preparedDrawStateRecord{}, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("store key count", len(keys), limits.maxStoreKeys))
	}

	record := newDrawStateRecord(state, meta, now)

	raw, err := jsonv2.Marshal(record)
	if err != nil {
		return preparedDrawStateRecord{}, fmt.Errorf("encode draw state record: %w", err)
	}

	if len(raw) > limits.maxEncodedRecordBytes {
		return preparedDrawStateRecord{}, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("encoded record bytes", len(raw), limits.maxEncodedRecordBytes))
	}

	record.encodedBytes = len(raw)
	record.userKey = strings.TrimSpace(meta.UserID)

	return preparedDrawStateRecord{
		keys:    keys,
		record:  record,
		raw:     raw,
		userKey: record.userKey,
	}, nil
}

func validateGeneratedDrawImage(result *DrawImageResult, limits drawStateLimits) error {
	if result == nil {
		return nil
	}

	limits = normalizeDrawStateLimits(limits)
	if len(result.ImageData) > limits.maxImageBytes {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("generated image bytes", len(result.ImageData), limits.maxImageBytes))
	}

	return nil
}

func validateDrawStateInput(state *ImageState, meta *types.MessageContext, limits drawStateLimits) error {
	if state == nil || len(state.Image.Data) == 0 {
		return fmt.Errorf("%w: image data is empty", errInvalidDrawState)
	}

	if len(state.Image.Data) > limits.maxImageBytes {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("image bytes", len(state.Image.Data), limits.maxImageBytes))
	}

	if len(strings.TrimSpace(state.Image.MIMEType)) > drawStateMaxMIMETypeBytes {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("MIME type bytes", len(strings.TrimSpace(state.Image.MIMEType)), drawStateMaxMIMETypeBytes))
	}

	if err := validateDrawStateMeta(meta); err != nil {
		return fmt.Errorf("validate draw state metadata: %w", err)
	}

	return nil
}

func validateDrawStateRecord(record *drawStateRecord, limits drawStateLimits) error {
	if record == nil {
		return fmt.Errorf("%w: stored record is nil", ErrDrawStateLimitExceeded)
	}

	if len(record.Image.Data) == 0 {
		return fmt.Errorf("%w: image data is empty", errInvalidDrawState)
	}

	if len(record.Image.Data) > limits.maxImageBytes {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("image bytes", len(record.Image.Data), limits.maxImageBytes))
	}

	mimeType := strings.TrimSpace(record.Image.MIMEType)
	if len(mimeType) > drawStateMaxMIMETypeBytes {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("MIME type bytes", len(mimeType), drawStateMaxMIMETypeBytes))
	}

	if err := validateDrawStateMeta(drawStateMetaToMessageMeta(record.Meta)); err != nil {
		return fmt.Errorf("validate stored draw state metadata: %w", err)
	}

	return nil
}

func validateDrawStateMeta(meta *types.MessageContext) error {
	if meta == nil {
		return ErrDrawStateCoordinationKey
	}

	if strings.TrimSpace(meta.RoomID) == "" || strings.TrimSpace(meta.UserID) == "" {
		return ErrDrawStateCoordinationKey
	}

	for field, value := range map[string]string{
		"room ID":            meta.RoomID,
		"thread ID":          meta.ThreadID,
		"observed thread ID": meta.ObservedThreadID,
		"chat log ID":        meta.ChatLogID,
		"room type":          meta.RoomType,
		"room link ID":       meta.RoomLinkID,
		"user ID":            meta.UserID,
	} {
		if len(strings.TrimSpace(value)) > drawStateMaxCoordinationFieldBytes {
			return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail(field+" bytes", len(strings.TrimSpace(value)), drawStateMaxCoordinationFieldBytes))
		}
	}

	return nil
}

func validateDrawStateTTL(ttl time.Duration, limits drawStateLimits) error {
	if ttl <= 0 || ttl > limits.maxTTL {
		return fmt.Errorf("%w: ttl must be within (0, %s]", ErrDrawStateLimitExceeded, limits.maxTTL)
	}

	return nil
}

func drawStateEffectiveStoredAt(storedAt, now time.Time) time.Time {
	if storedAt.After(now) {
		return now
	}

	return storedAt
}

func validateDrawStateCapacity(usage drawStateUsage, prepared preparedDrawStateRecord, limits drawStateLimits) error {
	addedRecords := len(prepared.keys)
	addedBytes := len(prepared.raw) * addedRecords

	if addedRecords > limits.maxRecords-usage.records {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("global record count", usage.records+addedRecords, limits.maxRecords))
	}

	if addedBytes > limits.maxTotalEncodedBytes-usage.encodedBytes {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("global encoded bytes", usage.encodedBytes+addedBytes, limits.maxTotalEncodedBytes))
	}

	if addedRecords > limits.maxUserRecords-usage.userRecords {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("user record count", usage.userRecords+addedRecords, limits.maxUserRecords))
	}

	if addedBytes > limits.maxUserEncodedBytes-usage.userBytes {
		return fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("user encoded bytes", usage.userBytes+addedBytes, limits.maxUserEncodedBytes))
	}

	return nil
}

func drawStateLimitDetail(kind string, actual, limit int) string {
	return fmt.Sprintf("%s %d exceeds %d", kind, actual, limit)
}

func drawStateReplacementSet(keys []string) map[string]struct{} {
	replacements := make(map[string]struct{}, len(keys))
	for _, key := range keys {
		replacements[key] = struct{}{}
	}

	return replacements
}

func encodedDrawStateRecordSize(record *drawStateRecord, limits drawStateLimits) (int, error) {
	if record == nil {
		return 0, nil
	}

	if record.encodedBytes > 0 {
		if record.encodedBytes > limits.maxEncodedRecordBytes {
			return 0, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("encoded record bytes", record.encodedBytes, limits.maxEncodedRecordBytes))
		}

		return record.encodedBytes, nil
	}

	raw, err := jsonv2.Marshal(record)
	if err != nil {
		return 0, fmt.Errorf("encode existing draw state record: %w", err)
	}

	if len(raw) > limits.maxEncodedRecordBytes {
		return 0, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("encoded record bytes", len(raw), limits.maxEncodedRecordBytes))
	}

	record.encodedBytes = len(raw)

	return len(raw), nil
}

func newDrawStateRecord(state *ImageState, meta *types.MessageContext, now time.Time) drawStateRecord {
	if state == nil {
		state = &ImageState{}
	}

	return drawStateRecord{
		Prompt: truncateDrawStatePrompt(state.Prompt),
		Image: drawStateImageRecord{
			Data:     append([]byte(nil), state.Image.Data...),
			MIMEType: strings.TrimSpace(state.Image.MIMEType),
		},
		EditCount: state.EditCount,
		Meta:      snapshotDrawStateMeta(meta),
		StoredAt:  now,
	}
}

func (r *drawStateRecord) toState() *ImageState {
	if r == nil {
		return nil
	}

	return &ImageState{
		Prompt: r.Prompt,
		Image: types.ImageDownloadResult{
			Data:     append([]byte(nil), r.Image.Data...),
			MIMEType: r.Image.MIMEType,
		},
		EditCount: r.EditCount,
		StoredAt:  r.StoredAt,
	}
}
