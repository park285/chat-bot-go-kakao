package cliproxy

import (
	"bufio"
	"bytes"
	"context"
	"encoding/base64"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net"
	"net/http"
	"strings"
	"sync"
	"time"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/option"
	"github.com/openai/openai-go/v3/responses"
	"github.com/openai/openai-go/v3/shared"

	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

type FirstTokenFunc func()

const fixedCompletionTemperature = 1.0

type Message struct {
	Role    string `json:"role"`
	Content string `json:"content"`
}

type ResponseFormat struct {
	Name   string
	Schema map[string]any
	Strict bool
}

type CompletionRequest struct {
	Messages        []Message
	CacheKey        string
	AllowWebSearch  bool
	ReasoningEffort string
	Model           string
	Temperature     *float64
	ResponseFormat  *ResponseFormat
}

type TokenUsage struct {
	InputTokens     int
	OutputTokens    int
	TotalTokens     int
	CachedInput     int
	ReasoningOutput int
}

type CompletionResult struct {
	Text  string
	Usage TokenUsage
	Model string
}

type ImageGenerationRequest struct {
	Prompt        string
	Instructions  string
	Model         string
	Size          string
	Quality       string
	Action        string
	OutputFormat  string
	InputImages   []ImageGenerationInputImage
	InputFidelity string
}

type ImageGenerationInputImage struct {
	Data     []byte
	MIMEType string
	URL      string
	FileID   string
	Detail   string
}

type ImageGenerationResult struct {
	Text      string
	ImageData []byte
	MIMEType  string
	Model     string
}

type ImageCompletionRequest struct {
	Messages  []Message
	ImageData []byte
	MIMEType  string
}

var ErrNoGeneratedImage = errors.New("cliproxy image generation returned no image")

type provider string

const (
	providerOpenAIResponses         provider = "openai_responses"
	providerGoogleChatCompletions   provider = "google_chat_completions"
	providerMoonshotChatCompletions provider = "moonshot_chat_completions"
)

type Client struct {
	openai          *openai.Client
	streamOpenai    *openai.Client // 스트리밍 전용 클라이언트
	streamHTTP      *http.Client
	baseURL         string
	apiKey          string
	defaultModel    string
	reasoningEffort shared.ReasoningEffort
	temperature     float64
	breaker         *responseBreaker
	logger          *slog.Logger
	provider        provider
}

type ClientOptions struct {
	Logger                *slog.Logger
	Timeout               time.Duration
	DialTimeout           time.Duration
	ResponseHeaderTimeout time.Duration
	IdleConnTimeout       time.Duration
	MaxIdleConns          int
	MaxIdleConnsPerHost   int
	DisableRequestTimeout bool
	BreakerEnabled        bool
	BreakerInterval       time.Duration
	BreakerOpenTimeout    time.Duration
	BreakerFailureCount   uint32
	BreakerHalfOpenMax    uint32
	Provider              string
}

func NewClient(baseURL, apiKey, defaultModel, reasoningEffort string, _ float64, opt *ClientOptions) *Client {
	normalizedOpt := withDefaultClientOptions(opt)
	normalizedOptPtr := &normalizedOpt
	transport := newTransport(normalizedOptPtr)
	resolvedProvider := resolveProvider(normalizedOpt.Provider, baseURL)
	normalizedBaseURL := normalizeBaseURLForProvider(resolvedProvider, baseURL)

	commonOpts := []option.RequestOption{
		option.WithBaseURL(normalizedBaseURL),
		option.WithAPIKey(strings.TrimSpace(apiKey)),
	}

	if resolvedProvider == providerGoogleChatCompletions {
		commonOpts = append(commonOpts, option.WithHeader("x-goog-api-client", "chat-bot-go-kakao-openai/1.0"))
	}

	// non-streaming 클라이언트: http.Client.Timeout 적용
	client := openai.NewClient(append(commonOpts, option.WithHTTPClient(&http.Client{
		Timeout:   normalizedOpt.Timeout,
		Transport: transport,
	}))...)

	// 스트리밍 전용 클라이언트: http.Client.Timeout 비활성 (context deadline만 사용)
	streamClient := openai.NewClient(append(commonOpts, option.WithHTTPClient(&http.Client{
		Timeout:   0,
		Transport: transport,
	}))...)
	streamHTTP := &http.Client{
		Timeout:   0,
		Transport: transport,
	}

	return &Client{
		openai:          &client,
		streamOpenai:    &streamClient,
		streamHTTP:      streamHTTP,
		baseURL:         normalizedBaseURL,
		apiKey:          strings.TrimSpace(apiKey),
		defaultModel:    strings.TrimSpace(defaultModel),
		reasoningEffort: shared.ReasoningEffort(strings.TrimSpace(reasoningEffort)),
		temperature:     fixedCompletionTemperature,
		breaker:         newResponseBreaker("cliproxy."+string(resolvedProvider), normalizedOptPtr),
		logger:          normalizedOpt.Logger,
		provider:        resolvedProvider,
	}
}

func withDefaultClientOptions(opt *ClientOptions) ClientOptions {
	normalizedOpt := ClientOptions{}

	if opt != nil {
		normalizedOpt = *opt
	}

	if normalizedOpt.DisableRequestTimeout {
		normalizedOpt.Timeout = 0
	} else {
		normalizedOpt.Timeout = defaults.PositiveDuration(normalizedOpt.Timeout, time.Minute)
	}

	normalizedOpt.DialTimeout = defaults.PositiveDuration(normalizedOpt.DialTimeout, 3*time.Second)
	normalizedOpt.ResponseHeaderTimeout = defaults.PositiveDuration(normalizedOpt.ResponseHeaderTimeout, 5*time.Second)
	normalizedOpt.IdleConnTimeout = defaults.PositiveDuration(normalizedOpt.IdleConnTimeout, 90*time.Second)
	normalizedOpt.MaxIdleConns = defaults.PositiveInt(normalizedOpt.MaxIdleConns, 20)
	normalizedOpt.MaxIdleConnsPerHost = defaults.PositiveInt(normalizedOpt.MaxIdleConnsPerHost, 20)
	normalizedOpt.BreakerInterval = defaults.PositiveDuration(normalizedOpt.BreakerInterval, time.Minute)
	normalizedOpt.BreakerOpenTimeout = defaults.PositiveDuration(normalizedOpt.BreakerOpenTimeout, 30*time.Second)
	normalizedOpt.BreakerFailureCount = defaultPositiveUint32(normalizedOpt.BreakerFailureCount, 5)
	normalizedOpt.BreakerHalfOpenMax = defaultPositiveUint32(normalizedOpt.BreakerHalfOpenMax, 1)

	return normalizedOpt
}

func defaultPositiveUint32(value, fallback uint32) uint32 {
	if value > 0 {
		return value
	}

	return fallback
}

var errResponseBreakerOpen = errors.New("cliproxy response breaker open")

type responseBreakerState string

const (
	responseBreakerStateClosed   responseBreakerState = "closed"
	responseBreakerStateOpen     responseBreakerState = "open"
	responseBreakerStateHalfOpen responseBreakerState = "half_open"
)

type responseBreaker struct {
	mu                  sync.Mutex
	name                string
	logger              *slog.Logger
	interval            time.Duration
	openTimeout         time.Duration
	failureThreshold    uint32
	halfOpenMaxRequests uint32
	state               responseBreakerState
	consecutiveFailures uint32
	halfOpenRequests    uint32
	openedAt            time.Time
	lastResetAt         time.Time
}

func newResponseBreaker(name string, opt *ClientOptions) *responseBreaker {
	normalizedOpt := withDefaultClientOptions(opt)

	if !normalizedOpt.BreakerEnabled {
		return nil
	}

	return &responseBreaker{
		name:                name,
		logger:              normalizedOpt.Logger,
		interval:            normalizedOpt.BreakerInterval,
		openTimeout:         normalizedOpt.BreakerOpenTimeout,
		failureThreshold:    normalizedOpt.BreakerFailureCount,
		halfOpenMaxRequests: normalizedOpt.BreakerHalfOpenMax,
		state:               responseBreakerStateClosed,
		lastResetAt:         time.Now().UTC(),
	}
}

func newTransport(opt *ClientOptions) *http.Transport {
	normalizedOpt := withDefaultClientOptions(opt)

	return &http.Transport{
		MaxIdleConns:          normalizedOpt.MaxIdleConns,
		MaxIdleConnsPerHost:   normalizedOpt.MaxIdleConnsPerHost,
		IdleConnTimeout:       normalizedOpt.IdleConnTimeout,
		ResponseHeaderTimeout: normalizedOpt.ResponseHeaderTimeout,
		DialContext: (&net.Dialer{
			Timeout:   normalizedOpt.DialTimeout,
			KeepAlive: 30 * time.Second,
		}).DialContext,
		TLSHandshakeTimeout: 5 * time.Second,
	}
}

func (c *Client) Complete(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
	if c != nil && c.usesChatCompletions() {
		output, err := c.completeChatCompletions(ctx, req)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("complete chat completions: %w", err)
		}

		return output, nil
	}

	resolvedModel := c.resolvedModel(req)
	params := c.buildResponseParams(req)

	if c.breaker == nil {
		response, err := c.openai.Responses.New(ctx, params)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
		}

		return completionResultFromResponse(response, resolvedModel), nil
	}

	output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
		response, err := c.openai.Responses.New(ctx, params)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
		}

		return completionResultFromResponse(response, resolvedModel), nil
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute completion breaker: %w", err)
	}

	return output, nil
}

