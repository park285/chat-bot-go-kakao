package iris

import (
	"context"
	"crypto/subtle"
	"errors"
	"hash/fnv"
	"log/slog"
	"mime"
	"net/http"
	"strings"
	"sync"
	"time"

	"github.com/go-playground/validator/v10"
	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var (
	errWebhookEnqueueTimeout = errors.New("iris webhook enqueue timeout")
	errWebhookClosed         = errors.New("iris webhook closed")
	validateWebhookRequest   = validator.New(validator.WithRequiredStructEnabled())
)

type WebhookHandlerOptions struct {
	WorkerCount    int
	QueueSize      int
	EnqueueTimeout time.Duration
	HandlerTimeout time.Duration
	RequireHTTP2   bool
	DedupTTL       time.Duration
	DedupTimeout   time.Duration
	MaxBodyBytes   int64
}

type WebhookHandler struct {
	token       string
	handler     MessageHandler
	cacheClient valkey.Client
	logger      *slog.Logger
	metrics     webhookMetricsRecorder
	options     WebhookHandlerOptions

	queueLock sync.RWMutex
	closed    bool
	workerWG  sync.WaitGroup
	stripes   []webhookStripe
}

type webhookStripe struct {
	queue chan webhookTask
}

type webhookTask struct {
	ctx context.Context
	msg *Message
}

type webhookMetricsRecorder interface {
	ObserveWebhookRequest()
	ObserveWebhookUnauthorized()
	ObserveWebhookBadRequest()
	ObserveWebhookDuplicate()
	ObserveWebhookEnqueueFailure()
	ObserveWebhookAccepted()
}

func NewWebhookHandler(token string, handler MessageHandler, cacheClient valkey.Client, logger *slog.Logger, metrics webhookMetricsRecorder, opt WebhookHandlerOptions) *WebhookHandler {
	if logger == nil {
		logger = slog.Default()
	}
	opt = withDefaultWebhookHandlerOptions(opt)

	perStripeCap := (opt.QueueSize + opt.WorkerCount - 1) / opt.WorkerCount
	if perStripeCap <= 0 {
		perStripeCap = 1
	}

	h := &WebhookHandler{
		token:       ResolveToken(token),
		handler:     handler,
		cacheClient: cacheClient,
		logger:      logger,
		metrics:     metrics,
		options:     opt,
		stripes:     make([]webhookStripe, opt.WorkerCount),
	}

	for i := range h.stripes {
		h.stripes[i] = webhookStripe{queue: make(chan webhookTask, perStripeCap)}
		h.workerWG.Add(1)
		go h.worker(i, h.stripes[i].queue)
	}

	return h
}

func withDefaultWebhookHandlerOptions(opt WebhookHandlerOptions) WebhookHandlerOptions {
	opt.WorkerCount = defaultPositiveInt(opt.WorkerCount, 16)
	opt.QueueSize = defaultPositiveInt(opt.QueueSize, 1000)
	opt.EnqueueTimeout = defaultPositiveDuration(opt.EnqueueTimeout, 50*time.Millisecond)
	opt.HandlerTimeout = defaultPositiveDuration(opt.HandlerTimeout, 30*time.Second)
	opt.DedupTTL = defaultPositiveDuration(opt.DedupTTL, 60*time.Second)
	opt.DedupTimeout = defaultPositiveDuration(opt.DedupTimeout, 200*time.Millisecond)
	opt.MaxBodyBytes = defaultPositiveInt64(opt.MaxBodyBytes, 64<<10)
	return opt
}

func (h *WebhookHandler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	if h.metrics != nil {
		h.metrics.ObserveWebhookRequest()
	}
	if !h.authorizeRequest(w, r) {
		return
	}

	req, ok := h.decodeWebhookRequest(w, r)
	if !ok {
		return
	}

	if duplicateStatus, duplicated := h.checkDedup(r.Context(), r.Header.Get(HeaderIrisMessageID)); duplicated {
		if h.metrics != nil {
			h.metrics.ObserveWebhookDuplicate()
		}
		w.WriteHeader(duplicateStatus)
		return
	}
	if h.handler == nil {
		w.WriteHeader(http.StatusInternalServerError)
		return
	}

	msg := buildMessage(req)

	if err := h.enqueue(webhookTask{ctx: context.WithoutCancel(r.Context()), msg: msg}); err != nil {
		if h.metrics != nil {
			h.metrics.ObserveWebhookEnqueueFailure()
		}
		if h.logger != nil {
			h.logger.Warn("iris webhook enqueue failed", slog.Any("error", err), slog.String("room", req.Room))
		}
		w.WriteHeader(http.StatusServiceUnavailable)
		return
	}

	if h.metrics != nil {
		h.metrics.ObserveWebhookAccepted()
	}
	w.WriteHeader(http.StatusOK)
}

func (h *WebhookHandler) authorizeRequest(w http.ResponseWriter, r *http.Request) bool {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return false
	}
	if h.options.RequireHTTP2 && r.ProtoMajor != 2 {
		w.WriteHeader(http.StatusHTTPVersionNotSupported)
		return false
	}
	if h.token == "" {
		w.WriteHeader(http.StatusInternalServerError)
		return false
	}
	if subtle.ConstantTimeCompare([]byte(r.Header.Get(HeaderIrisToken)), []byte(h.token)) != 1 {
		if h.metrics != nil {
			h.metrics.ObserveWebhookUnauthorized()
		}
		w.WriteHeader(http.StatusUnauthorized)
		return false
	}
	if !isJSONContentType(r.Header.Get("Content-Type")) {
		h.writeBadRequest(w, http.StatusUnsupportedMediaType)
		return false
	}
	return true
}

