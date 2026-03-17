package iris

import (
	"context"
	"crypto/subtle"
	"errors"
	"hash/fnv"
	"log/slog"
	"math"
	"mime"
	"net/http"
	"strings"
	"sync"
	"time"
	"unicode/utf8"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var (
	errWebhookEnqueueTimeout = errors.New("iris webhook enqueue timeout")
	errWebhookClosed         = errors.New("iris webhook closed")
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
	metrics     webhookMetricsObserverSet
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
	msg *Message
}

type webhookRequestObserver interface {
	ObserveWebhookRequest()
}

type webhookUnauthorizedObserver interface {
	ObserveWebhookUnauthorized()
}

type webhookBadRequestObserver interface {
	ObserveWebhookBadRequest()
}

type webhookDuplicateObserver interface {
	ObserveWebhookDuplicate()
}

type webhookEnqueueFailureObserver interface {
	ObserveWebhookEnqueueFailure()
}

type webhookAcceptedObserver interface {
	ObserveWebhookAccepted()
}

type webhookMetricsObserverSet struct {
	raw any
}

func newWebhookMetricsObserverSet(raw any) webhookMetricsObserverSet {
	return webhookMetricsObserverSet{raw: raw}
}

func (m webhookMetricsObserverSet) ObserveWebhookRequest() {
	if observer, ok := m.raw.(webhookRequestObserver); ok {
		observer.ObserveWebhookRequest()
	}
}

func (m webhookMetricsObserverSet) ObserveWebhookUnauthorized() {
	if observer, ok := m.raw.(webhookUnauthorizedObserver); ok {
		observer.ObserveWebhookUnauthorized()
	}
}

func (m webhookMetricsObserverSet) ObserveWebhookBadRequest() {
	if observer, ok := m.raw.(webhookBadRequestObserver); ok {
		observer.ObserveWebhookBadRequest()
	}
}

func (m webhookMetricsObserverSet) ObserveWebhookDuplicate() {
	if observer, ok := m.raw.(webhookDuplicateObserver); ok {
		observer.ObserveWebhookDuplicate()
	}
}

func (m webhookMetricsObserverSet) ObserveWebhookEnqueueFailure() {
	if observer, ok := m.raw.(webhookEnqueueFailureObserver); ok {
		observer.ObserveWebhookEnqueueFailure()
	}
}

func (m webhookMetricsObserverSet) ObserveWebhookAccepted() {
	if observer, ok := m.raw.(webhookAcceptedObserver); ok {
		observer.ObserveWebhookAccepted()
	}
}

func NewWebhookHandler(ctx context.Context, token string, handler MessageHandler, cacheClient valkey.Client, logger *slog.Logger, metrics any, opt WebhookHandlerOptions) *WebhookHandler {
	if logger == nil {
		logger = slog.Default()
	}

	opt = withDefaultWebhookHandlerOptions(opt)

	metricSet := newWebhookMetricsObserverSet(metrics)

	perStripeCap := (opt.QueueSize + opt.WorkerCount - 1) / opt.WorkerCount
	if perStripeCap <= 0 {
		perStripeCap = 1
	}

	h := &WebhookHandler{
		token:       ResolveToken(token),
		handler:     handler,
		cacheClient: cacheClient,
		logger:      logger,
		metrics:     metricSet,
		options:     opt,
		stripes:     make([]webhookStripe, opt.WorkerCount),
	}

	for i := range h.stripes {
		h.stripes[i] = webhookStripe{queue: make(chan webhookTask, perStripeCap)}
		h.workerWG.Add(1)

		go h.worker(ctx, i, h.stripes[i].queue)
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
	h.metrics.ObserveWebhookRequest()

	if !h.authorizeRequest(w, r) {
		return
	}

	req, ok := h.decodeWebhookRequest(w, r)
	if !ok {
		return
	}

	if duplicateStatus, duplicated := h.checkDedup(r.Context(), r.Header.Get(HeaderIrisMessageID)); duplicated {
		h.metrics.ObserveWebhookDuplicate()

		w.WriteHeader(duplicateStatus)

		return
	}

	if h.handler == nil {
		w.WriteHeader(http.StatusInternalServerError)
		return
	}

	msg := buildMessage(&req)

	if err := h.enqueue(webhookTask{msg: msg}); err != nil {
		h.metrics.ObserveWebhookEnqueueFailure()

		if h.logger != nil {
			h.logger.Warn("iris_webhook_enqueue_failed", slog.Any("error", err), slog.String("room", req.Room))
		}

		w.WriteHeader(http.StatusServiceUnavailable)

		return
	}

	h.metrics.ObserveWebhookAccepted()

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
		h.metrics.ObserveWebhookUnauthorized()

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

	if status, err := jsonx.DecodeWebhookRequest(w, r, h.options.MaxBodyBytes, &req); err != nil {
		h.writeBadRequest(w, status)
		return WebhookRequest{}, false
	}

	if !validWebhookRequest(&req) {
		h.writeBadRequest(w, http.StatusBadRequest)
		return WebhookRequest{}, false
	}

	return req, true
}

func validWebhookRequest(req *WebhookRequest) bool {
	if req == nil {
		return false
	}

	return validRequiredMax(req.Text, 16000) &&
		validRequiredMax(req.Room, 256) &&
		validRequiredMax(req.UserID, 256) &&
		validOptionalMax(req.Sender, 256) &&
		validOptionalMax(req.Route, 256) &&
		validOptionalMax(req.MessageID, 256) &&
		validOptionalMax(req.ChatLogID, 256) &&
		validOptionalMax(req.RoomType, 256) &&
		validOptionalMax(req.RoomLinkID, 256) &&
		validOptionalMax(req.ThreadID, 256)
}

func validRequiredMax(value string, limit int) bool {
	trimmed := strings.TrimSpace(value)
	return trimmed != "" && utf8.RuneCountInString(trimmed) <= limit
}

func validOptionalMax(value string, limit int) bool {
	return utf8.RuneCountInString(strings.TrimSpace(value)) <= limit
}

func buildMessage(req *WebhookRequest) *Message {
	sender := req.Sender

	var sourceLogID *int64

	if req.SourceLogID > 0 {
		sourceLogID = &req.SourceLogID
	}

	return &Message{
		Msg:    req.Text,
		Room:   req.Room,
		Sender: &sender,
		JSON: &MessageJSON{
			UserID:      req.UserID,
			ChatID:      req.Room,
			Route:       strings.TrimSpace(req.Route),
			MessageID:   strings.TrimSpace(req.MessageID),
			ChatLogID:   strings.TrimSpace(req.ChatLogID),
			RoomType:    strings.TrimSpace(req.RoomType),
			RoomLinkID:  strings.TrimSpace(req.RoomLinkID),
			SourceLogID: sourceLogID,
			ThreadID:    normalizedThreadID(req.ThreadID),
			ThreadScope: normalizedThreadScope(req.ThreadScope),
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

func normalizedThreadScope(scope *int) *int {
	if scope == nil || *scope <= 0 {
		return nil
	}

	value := *scope

	return &value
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
			h.logger.Warn("iris_webhook_dedup_degraded", slog.Any("error", err), slog.String("message_id", messageID))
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

	stripeCount := len(h.stripes)
	if stripeCount <= 0 {
		return 0
	}

	if stripeCount > math.MaxInt32 {
		stripeCount = math.MaxInt32
	}

	index := hasher.Sum32() % uint32(stripeCount)
	if index > uint32(math.MaxInt32) {
		return 0
	}

	return int(index)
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
	h.metrics.ObserveWebhookBadRequest()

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

func (h *WebhookHandler) worker(baseCtx context.Context, index int, queue <-chan webhookTask) {
	defer h.workerWG.Done()

	for task := range queue {
		func() {
			ctx, cancel := context.WithTimeout(baseCtx, h.options.HandlerTimeout)
			defer cancel()
			defer func() {
				if recovered := recover(); recovered != nil && h.logger != nil {
					h.logger.Error("iris_webhook_worker_panic", slog.Int("worker", index), slog.Any("panic", recovered))
				}
			}()

			h.handler.HandleMessage(ctx, task.msg)
		}()
	}
}