func (c *Client) GenerateImage(ctx context.Context, req *ImageGenerationRequest) (*ImageGenerationResult, error) {
	if c == nil {
		return nil, errors.New("cliproxy client is nil")
	}

	if c.provider != providerOpenAIResponses {
		return nil, errors.New("cliproxy image generation requires responses provider")
	}

	if err := validateImageGenerationRequest(req); err != nil {
		return nil, fmt.Errorf("validate image generation request: %w", err)
	}

	payload, err := c.buildImageGenerationRequestBody(req)
	if err != nil {
		return nil, fmt.Errorf("build image generation request body: %w", err)
	}

	model := c.resolvedImageGenerationModel(req)
	outputFormat := defaultImageGenerationOutputFormat(req.OutputFormat)

	if c.breaker == nil {
		result, streamErr := c.runImageGenerationStream(ctx, payload, model, outputFormat)
		if streamErr != nil {
			return nil, fmt.Errorf("create image generation response: %w", streamErr)
		}

		return result, nil
	}

	result, err := executeWithBreaker(c.breaker, func() (*ImageGenerationResult, error) {
		return c.runImageGenerationStream(ctx, payload, model, outputFormat)
	})
	if err != nil {
		return nil, fmt.Errorf("execute image generation breaker: %w", err)
	}

	return result, nil
}

