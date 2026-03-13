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
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/valkey-io/valkey-go"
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
	if opt.WorkerCount <= 0 {
		opt.WorkerCount = 16
	}
	if opt.QueueSize <= 0 {
		opt.QueueSize = 1000
	}
	if opt.EnqueueTimeout <= 0 {
		opt.EnqueueTimeout = 50 * time.Millisecond
	}
	if opt.HandlerTimeout <= 0 {
		opt.HandlerTimeout = 30 * time.Second
	}
	if opt.DedupTTL <= 0 {
		opt.DedupTTL = 60 * time.Second
	}
	if opt.DedupTimeout <= 0 {
		opt.DedupTimeout = 200 * time.Millisecond
	}
	if opt.MaxBodyBytes <= 0 {
		opt.MaxBodyBytes = 64 << 10
	}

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

func (h *WebhookHandler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	if h.metrics != nil {
		h.metrics.ObserveWebhookRequest()
	}
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}
	if h.options.RequireHTTP2 && r.ProtoMajor != 2 {
		w.WriteHeader(http.StatusHTTPVersionNotSupported)
		return
	}
	if h.token == "" {
		w.WriteHeader(http.StatusInternalServerError)
		return
	}
	if subtle.ConstantTimeCompare([]byte(r.Header.Get(HeaderIrisToken)), []byte(h.token)) != 1 {
		if h.metrics != nil {
			h.metrics.ObserveWebhookUnauthorized()
		}
		w.WriteHeader(http.StatusUnauthorized)
		return
	}
	if contentType := strings.TrimSpace(r.Header.Get("Content-Type")); contentType != "" {
		mediaType, _, err := mime.ParseMediaType(contentType)
		if err != nil || mediaType != "application/json" {
			if h.metrics != nil {
				h.metrics.ObserveWebhookBadRequest()
			}
			w.WriteHeader(http.StatusUnsupportedMediaType)
			return
		}
	}

	var req WebhookRequest
	body := http.MaxBytesReader(w, r.Body, h.options.MaxBodyBytes)
	defer func() { _ = body.Close() }()
	if err := jsonx.NewDecoder(body).Decode(&req); err != nil {
		if h.metrics != nil {
			h.metrics.ObserveWebhookBadRequest()
		}
		var maxBytesErr *http.MaxBytesError
		if errors.As(err, &maxBytesErr) {
			w.WriteHeader(http.StatusRequestEntityTooLarge)
			return
		}
		w.WriteHeader(http.StatusBadRequest)
		return
	}
	if err := validateWebhookRequest.Struct(req); err != nil {
		if h.metrics != nil {
			h.metrics.ObserveWebhookBadRequest()
		}
		w.WriteHeader(http.StatusBadRequest)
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

	msg := &Message{
		Msg:  req.Text,
		Room: req.Room,
		Sender: func() *string {
			s := req.Sender
			return &s
		}(),
		JSON: &MessageJSON{
			UserID: req.UserID,
			ChatID: req.Room,
			ThreadID: func() *string {
				id := strings.TrimSpace(req.ThreadID)
				if id == "" {
					return nil
				}
				return &id
			}(),
		},
	}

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
	if valkey.IsValkeyNil(resp.Error()) {
		return http.StatusOK, true
	}
	if err := resp.Error(); err != nil {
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
	key := ""
	if msg != nil {
		key = msg.Room
		if msg.JSON != nil && msg.JSON.ThreadID != nil && strings.TrimSpace(*msg.JSON.ThreadID) != "" {
			key = msg.Room + ":" + strings.TrimSpace(*msg.JSON.ThreadID)
		}
	}
	hasher := fnv.New32a()
	_, _ = hasher.Write([]byte(key))
	return int(hasher.Sum32() % uint32(len(h.stripes)))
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
