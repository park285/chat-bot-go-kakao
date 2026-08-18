package media

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"strings"
	"sync"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
)

const (
	MediaRefVersion = 1

	MaxChunkBytes = 512 * 1024
	MaxImageBytes = 20 * 1024 * 1024
	MaxFileBytes  = 30 * 1024 * 1024
	MaxMediaCount = 10

	BrokerTimeout = 30 * time.Second

	MessageTypeImage      = "2"
	MessageTypeFile       = "18"
	MessageTypeMultiImage = "27"
)

var (
	ErrInvalidMediaRef      = errors.New("invalid media ref")
	ErrInvalidChunkResponse = errors.New("invalid media chunk response")
	ErrMediaTooLarge        = errors.New("media exceeds the size limit")
	ErrMediaIntegrity       = errors.New("media integrity validation failed")
	ErrMediaFormat          = errors.New("unsupported media format")
	ErrMediaMetadata        = errors.New("media chunk metadata is not stable")
	ErrMediaIncomplete      = errors.New("media chunks are incomplete")
	ErrMediaContextNil      = errors.New("media context is nil")
	ErrMediaClientNil       = errors.New("iris media client is nil")
	ErrMediaBudgetNil       = errors.New("multi-image batch budget is nil")
	ErrMediaBudgetMismatch  = errors.New("media ref does not belong to the batch budget")
	ErrMediaAlreadyConsumed = errors.New("media index was already consumed in this batch")
)

type chunkFetcher interface {
	FetchChunk(context.Context, iris.MediaChunkRequest) (ChunkResponse, error)
}

type irisChunkFetcher struct {
	client iris.MediaClient
}

func (fetcher irisChunkFetcher) FetchChunk(
	ctx context.Context,
	request iris.MediaChunkRequest,
) (ChunkResponse, error) {
	response, err := fetcher.client.FetchMediaChunk(ctx, request)
	if err != nil {
		return ChunkResponse{}, fmt.Errorf("fetch Iris media chunk: %w", err)
	}

	if response == nil {
		return ChunkResponse{}, ErrInvalidChunkResponse
	}

	return ChunkResponse{
		ChunkBase64: response.ChunkBase64,
		TotalLength: response.TotalLength,
		MIMEType:    response.MIMEType,
		SHA256:      response.SHA256,
		EOF:         response.EOF,
		MediaCount:  response.MediaCount,
	}, nil
}

// Assembler는 iris-client-go의 BotControl 인증 transport만 사용한다.
type Assembler struct {
	fetcher chunkFetcher
}

// NewAssembler는 인증된 iris.MediaClient를 media 조립 경로에 연결한다.
func NewAssembler(client iris.MediaClient) (*Assembler, error) {
	if client == nil {
		return nil, ErrMediaClientNil
	}

	return &Assembler{fetcher: irisChunkFetcher{client: client}}, nil
}

// BatchBudget는 type=27 메시지 하나의 전체 20 MiB 한도를 공유한다.
type BatchBudget struct {
	mu        sync.Mutex
	identity  batchIdentity
	used      int64
	committed map[int]struct{}
	reserved  map[int]int64
}

type batchIdentity struct {
	MessageID          string
	SourceGenerationID int64
	RawSourceLogID     int64
	SourceLogID        int64
	ChatID             string
	ChatLogID          string
	Type               string
	MediaCount         int
}

type mediaAssemblyState struct {
	data              []byte
	expectedOffset    int64
	declaredTotal     int64
	declaredMIME      string
	declaredSHA       string
	finishReservation func(bool)
}

// NewBatchBudget는 type=27 ref와 동일한 메시지에만 사용할 aggregate budget을 만든다.
func NewBatchBudget(ref MediaRef) (*BatchBudget, error) {
	if err := ref.Validate(); err != nil {
		return nil, fmt.Errorf("validate batch budget media ref: %w", err)
	}

	if ref.Type != MessageTypeMultiImage {
		return nil, fmt.Errorf("%w: batch budget requires type 27", ErrMediaBudgetMismatch)
	}

	return &BatchBudget{
		identity:  identityFor(ref),
		committed: make(map[int]struct{}, ref.MediaCount),
		reserved:  make(map[int]int64, ref.MediaCount),
	}, nil
}