func validateImageGenerationRequest(req *ImageGenerationRequest) error {
	if req == nil {
		return errors.New("image generation request is nil")
	}

	if strings.TrimSpace(req.Prompt) == "" {
		return errors.New("image generation prompt is empty")
	}

	return nil
}

func (c *Client) resolvedImageGenerationModel(req *ImageGenerationRequest) string {
	model := strings.TrimSpace(c.defaultModel)
	if override := strings.TrimSpace(req.Model); override != "" {
		model = override
	}

	return model
}

func (c *Client) buildImageGenerationRequestBody(req *ImageGenerationRequest) ([]byte, error) {
	content := []map[string]any{
		{
			"type": "input_text",
			"text": strings.TrimSpace(req.Prompt),
		},
	}

	for _, inputImage := range req.InputImages {
		item, ok := imageGenerationInputImageContent(&inputImage)
		if ok {
			content = append(content, item)
		}
	}

	tool := map[string]any{
		"type":          "image_generation",
		"action":        defaultImageGenerationAction(req.Action),
		"output_format": defaultImageGenerationOutputFormat(req.OutputFormat),
		"quality":       defaultImageGenerationQuality(req.Quality),
		"size":          defaultImageGenerationSize(req.Size),
	}
	if inputFidelity := strings.TrimSpace(req.InputFidelity); inputFidelity != "" {
		tool["input_fidelity"] = inputFidelity
	}

	payload := map[string]any{
		"model":               c.resolvedImageGenerationModel(req),
		"store":               false,
		"stream":              true,
		"parallel_tool_calls": true,
		"input": []map[string]any{
			{
				"role":    "user",
				"content": content,
			},
		},
		"tools": []map[string]any{tool},
		"tool_choice": map[string]any{
			"type": "image_generation",
		},
	}

	if instructions := strings.TrimSpace(req.Instructions); instructions != "" {
		payload["instructions"] = instructions
	}

	raw, err := jsonx.Marshal(payload)
	if err != nil {
		return nil, fmt.Errorf("marshal image generation payload: %w", err)
	}

	return raw, nil
}

func imageGenerationInputImageContent(input *ImageGenerationInputImage) (map[string]any, bool) {
	if input == nil {
		return nil, false
	}

	item := map[string]any{
		"type": "input_image",
	}

	if detail := strings.TrimSpace(input.Detail); detail != "" {
		item["detail"] = detail
	}

	if fileID := strings.TrimSpace(input.FileID); fileID != "" {
		item["file_id"] = fileID

		return item, true
	}

	if imageURL := strings.TrimSpace(input.URL); imageURL != "" {
		item["image_url"] = imageURL

		return item, true
	}

	if len(input.Data) == 0 {
		return nil, false
	}

	mimeType := strings.TrimSpace(input.MIMEType)
	if mimeType == "" {
		mimeType = http.DetectContentType(input.Data)
	}

	item["image_url"] = "data:" + mimeType + ";base64," + base64.StdEncoding.EncodeToString(input.Data)

	return item, true
}

type imageGenerationStreamState struct {
	text      strings.Builder
	imageData []byte
	mimeType  string
	model     string
}

func (c *Client) runImageGenerationStream(ctx context.Context, payload []byte, requestedModel, outputFormat string) (*ImageGenerationResult, error) {
	if c == nil || c.streamHTTP == nil {
		return nil, errors.New("image generation streaming http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+"/responses", bytes.NewReader(payload))
	if err != nil {
		return nil, fmt.Errorf("build image generation streaming request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Content-Type", "application/json")

	resp, err := c.streamHTTP.Do(req)
	if err != nil {
		return nil, fmt.Errorf("do image generation streaming request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("cliproxy_image_generation_stream_body_close_failed", slog.Any("error", closeErr))
		}
	}()

	if resp.StatusCode != http.StatusOK {
		body, readErr := io.ReadAll(io.LimitReader(resp.Body, 4096))
		if readErr != nil {
			return nil, fmt.Errorf("read image generation error body: %w", readErr)
		}

		return nil, fmt.Errorf("image generation streaming status %d: %s", resp.StatusCode, strings.TrimSpace(string(body)))
	}

	state, err := c.consumeImageGenerationSSEStream(resp.Body, requestedModel, outputFormat)
	if err != nil {
		return nil, fmt.Errorf("consume image generation sse stream: %w", err)
	}

	if len(state.imageData) == 0 {
		return nil, ErrNoGeneratedImage
	}

	return &ImageGenerationResult{
		Text:      strings.TrimSpace(state.text.String()),
		ImageData: append([]byte(nil), state.imageData...),
		MIMEType:  state.mimeType,
		Model:     strings.TrimSpace(state.model),
	}, nil
}

func (c *Client) consumeImageGenerationSSEStream(body io.Reader, requestedModel, outputFormat string) (*imageGenerationStreamState, error) {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), 10*1024*1024)

	state := &imageGenerationStreamState{model: strings.TrimSpace(requestedModel)}

	var (
		eventType string
		dataLines []string
	)

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := processImageGenerationSSEEvent(state, eventType, dataLines, outputFormat); err != nil {
				return nil, fmt.Errorf("process image generation sse event: %w", err)
			}

			eventType = ""
			dataLines = nil

			continue
		}

		if value, ok := strings.CutPrefix(line, "event:"); ok {
			eventType = strings.TrimSpace(value)

			continue
		}

		if value, ok := strings.CutPrefix(line, "data:"); ok {
			dataLines = append(dataLines, strings.TrimSpace(value))
		}
	}

	if err := scanner.Err(); err != nil {
		return nil, fmt.Errorf("scan image generation streaming response: %w", err)
	}

	if err := processImageGenerationSSEEvent(state, eventType, dataLines, outputFormat); err != nil {
		return nil, fmt.Errorf("process trailing image generation sse event: %w", err)
	}

	return state, nil
}

