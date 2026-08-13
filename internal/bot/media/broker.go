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

	iris "github.com/park285/iris-client-go/iris"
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
		return ChunkResponse{}, err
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

// NewBatchBudget는 type=27 ref와 동일한 메시지에만 사용할 aggregate budget을 만든다.
func NewBatchBudget(ref MediaRef) (*BatchBudget, error) {
	if err := ref.Validate(); err != nil {
		return nil, err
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
	return assembler.assemble(ctx, ref, budget, 0)
}

// AssembleWithByteLimit은 caller가 지정한 양수 byte limit을 media type 상한과 함께 적용한다.
func (assembler *Assembler) AssembleWithByteLimit(
	ctx context.Context,
	ref MediaRef,
	budget *BatchBudget,
	maxBytes int,
) (media Media, err error) {
	return assembler.assemble(ctx, ref, budget, maxBytes)
}

func (assembler *Assembler) assemble(
	ctx context.Context,
	ref MediaRef,
	budget *BatchBudget,
	maxBytes int,
) (media Media, err error) {
	if assembler == nil || assembler.fetcher == nil {
		return Media{}, ErrMediaClientNil
	}

	if ctx == nil {
		return Media{}, ErrMediaContextNil
	}

	if err := ref.Validate(); err != nil {
		return Media{}, err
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

	data := make([]byte, 0, MaxChunkBytes)
	expectedOffset := int64(0)
	declaredTotal := int64(0)
	declaredMIME := ""
	declaredSHA := ""

	var finishReservation func(bool)

	reservationCommitted := false

	defer func() {
		if finishReservation != nil {
			finishReservation(reservationCommitted)
		}
	}()

	for {
		if err := requestContext.Err(); err != nil {
			return Media{}, err
		}

		request := ref.chunkRequest(expectedOffset)

		response, err := assembler.fetcher.FetchChunk(requestContext, request)
		if err != nil {
			return Media{}, err
		}

		decoded, metadata, err := validateChunkResponse(response, ref, request, maxTotal, image)
		if err != nil {
			return Media{}, err
		}

		if declaredTotal == 0 {
			declaredTotal = metadata.TotalLength
			declaredMIME = metadata.MIMEType
			declaredSHA = metadata.SHA256

			if ref.Type == MessageTypeMultiImage {
				finishReservation, err = budget.reserve(ref, declaredTotal)
				if err != nil {
					return Media{}, err
				}
			}

			data = make([]byte, 0, minInt64(declaredTotal, MaxChunkBytes))
		} else if metadata.TotalLength != declaredTotal || metadata.MIMEType != declaredMIME || metadata.SHA256 != declaredSHA {
			return Media{}, ErrMediaMetadata
		}

		if len(decoded) > request.Length || expectedOffset > declaredTotal-int64(len(decoded)) {
			return Media{}, ErrMediaIncomplete
		}

		data = append(data, decoded...)

		expectedOffset += int64(len(decoded))

		if metadata.EOF {
			if expectedOffset != declaredTotal {
				return Media{}, ErrMediaIncomplete
			}

			break
		}

		if expectedOffset >= declaredTotal {
			return Media{}, ErrMediaIncomplete
		}
	}

	digest := sha256.Sum256(data)
	actualSHA := hex.EncodeToString(digest[:])

	if actualSHA != declaredSHA {
		return Media{}, ErrMediaIntegrity
	}

	if image && !validImageMagic(declaredMIME, data) {
		return Media{}, ErrMediaFormat
	}

	reservationCommitted = true

	return Media{
		Data:      data,
		MIMEType:  declaredMIME,
		SHA256Hex: actualSHA,
		Total:     declaredTotal,
	}, nil
}