func (h *WebhookHandler) decodeWebhookRequest(w http.ResponseWriter, r *http.Request) (WebhookRequest, bool) {
	var req WebhookRequest
	body := http.MaxBytesReader(w, r.Body, h.options.MaxBodyBytes)
	defer func() { _ = body.Close() }()

	if err := jsonx.NewDecoder(body).Decode(&req); err != nil {
		var maxBytesErr *http.MaxBytesError
		if errors.As(err, &maxBytesErr) {
			h.writeBadRequest(w, http.StatusRequestEntityTooLarge)
			return WebhookRequest{}, false
		}
		h.writeBadRequest(w, http.StatusBadRequest)
		return WebhookRequest{}, false
	}
	if err := validateWebhookRequest.Struct(req); err != nil {
		h.writeBadRequest(w, http.StatusBadRequest)
		return WebhookRequest{}, false
	}
	return req, true
}

func buildMessage(req WebhookRequest) *Message {
	sender := req.Sender
	return &Message{
		Msg:    req.Text,
		Room:   req.Room,
		Sender: &sender,
		JSON: &MessageJSON{
			UserID:   req.UserID,
			ChatID:   req.Room,
			ThreadID: normalizedThreadID(req.ThreadID),
		},
	}
}

func normalizedThreadID(threadID string) *string {
	id := strings.TrimSpace(threadID)
	if id == "" {
		return nil
	}
	return &id
}

func (h *WebhookHandler) Close() error {
	h.queueLock.Lock()
	if h.closed {
		h.queueLock.Unlock()
		return nil
	}
	h.closed = true
	for _, stripe := range h.stripes {
		close(stripe.queue)
	}
	h.queueLock.Unlock()
	h.workerWG.Wait()
	return nil
}

func (h *WebhookHandler) checkDedup(ctx context.Context, messageID string) (int, bool) {
	if h.cacheClient == nil {
		return 0, false
	}
	key := DedupKey(messageID)
	if key == "" {
		return 0, false
	}
	dedupCtx, cancel := context.WithTimeout(ctx, h.options.DedupTimeout)
	defer cancel()

	cmd := h.cacheClient.B().Set().Key(key).Value("1").Nx().Ex(h.options.DedupTTL).Build()
	resp := h.cacheClient.Do(dedupCtx, cmd)
	err := resp.Error()
	if valkey.IsValkeyNil(err) {
		return http.StatusOK, true
	}
	if err != nil {
		if h.logger != nil {
			h.logger.Warn("iris webhook dedup degraded", slog.Any("error", err), slog.String("message_id", messageID))
		}
		return 0, false
	}
	return 0, false
}

func (h *WebhookHandler) enqueue(task webhookTask) error {
	h.queueLock.RLock()
	if h.closed {
		h.queueLock.RUnlock()
		return errWebhookClosed
	}
	stripe := h.stripeFor(task.msg)
	queue := h.stripes[stripe].queue
	h.queueLock.RUnlock()

	timer := time.NewTimer(h.options.EnqueueTimeout)
	defer timer.Stop()

	select {
	case queue <- task:
		return nil
	case <-timer.C:
		return errWebhookEnqueueTimeout
	}
}

func (h *WebhookHandler) stripeFor(msg *Message) int {
	if len(h.stripes) == 1 {
		return 0
	}
	hasher := fnv.New32a()
	_, _ = hasher.Write([]byte(stripeKey(msg)))
	return int(hasher.Sum32() % uint32(len(h.stripes)))
}

func isJSONContentType(contentType string) bool {
	trimmed := strings.TrimSpace(contentType)
	if trimmed == "" {
		return true
	}
	mediaType, _, err := mime.ParseMediaType(trimmed)
	return err == nil && mediaType == "application/json"
}

func (h *WebhookHandler) writeBadRequest(w http.ResponseWriter, status int) {
	if h.metrics != nil {
		h.metrics.ObserveWebhookBadRequest()
	}
	w.WriteHeader(status)
}

func stripeKey(msg *Message) string {
	if msg == nil {
		return ""
	}
	key := msg.Room
	if msg.JSON == nil || msg.JSON.ThreadID == nil {
		return key
	}
	threadID := strings.TrimSpace(*msg.JSON.ThreadID)
	if threadID == "" {
		return key
	}
	return msg.Room + ":" + threadID
}

func (h *WebhookHandler) worker(index int, queue <-chan webhookTask) {
	defer h.workerWG.Done()
	for task := range queue {
		func() {
			ctx, cancel := context.WithTimeout(context.WithoutCancel(task.ctx), h.options.HandlerTimeout)
			defer cancel()
			defer func() {
				if recovered := recover(); recovered != nil && h.logger != nil {
					h.logger.Error("panic in iris webhook worker", slog.Int("worker", index), slog.Any("panic", recovered))
				}
			}()

			h.handler.HandleMessage(ctx, task.msg)
		}()
	}
}