type imageGenerationTextDeltaEvent struct {
	Type  string `json:"type"`
	Delta string `json:"delta"`
}

type imageGenerationOutputItemDoneEvent struct {
	Type string                            `json:"type"`
	Item responses.ResponseOutputItemUnion `json:"item"`
}

type imageGenerationCompletedEvent struct {
	Type     string             `json:"type"`
	Response responses.Response `json:"response"`
}

type imageGenerationPartialImageEvent struct {
	Type            string `json:"type"`
	PartialImageB64 string `json:"partial_image_b64"`
}

type imageGenerationEventEnvelope struct {
	Type string `json:"type"`
}

func processImageGenerationSSEEvent(state *imageGenerationStreamState, eventType string, dataLines []string, outputFormat string) error {
	if len(dataLines) == 0 {
		return nil
	}

	payload := strings.Join(dataLines, "\n")
	if payload == "[DONE]" {
		return nil
	}

	effectiveType := strings.TrimSpace(eventType)
	if effectiveType == "" {
		var envelope imageGenerationEventEnvelope
		if err := jsonx.Unmarshal([]byte(payload), &envelope); err != nil {
			return fmt.Errorf("decode image generation event envelope: %w", err)
		}

		effectiveType = strings.TrimSpace(envelope.Type)
	}

	if err := processKnownImageGenerationSSEEvent(state, effectiveType, payload, outputFormat); err != nil {
		return fmt.Errorf("process known image generation sse event: %w", err)
	}

	return nil
}

func processKnownImageGenerationSSEEvent(state *imageGenerationStreamState, eventType, payload, outputFormat string) error {
	switch eventType {
	case "response.output_text.delta":
		if err := processImageGenerationTextDelta(state, payload); err != nil {
			return fmt.Errorf("process image generation text delta: %w", err)
		}

		return nil
	case "response.output_item.done":
		if err := processImageGenerationOutputItemDone(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation output item done: %w", err)
		}

		return nil
	case "response.completed":
		if err := processImageGenerationCompleted(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation completed: %w", err)
		}

		return nil
	case "response.image_generation_call.partial_image":
		if err := processImageGenerationPartialImage(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation partial image: %w", err)
		}

		return nil
	default:
		return nil
	}
}

func processImageGenerationTextDelta(state *imageGenerationStreamState, payload string) error {
	var event imageGenerationTextDeltaEvent
	if err := jsonx.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation text delta: %w", err)
	}

	state.text.WriteString(event.Delta)

	return nil
}

func processImageGenerationOutputItemDone(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationOutputItemDoneEvent
	if err := jsonx.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation output item done: %w", err)
	}

	if err := consumeImageGenerationOutputItem(state, &event.Item, outputFormat); err != nil {
		return fmt.Errorf("consume image generation output item: %w", err)
	}

	return nil
}

func processImageGenerationCompleted(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationCompletedEvent
	if err := jsonx.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation completed event: %w", err)
	}

	if err := consumeCompletedImageGenerationResponse(state, &event.Response, outputFormat); err != nil {
		return fmt.Errorf("consume completed image generation response: %w", err)
	}

	return nil
}

func processImageGenerationPartialImage(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationPartialImageEvent
	if err := jsonx.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation partial image event: %w", err)
	}

	if strings.TrimSpace(event.PartialImageB64) == "" {
		return nil
	}

	imageData, err := base64.StdEncoding.DecodeString(event.PartialImageB64)
	if err != nil {
		return fmt.Errorf("decode image generation partial image: %w", err)
	}

	state.imageData = imageData
	state.mimeType = imageGenerationMIMEType(outputFormat)

	return nil
}

func consumeCompletedImageGenerationResponse(state *imageGenerationStreamState, response *responses.Response, outputFormat string) error {
	if model := strings.TrimSpace(response.Model); model != "" {
		state.model = model
	}

	if state.text.Len() == 0 {
		state.text.WriteString(extractCompletionText(response))
	}

	if len(state.imageData) > 0 {
		return nil
	}

	imageData, mimeType, err := extractGeneratedImage(response, outputFormat)
	if err != nil {
		if errors.Is(err, ErrNoGeneratedImage) {
			return nil
		}

		return fmt.Errorf("extract generated image from completed response: %w", err)
	}

	state.imageData = imageData
	state.mimeType = mimeType

	return nil
}

