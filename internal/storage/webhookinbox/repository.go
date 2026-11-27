package webhookinbox

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v6/iris"
	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/sqlite/sqlitedb"
	"github.com/park285/shared-go/sqlite/sqlitestore"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

const Scope = "chatbotgo"

type Item struct {
	ID         int64
	MessageID  string
	Message    webhook.Message
	Attempts   int
	CreatedAt  time.Time
	EligibleAt time.Time
	ClaimToken string
}

type AdmissionRecorder interface {
	RecordAdmission(ctx context.Context, tx *statedb.Tx, message *webhook.Message, admittedAt time.Time) (afterCommit func(), err error)
}

type RepositoryOption func(*Repository)

type OrderingPartitionKeyResolver func(*webhook.Message) string

type Repository struct {
	db                          *statedb.DB
	store                       *sqlitestore.Store
	reconciler                  RecoveryReconciler
	admissionRecorder           AdmissionRecorder
	resolveOrderingPartitionKey OrderingPartitionKeyResolver
}

var ErrClaimLost = errors.New("webhook inbox claim no longer owned")

var ErrMissingMessageIdentity = errors.New("webhook inbox message has no durable producer identity")

var errAdmissionNotAccepted = errors.New("webhook inbox admission not accepted")

func WithAdmissionRecorder(recorder AdmissionRecorder) RepositoryOption {
	return func(repository *Repository) {
		repository.admissionRecorder = recorder
	}
}

func WithOrderingPartitionKeyResolver(resolve OrderingPartitionKeyResolver) RepositoryOption {
	return func(repository *Repository) {
		repository.resolveOrderingPartitionKey = resolve
	}
}

type InboxPolicy struct {
	Lease             time.Duration
	TerminalRetention time.Duration
}

func NewRepository(db *statedb.DB, policy InboxPolicy, reconciler RecoveryReconciler, options ...RepositoryOption) (*Repository, error) {
	if policy.Lease <= 0 || policy.TerminalRetention <= 0 {
		return nil, errors.New("webhook inbox policy requires positive lease and terminal retention")
	}

	if reconciler == nil {
		return nil, errors.New("webhook inbox recovery reconciler is required")
	}

	if db == nil {
		return nil, errRepositoryUnavailable
	}

	store, err := sqlitestore.New(db, sqlitestore.Options{
		Scope: Scope, DiscardInboxManualReviewPayload: true,
		Lease:                      policy.Lease,
		IrisAdmissionRetention:     iris.ReplyAdmissionRetention,
		InboxTerminalRetention:     policy.TerminalRetention,
		InboxManualReviewRetention: policy.TerminalRetention,
	})
	if err != nil {
		return nil, fmt.Errorf("configure webhook inbox core: %w", err)
	}

	repository := &Repository{db: db, store: store, reconciler: reconciler}

	for _, option := range options {
		if option != nil {
			option(repository)
		}
	}

	return repository, nil
}

func (r *Repository) Policy() InboxPolicy {
	options := r.store.Options()

	return InboxPolicy{Lease: options.Lease, TerminalRetention: options.InboxTerminalRetention}
}

func (r *Repository) AdmitResult(ctx context.Context, message *webhook.Message, body []byte) (workercontract.AdmissionResult, error) {
	if !r.available() {
		return workercontract.AdmissionFailed, errRepositoryUnavailable
	}

	if message == nil {
		return workercontract.AdmissionFailed, errors.New("webhook inbox message is nil")
	}

	if len(body) == 0 {
		return workercontract.AdmissionFailed, errors.New("webhook inbox message body is empty")
	}

	row, err := r.admissionRow(message, body)
	if err != nil {
		return workercontract.AdmissionFailed, fmt.Errorf("build webhook inbox admission row: %w", err)
	}

	var (
		admission   workercontract.AdmissionResult
		afterCommit func()
	)

	err = statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		var admitErr error

		admission, admitErr = r.store.WithTx(tx.Tx).Admit(ctx, irisdurable.AdmissionInput{
			MessageID: row.messageID, OrderingKey: row.orderingKey + ":" + row.orderingPartition, Payload: row.payload,
		})
		if admitErr != nil {
			return fmt.Errorf("insert webhook inbox admission: %w", admitErr)
		}

		if admission != workercontract.AdmissionAccepted {
			return errAdmissionNotAccepted
		}

		afterCommit, admitErr = r.recordAdmission(ctx, tx, message, row.messageID)

		return admitErr
	})

	switch {
	case err == nil:
	case errors.Is(err, errAdmissionNotAccepted):
		return admission, nil
	case errors.Is(err, sqlitedb.ErrCommit):
		return workercontract.AdmissionOutcomeUnknown, fmt.Errorf("commit webhook inbox admission: %w", err)
	default:
		return workercontract.AdmissionFailed, fmt.Errorf("admit webhook inbox message: %w", err)
	}

	if afterCommit != nil {
		afterCommit()
	}

	return workercontract.AdmissionAccepted, nil
}

func (r *Repository) recordAdmission(ctx context.Context, tx *statedb.Tx, message *webhook.Message, messageID string) (func(), error) {
	var admittedMS int64

	if err := tx.QueryRowContext(ctx, insertMetadataSQL, Scope, messageID).Scan(&admittedMS); err != nil {
		return nil, fmt.Errorf("insert webhook inbox metadata: %w", err)
	}

	if r.admissionRecorder == nil {
		return func() {}, nil
	}

	afterCommit, err := r.admissionRecorder.RecordAdmission(ctx, tx, message, time.UnixMilli(admittedMS).UTC())
	if err != nil {
		return nil, fmt.Errorf("record webhook inbox admission side effects: %w", err)
	}

	return afterCommit, nil
}

type admissionRow struct {
	messageID         string
	orderingKey       string
	orderingPartition string
	payload           []byte
}

func (r *Repository) admissionRow(message *webhook.Message, body []byte) (admissionRow, error) {
	messageID, err := StableMessageID(message)
	if err != nil {
		return admissionRow{}, fmt.Errorf("resolve webhook inbox message identity: %w", err)
	}

	orderingKey := StableOrderingKey(message)
	row := admissionRow{
		messageID:         messageID,
		orderingKey:       orderingKey,
		orderingPartition: orderingKey,
		payload:           body,
	}

	if r.resolveOrderingPartitionKey != nil {
		if partitionKey := strings.TrimSpace(r.resolveOrderingPartitionKey(message)); partitionKey != "" {
			row.orderingPartition = orderingDigest(partitionKey)
		}
	}

	return row, nil
}

func StableOrderingKey(message *webhook.Message) string {
	room := ""
	thread := ""

	if message != nil {
		room = strings.TrimSpace(message.Room)
		if message.JSON != nil && message.JSON.ThreadID != nil {
			thread = strings.TrimSpace(*message.JSON.ThreadID)
		}
	}

	canonical := room
	if room != "" && thread != "" {
		canonical = room + "\x1f" + thread
	}

	return orderingDigest(canonical)
}

func orderingDigest(value string) string {
	sum := sha256.Sum256([]byte(value))

	return "sha256:" + hex.EncodeToString(sum[:])
}

func StableMessageID(message *webhook.Message) (string, error) {
	if message == nil || message.JSON == nil {
		return "", ErrMissingMessageIdentity
	}

	id := strings.TrimSpace(message.JSON.MessageID)
	if id == "" {
		return "", ErrMissingMessageIdentity
	}

	return "message:" + id, nil
}