func identityFor(ref MediaRef) batchIdentity {
	return batchIdentity{
		MessageID:          strings.TrimSpace(ref.MessageID),
		SourceGenerationID: ref.SourceGenerationID,
		RawSourceLogID:     ref.RawSourceLogID,
		SourceLogID:        ref.SourceLogID,
		ChatID:             ref.ChatID,
		ChatLogID:          ref.ChatLogID,
		Type:               ref.Type,
		MediaCount:         ref.MediaCount,
	}
}

func (budget *BatchBudget) reserve(ref MediaRef, total int64) (func(bool), error) {
	if budget == nil {
		return nil, ErrMediaBudgetNil
	}

	budget.mu.Lock()
	defer budget.mu.Unlock()

	if budget.identity != identityFor(ref) {
		return nil, ErrMediaBudgetMismatch
	}

	if _, ok := budget.committed[ref.MediaIndex]; ok {
		return nil, ErrMediaAlreadyConsumed
	}

	if _, ok := budget.reserved[ref.MediaIndex]; ok {
		return nil, ErrMediaAlreadyConsumed
	}

	if total <= 0 || total > MaxImageBytes-budget.used {
		return nil, ErrMediaTooLarge
	}

	budget.used += total

	budget.reserved[ref.MediaIndex] = total

	return func(commit bool) {
		budget.finish(ref.MediaIndex, commit)
	}, nil
}

func (budget *BatchBudget) finish(index int, commit bool) {
	budget.mu.Lock()
	defer budget.mu.Unlock()

	total, ok := budget.reserved[index]
	if !ok {
		return
	}

	delete(budget.reserved, index)

	if commit {
		budget.committed[index] = struct{}{}
		return
	}

	budget.used -= total
}

// Assemble은 media ref를 순차 chunk로 읽고 검증하며 type=27에는 공유 budget을 요구한다.
func (assembler *Assembler) Assemble(
	ctx context.Context,
	ref MediaRef,
	budget *BatchBudget,
) (media Media, err error) {
	media, err = assembler.assemble(ctx, ref, budget, 0)
	if err != nil {
		return Media{}, fmt.Errorf("assemble media: %w", err)
	}

	return media, nil
}

// AssembleWithByteLimit은 caller가 지정한 양수 byte limit을 media type 상한과 함께 적용한다.
func (assembler *Assembler) AssembleWithByteLimit(
	ctx context.Context,
	ref MediaRef,
	budget *BatchBudget,
	maxBytes int,
) (media Media, err error) {
	media, err = assembler.assemble(ctx, ref, budget, maxBytes)
	if err != nil {
		return Media{}, fmt.Errorf("assemble media with byte limit: %w", err)
	}

	return media, nil
}

func (assembler *Assembler) assemble(
	ctx context.Context,
	ref MediaRef,
	budget *BatchBudget,
	maxBytes int,
) (Media, error) {
	if assembler == nil || assembler.fetcher == nil {
		return Media{}, ErrMediaClientNil
	}

	if ctx == nil {
		return Media{}, ErrMediaContextNil
	}

	if err := ref.Validate(); err != nil {
		return Media{}, fmt.Errorf("validate media ref: %w", err)
	}

	if ref.Type == MessageTypeMultiImage && budget == nil {
		return Media{}, ErrMediaBudgetNil
	}

	requestContext, cancel := context.WithTimeout(ctx, BrokerTimeout)
	defer cancel()

	maxTotal, image := mediaLimits(ref.Type)
	if maxBytes > 0 && int64(maxBytes) < maxTotal {
		maxTotal = int64(maxBytes)
	}

	state := mediaAssemblyState{data: make([]byte, 0, MaxChunkBytes)}
	reservationCommitted := false

	defer func() {
		if state.finishReservation != nil {
			state.finishReservation(reservationCommitted)
		}
	}()

	if err := assembler.readChunks(requestContext, ref, budget, maxTotal, image, &state); err != nil {
		return Media{}, fmt.Errorf("read media chunks: %w", err)
	}

	assembled, err := state.finalize(image)
	if err != nil {
		return Media{}, fmt.Errorf("finalize assembled media: %w", err)
	}

	reservationCommitted = true

	return assembled, nil
}