func consumeImageGenerationOutputItem(state *imageGenerationStreamState, item *responses.ResponseOutputItemUnion, outputFormat string) error {
	switch item.Type {
	case "image_generation_call":
		imageData, mimeType, err := extractGeneratedImageFromOutputItem(item, outputFormat)
		if err != nil {
			return fmt.Errorf("extract generated image from output item: %w", err)
		}

		state.imageData = imageData
		state.mimeType = mimeType
	case "message":
		if state.text.Len() == 0 {
			state.text.WriteString(extractMessageText(item.Content))
		}
	}

	return nil
}

//nolint:gocritic // 바이트와 MIME 타입을 분리 반환하면 호출부가 더 명확하다.
func extractGeneratedImageFromOutputItem(item *responses.ResponseOutputItemUnion, outputFormat string) ([]byte, string, error) {
	imageCall := item.AsImageGenerationCall()
	if strings.TrimSpace(imageCall.Result) == "" {
		return nil, "", ErrNoGeneratedImage
	}

	imageData, err := base64.StdEncoding.DecodeString(imageCall.Result)
	if err != nil {
		return nil, "", fmt.Errorf("decode generated image: %w", err)
	}

	return imageData, imageGenerationMIMEType(outputFormat), nil
}

func (c *Client) resolvedModel(req *CompletionRequest) string {
	if req == nil {
		return strings.TrimSpace(c.defaultModel)
	}

	if override := strings.TrimSpace(req.Model); override != "" {
		return override
	}

	return strings.TrimSpace(c.defaultModel)
}

//nolint:gocritic // 바이트와 MIME 타입은 call site에서 명시적으로 받는 편이 더 읽기 쉽다.
func extractGeneratedImage(response *responses.Response, outputFormat string) ([]byte, string, error) {
	if response == nil {
		return nil, "", ErrNoGeneratedImage
	}

	for i := range response.Output {
		item := response.Output[i]
		if item.Type != "image_generation_call" {
			continue
		}

		imageCall := item.AsImageGenerationCall()
		if strings.TrimSpace(imageCall.Result) == "" {
			continue
		}

		imageData, err := base64.StdEncoding.DecodeString(imageCall.Result)
		if err != nil {
			return nil, "", fmt.Errorf("decode generated image: %w", err)
		}

		return imageData, imageGenerationMIMEType(outputFormat), nil
	}

	return nil, "", ErrNoGeneratedImage
}

func defaultImageGenerationSize(size string) string {
	if trimmed := strings.TrimSpace(size); trimmed != "" {
		return trimmed
	}

	return "1024x1024"
}

func defaultImageGenerationQuality(quality string) string {
	if trimmed := strings.TrimSpace(quality); trimmed != "" {
		return trimmed
	}

	return "high"
}

func defaultImageGenerationAction(action string) string {
	if trimmed := strings.TrimSpace(action); trimmed != "" {
		return trimmed
	}

	return "generate"
}

func defaultImageGenerationOutputFormat(outputFormat string) string {
	if trimmed := strings.TrimSpace(outputFormat); trimmed != "" {
		return trimmed
	}

	return "png"
}

func imageGenerationMIMEType(outputFormat string) string {
	switch strings.ToLower(strings.TrimSpace(outputFormat)) {
	case "jpeg", "jpg":
		return "image/jpeg"
	case "webp":
		return "image/webp"
	default:
		return "image/png"
	}
}

func (c *Client) buildResponseParams(req *CompletionRequest) responses.ResponseNewParams {
	model := c.defaultModel

	if override := strings.TrimSpace(req.Model); override != "" {
		model = override
	}

	temperature := c.resolvedTemperature(model, req)

	params := responses.ResponseNewParams{
		Model:       model,
		Input:       responses.ResponseNewParamsInputUnion{OfInputItemList: convertMessages(req.Messages)},
		Temperature: openai.Float(temperature),
	}

	if req.AllowWebSearch {
		params.ToolChoice = responses.ResponseNewParamsToolChoiceUnion{OfToolChoiceMode: openai.Opt(responses.ToolChoiceOptionsAuto)}
		params.Tools = []responses.ToolUnionParam{{
			OfWebSearch: &responses.WebSearchToolParam{
				Type: responses.WebSearchToolTypeWebSearch,
			},
		}}
	}

	if req.ResponseFormat != nil {
		params.Text = responses.ResponseTextConfigParam{
			Format: responses.ResponseFormatTextConfigUnionParam{
				OfJSONSchema: &responses.ResponseFormatTextJSONSchemaConfigParam{
					Name:   strings.TrimSpace(req.ResponseFormat.Name),
					Schema: req.ResponseFormat.Schema,
					Strict: openai.Bool(req.ResponseFormat.Strict),
				},
			},
		}
	}

	// 요청별 오버라이드가 있으면 클라이언트 기본값 대신 사용한다.
	effort := c.reasoningEffort

	if override := shared.ReasoningEffort(strings.TrimSpace(req.ReasoningEffort)); override != "" {
		effort = override
	}

	if effort != "" {
		params.Reasoning = shared.ReasoningParam{Effort: effort}
	}

	if cacheKey := strings.TrimSpace(req.CacheKey); cacheKey != "" {
		params.PromptCacheKey = openai.String(cacheKey)
	}

	return params
}

func (c *Client) CompleteStream(ctx context.Context, req *CompletionRequest, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	if c != nil && c.usesChatCompletions() {
		output, err := c.completeStreamChatCompletions(ctx, req, onFirstToken)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("complete chat completions stream: %w", err)
		}

		return output, nil
	}

	resolvedModel := c.resolvedModel(req)

	payload, err := c.buildStreamRequestBody(req)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("build streaming request body: %w", err)
	}

	if c.breaker == nil {
		output, streamErr := c.runStream(ctx, payload, resolvedModel, onFirstToken)
		if streamErr != nil {
			return CompletionResult{}, fmt.Errorf("streaming completion: %w", streamErr)
		}

		return output, nil
	}

	output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
		return c.runStream(ctx, payload, resolvedModel, onFirstToken)
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute streaming breaker: %w", err)
	}

	return output, nil
}

func (c *Client) buildStreamRequestBody(req *CompletionRequest) ([]byte, error) {
	if c == nil {
		return nil, errors.New("cliproxy client is nil")
	}

	model := c.resolvedModel(req)
	temperature := c.resolvedTemperature(model, req)

	payload := map[string]any{
		"model":       model,
		"input":       convertRawMessages(nil),
		"temperature": temperature,
		"stream":      true,
	}

	if req != nil {
		payload["input"] = convertRawMessages(req.Messages)
	}

	c.applyStreamWebSearchPayload(payload, req)
	c.applyStreamResponseFormatPayload(payload, req)
	c.applyStreamReasoningPayload(payload, req)
	c.applyStreamCacheKeyPayload(payload, req)

	raw, err := jsonx.Marshal(payload)
	if err != nil {
		return nil, fmt.Errorf("marshal streaming payload: %w", err)
	}

	return raw, nil
}

func (c *Client) resolvedTemperature(_ string, _ *CompletionRequest) float64 {
	return fixedCompletionTemperature
}

func convertRawMessages(messages []Message) []map[string]any {
	out := make([]map[string]any, 0, len(messages))
	for _, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		out = append(out, map[string]any{
			"role":    strings.ToLower(strings.TrimSpace(message.Role)),
			"content": content,
		})
	}

	return out
}

func (c *Client) applyStreamWebSearchPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil || !req.AllowWebSearch {
		return
	}

	payload["tool_choice"] = "auto"
	payload["tools"] = []map[string]any{{"type": "web_search"}}
}

func (c *Client) applyStreamResponseFormatPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil || req.ResponseFormat == nil {
		return
	}

	payload["text"] = map[string]any{
		"format": map[string]any{
			"type":   "json_schema",
			"name":   strings.TrimSpace(req.ResponseFormat.Name),
			"schema": req.ResponseFormat.Schema,
			"strict": req.ResponseFormat.Strict,
		},
	}
}

func (c *Client) applyStreamReasoningPayload(payload map[string]any, req *CompletionRequest) {
	effort := c.reasoningEffort

	if req != nil {
		if override := shared.ReasoningEffort(strings.TrimSpace(req.ReasoningEffort)); override != "" {
			effort = override
		}
	}

	if effort == "" {
		return
	}

	payload["reasoning"] = map[string]any{"effort": string(effort)}
}

func (c *Client) applyStreamCacheKeyPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil {
		return
	}

	if cacheKey := strings.TrimSpace(req.CacheKey); cacheKey != "" {
		payload["prompt_cache_key"] = cacheKey
	}
}

func (c *Client) runStream(ctx context.Context, payload []byte, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	if c == nil || c.streamHTTP == nil {
		return CompletionResult{}, errors.New("streaming http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+"/responses", bytes.NewReader(payload))
	if err != nil {
		return CompletionResult{}, fmt.Errorf("build streaming request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Content-Type", "application/json")

	resp, err := c.streamHTTP.Do(req)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("do streaming request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("cliproxy_stream_body_close_failed", slog.Any("error", closeErr))
		}
	}()

	if resp.StatusCode != http.StatusOK {
		body, readErr := io.ReadAll(io.LimitReader(resp.Body, 4096))
		if readErr != nil {
			return CompletionResult{}, fmt.Errorf("read streaming error body: %w", readErr)
		}

		return CompletionResult{}, fmt.Errorf("streaming status %d: %s", resp.StatusCode, strings.TrimSpace(string(body)))
	}

	result, err := c.consumeSSEStream(resp.Body, requestedModel, onFirstToken)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("consume sse stream: %w", err)
	}

	return result, nil
}

type responseCompletedEvent struct {
	Type     string `json:"type"`
	Response struct {
		Model string                  `json:"model"`
		Usage responses.ResponseUsage `json:"usage"`
	} `json:"response"`
}

type responseDeltaEvent struct {
	Type  string `json:"type"`
	Delta string `json:"delta"`
}

type sseStreamState struct {
	buf      strings.Builder
	usage    TokenUsage
	model    string
	notified bool
}

func (c *Client) consumeSSEStream(body io.Reader, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), 10*1024*1024)

	state := &sseStreamState{model: strings.TrimSpace(requestedModel)}

	var eventType string

	var dataLines []string

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := c.processSSEEvent(state, eventType, dataLines, onFirstToken); err != nil {
				return CompletionResult{}, fmt.Errorf("process sse event: %w", err)
			}

			eventType = ""
			dataLines = nil

			continue
		}

		if value, ok := strings.CutPrefix(line, "event:"); ok {
			eventType = strings.TrimSpace(value)

			continue
		}

		if value, ok := strings.CutPrefix(line, "data:"); ok {
			dataLines = append(dataLines, strings.TrimSpace(value))
		}
	}

	if err := scanner.Err(); err != nil {
		return CompletionResult{}, fmt.Errorf("scan streaming response: %w", err)
	}

	if err := c.processSSEEvent(state, eventType, dataLines, onFirstToken); err != nil {
		return CompletionResult{}, fmt.Errorf("process trailing sse event: %w", err)
	}

	return CompletionResult{
		Text:  strings.TrimSpace(state.buf.String()),
		Usage: state.usage,
		Model: state.model,
	}, nil
}