func (assembler *Assembler) readChunks(
	requestContext context.Context,
	ref MediaRef,
	budget *BatchBudget,
	maxTotal int64,
	image bool,
	state *mediaAssemblyState,
) error {
	for {
		if contextErr := requestContext.Err(); contextErr != nil {
			return fmt.Errorf("wait for media chunk: %w", contextErr)
		}

		request := ref.chunkRequest(state.expectedOffset)

		response, fetchErr := assembler.fetcher.FetchChunk(requestContext, request)
		if fetchErr != nil {
			return fmt.Errorf("fetch media chunk at offset %d: %w", state.expectedOffset, fetchErr)
		}

		decoded, metadata, validationErr := validateChunkResponse(response, ref, request, maxTotal, image)
		if validationErr != nil {
			return fmt.Errorf("validate media chunk at offset %d: %w", state.expectedOffset, validationErr)
		}

		if metadataErr := state.observeMetadata(ref, budget, metadata); metadataErr != nil {
			return fmt.Errorf("observe media chunk metadata: %w", metadataErr)
		}

		if len(decoded) > request.Length || state.expectedOffset > state.declaredTotal-int64(len(decoded)) {
			return ErrMediaIncomplete
		}

		state.data = append(state.data, decoded...)

		state.expectedOffset += int64(len(decoded))

		if metadata.EOF {
			if state.expectedOffset != state.declaredTotal {
				return ErrMediaIncomplete
			}

			return nil
		}

		if state.expectedOffset >= state.declaredTotal {
			return ErrMediaIncomplete
		}
	}
}

func (state *mediaAssemblyState) finalize(image bool) (Media, error) {
	digest := sha256.Sum256(state.data)
	actualSHA := hex.EncodeToString(digest[:])

	if actualSHA != state.declaredSHA {
		return Media{}, ErrMediaIntegrity
	}

	if image && !validImageMagic(state.declaredMIME, state.data) {
		return Media{}, ErrMediaFormat
	}

	return Media{
		Data:      state.data,
		MIMEType:  state.declaredMIME,
		SHA256Hex: actualSHA,
		Total:     state.declaredTotal,
	}, nil
}

func (state *mediaAssemblyState) observeMetadata(
	ref MediaRef,
	budget *BatchBudget,
	metadata normalizedChunkResponse,
) error {
	if state.declaredTotal == 0 {
		if err := state.initializeMetadata(ref, budget, metadata); err != nil {
			return fmt.Errorf("initialize media chunk metadata: %w", err)
		}

		return nil
	}

	if metadata.TotalLength != state.declaredTotal || metadata.MIMEType != state.declaredMIME ||
		metadata.SHA256 != state.declaredSHA {
		return ErrMediaMetadata
	}

	return nil
}

func (state *mediaAssemblyState) initializeMetadata(
	ref MediaRef,
	budget *BatchBudget,
	metadata normalizedChunkResponse,
) error {
	state.declaredTotal = metadata.TotalLength
	state.declaredMIME = metadata.MIMEType
	state.declaredSHA = metadata.SHA256

	if ref.Type == MessageTypeMultiImage {
		finish, err := budget.reserve(ref, state.declaredTotal)
		if err != nil {
			return fmt.Errorf("reserve media batch bytes: %w", err)
		}

		state.finishReservation = finish
	}

	state.data = make([]byte, 0, minInt64(state.declaredTotal, MaxChunkBytes))

	return nil
}