func (c *Client) processSSEEvent(state *sseStreamState, eventType string, dataLines []string, onFirstToken FirstTokenFunc) error {
	if len(dataLines) == 0 {
		return nil
	}

	payload := strings.Join(dataLines, "\n")
	if payload == "[DONE]" {
		return nil
	}

	switch eventType {
	case "response.output_text.delta":
		if err := decodeOutputTextDelta(state, payload, onFirstToken); err != nil {
			return fmt.Errorf("output_text.delta event: %w", err)
		}

		return nil
	case "response.completed":
		if err := decodeCompletedEvent(state, payload); err != nil {
			return fmt.Errorf("completed event: %w", err)
		}

		return nil
	default:
		if err := decodeOpaqueStreamEvent(state, eventType, payload); err != nil {
			return fmt.Errorf("opaque event %q: %w", eventType, err)
		}

		return nil
	}
}

func decodeOutputTextDelta(state *sseStreamState, payload string, onFirstToken FirstTokenFunc) error {
	var event responseDeltaEvent
	if err := jsonx.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode output_text.delta: %w", err)
	}

	if !state.notified && onFirstToken != nil {
		onFirstToken()

		state.notified = true
	}

	state.buf.WriteString(event.Delta)

	return nil
}

func decodeCompletedEvent(state *sseStreamState, payload string) error {
	var event responseCompletedEvent
	if err := jsonx.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode response.completed: %w", err)
	}

	state.usage = tokenUsageFromResponse(&event.Response.Usage)
	if completedModel := strings.TrimSpace(event.Response.Model); completedModel != "" {
		state.model = completedModel
	}

	return nil
}

func decodeOpaqueStreamEvent(state *sseStreamState, eventType, payload string) error {
	if state.buf.Len() > 0 {
		return nil
	}

	var envelope map[string]any
	if err := jsonx.Unmarshal([]byte(payload), &envelope); err != nil {
		return fmt.Errorf("decode stream event %q: %w", eventType, err)
	}

	return nil
}

func executeWithBreaker[T any](b *responseBreaker, fn func() (T, error)) (T, error) {
	var zero T

	if b == nil {
		output, err := fn()
		if err != nil {
			return zero, fmt.Errorf("response breaker execute: %w", err)
		}

		return output, nil
	}

	if err := b.beforeExecute(); err != nil {
		return zero, fmt.Errorf("response breaker before execute: %w", err)
	}

	output, err := fn()
	b.afterExecute(err)

	if err != nil {
		return zero, fmt.Errorf("response breaker execute: %w", err)
	}

	return output, nil
}

func completionResultFromResponse(response *responses.Response, requestedModel string) CompletionResult {
	if response == nil {
		return CompletionResult{Model: strings.TrimSpace(requestedModel)}
	}

	model := strings.TrimSpace(response.Model)
	if model == "" {
		model = strings.TrimSpace(requestedModel)
	}

	return CompletionResult{
		Text:  extractCompletionText(response),
		Usage: tokenUsageFromResponse(&response.Usage),
		Model: model,
	}
}

func extractCompletionText(response *responses.Response) string {
	if response == nil {
		return ""
	}

	if text := extractPreferredMessageText(response.Output); text != "" {
		return text
	}

	text := strings.TrimSpace(response.OutputText())
	if looksLikeToolCallEnvelope(text) {
		return ""
	}

	return text
}

func extractPreferredMessageText(items []responses.ResponseOutputItemUnion) string {
	var fallback string

	for i := range items {
		item := items[i]
		if item.Type != "message" || item.Status != "completed" {
			continue
		}

		text := extractMessageText(item.Content)
		if text == "" || looksLikeToolCallEnvelope(text) {
			continue
		}

		if item.Phase == responses.ResponseOutputMessagePhaseFinalAnswer {
			return text
		}

		fallback = text
	}

	return fallback
}

func extractMessageText(content []responses.ResponseOutputMessageContentUnion) string {
	var builder strings.Builder

	for i := range content {
		if content[i].Type != "output_text" {
			continue
		}

		builder.WriteString(content[i].Text)
	}

	return strings.TrimSpace(builder.String())
}

func looksLikeToolCallEnvelope(text string) bool {
	trimmed := strings.TrimSpace(text)
	if trimmed == "" {
		return false
	}

	return strings.HasPrefix(trimmed, `{"tool_calls":`) ||
		strings.HasPrefix(trimmed, `{"function_call":`) ||
		strings.HasPrefix(trimmed, `{"tool_call":`)
}

func tokenUsageFromResponse(usage *responses.ResponseUsage) TokenUsage {
	if usage == nil {
		return TokenUsage{}
	}

	return TokenUsage{
		InputTokens:     int(usage.InputTokens),
		OutputTokens:    int(usage.OutputTokens),
		TotalTokens:     int(usage.TotalTokens),
		CachedInput:     int(usage.InputTokensDetails.CachedTokens),
		ReasoningOutput: int(usage.OutputTokensDetails.ReasoningTokens),
	}
}

func (b *responseBreaker) beforeExecute() error {
	b.mu.Lock()
	defer b.mu.Unlock()

	now := time.Now().UTC()
	b.maybeResetCounts(now)

	if b.state == responseBreakerStateOpen {
		if now.Sub(b.openedAt) < b.openTimeout {
			return errResponseBreakerOpen
		}

		b.transitionState(responseBreakerStateHalfOpen)

		b.halfOpenRequests = 0
	}

	if b.state == responseBreakerStateHalfOpen {
		if b.halfOpenRequests >= b.halfOpenMaxRequests {
			return errResponseBreakerOpen
		}

		b.halfOpenRequests++
	}

	return nil
}

func (b *responseBreaker) afterExecute(err error) {
	if b == nil || breakerExcludesError(err) {
		return
	}

	b.mu.Lock()
	defer b.mu.Unlock()

	if err == nil {
		b.consecutiveFailures = 0
		b.halfOpenRequests = 0

		b.lastResetAt = time.Now().UTC()
		if b.state != responseBreakerStateClosed {
			b.transitionState(responseBreakerStateClosed)
		}

		return
	}

	if b.state == responseBreakerStateHalfOpen {
		b.openedAt = time.Now().UTC()
		b.transitionState(responseBreakerStateOpen)

		return
	}

	b.consecutiveFailures++
	if b.consecutiveFailures >= b.failureThreshold {
		b.openedAt = time.Now().UTC()
		b.transitionState(responseBreakerStateOpen)
	}
}

func (b *responseBreaker) maybeResetCounts(now time.Time) {
	if b.state != responseBreakerStateClosed || b.interval <= 0 {
		return
	}

	if now.Sub(b.lastResetAt) < b.interval {
		return
	}

	b.consecutiveFailures = 0
	b.lastResetAt = now
}

func (b *responseBreaker) transitionState(next responseBreakerState) {
	if b.state == next {
		return
	}

	previous := b.state

	b.state = next

	if b.logger != nil {
		b.logger.Warn("cliproxy_breaker_state_changed",
			slog.String("breaker", b.name),
			slog.String("from", string(previous)),
			slog.String("to", string(next)),
		)
	}
}

func breakerExcludesError(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}

func convertMessages(messages []Message) responses.ResponseInputParam {
	result := make(responses.ResponseInputParam, 0, len(messages))
	for _, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		result = append(result, responses.ResponseInputItemParamOfMessage(content, responseRole(message.Role)))
	}

	return result
}

func responseRole(role string) responses.EasyInputMessageRole {
	switch strings.ToLower(strings.TrimSpace(role)) {
	case "assistant":
		return responses.EasyInputMessageRoleAssistant
	case "system":
		return responses.EasyInputMessageRoleSystem
	default:
		return responses.EasyInputMessageRoleUser
	}
}

func normalizeBaseURL(baseURL string) string {
	baseURL = strings.TrimRight(strings.TrimSpace(baseURL), "/")
	if baseURL == "" {
		return ""
	}

	if strings.HasSuffix(baseURL, "/v1") {
		return baseURL
	}

	return baseURL + "/v1"
}

func normalizeBaseURLForProvider(p provider, baseURL string) string {
	if p == providerGoogleChatCompletions {
		return strings.TrimRight(strings.TrimSpace(baseURL), "/")
	}

	return normalizeBaseURL(baseURL)
}

func resolveProvider(rawProvider, baseURL string) provider {
	switch normalizeProviderName(rawProvider) {
	case string(providerGoogleChatCompletions):
		return providerGoogleChatCompletions
	case string(providerMoonshotChatCompletions):
		return providerMoonshotChatCompletions
	case string(providerOpenAIResponses):
		return providerOpenAIResponses
	}

	lowerBaseURL := strings.ToLower(strings.TrimSpace(baseURL))
	if strings.Contains(lowerBaseURL, "generativelanguage.googleapis.com") && strings.Contains(lowerBaseURL, "/openai") {
		return providerGoogleChatCompletions
	}

	if strings.Contains(lowerBaseURL, "aiplatform.googleapis.com") && strings.Contains(lowerBaseURL, "/endpoints/openapi") {
		return providerGoogleChatCompletions
	}

	if strings.Contains(lowerBaseURL, "api.moonshot.ai") {
		return providerMoonshotChatCompletions
	}

	return providerOpenAIResponses
}

func normalizeProviderName(raw string) string {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "", "auto":
		return ""
	case "openai_responses":
		return "openai_responses"
	case "google_chat_completions":
		return "google_chat_completions"
	case "moonshot_chat_completions":
		return "moonshot_chat_completions"
	default:
		return strings.ToLower(strings.TrimSpace(raw))
	}
}

func (c *Client) usesChatCompletions() bool {
	if c == nil {
		return false
	}

	switch c.provider {
	case providerGoogleChatCompletions, providerMoonshotChatCompletions:
		return true
	default:
		return false
	}
}

func (c *Client) SupportsImageGeneration() bool {
	return c != nil && c.provider == providerOpenAIResponses
}

func (c *Client) SupportsStrictStructuredOutputs() bool {
	if c == nil {
		return true
	}

	return c.provider != providerMoonshotChatCompletions
}
