package mentioninbox

import (
	"context"
	"errors"
	"time"
)

const (
	ItemStatePending   = "pending"
	ItemStateClaimed   = "claimed"
	ItemStateDelivered = "delivered"
	ItemStateIgnored   = "ignored"

	ClaimStatePreparing = "preparing"
	ClaimStateReady     = "ready"
	ClaimStateDelivered = "delivered"
	ClaimStateFailed    = "failed"

	ResolutionRecentReturn     = "recent_return"
	ResolutionExpired          = "expired"
	ResolutionDelivered        = "delivered"
	ResolutionPermanentFailure = "permanent_failure"

	RecordResultStored    = "stored"
	RecordResultDuplicate = "duplicate"
	RecordResultSkipped   = "skipped"

	ClaimResultCreated      = "created"
	ClaimResultActiveExists = "active_exists"
	ClaimResultEmpty        = "empty"

	SendResultSuccess   = "success"
	SendResultRetryable = "retryable"
	SendResultPermanent = "permanent"

	PolicyPhaseAdmission = "admission"
	PolicyPhaseDelivery  = "delivery"
	PolicyScopeGlobal    = "global"
	PolicyScopeRoom      = "room"
	PolicyScopeUser      = "user"

	DefaultRetention     = 30 * 24 * time.Hour
	DefaultPruneInterval = 24 * time.Hour
	DefaultPruneBatch    = 500
	MaxClaimItems        = 50
	MaxDeliveryAttempts  = 3
	MaxMarkdownRunes     = 15000
)

var (
	ErrClaimNotFound       = errors.New("mention digest claim not found")
	ErrClaimNotReady       = errors.New("mention digest claim is not ready")
	ErrPermanentValidation = errors.New("mention digest permanent validation failure")
)

type Item struct {
	ID                 int64
	RoomID             string
	TargetUserID       string
	SourceMessageID    string
	SourceThreadID     string
	SenderUserID       string
	SenderNameSnapshot string
	SourceThreadScope  int
	MentionedAt        time.Time
	State              string
	ClaimID            string
	ResolutionReason   string
	ConsumedAt         *time.Time
	CreatedAt          time.Time
	UpdatedAt          time.Time
}

type Claim struct {
	ID               string
	RoomID           string
	TargetUserID     string
	ReturnMessageID  string
	ReplyThreadID    string
	ReplyThreadScope int
	ReturnedAt       time.Time
	State            string
	MarkdownBody     string
	RichText         bool
	BodySHA256       string
	RemainingCount   int
	Attempts         int
	FirstAttemptAt   *time.Time
	LastAttemptAt    *time.Time
	CompletedAt      *time.Time
	CreatedAt        time.Time
	UpdatedAt        time.Time
}

type PruneResult struct {
	ExpiredPending int64
	DeletedItems   int64
	DeletedClaims  int64
	Pending        int
}

type DeliveryRepository interface {
	LoadActiveClaim(ctx context.Context, roomID, targetUserID string) (Claim, bool, error)
	ListClaimItems(ctx context.Context, claimID string) ([]Item, error)
	PrepareClaim(ctx context.Context, claimID, markdownBody, bodySHA256 string, richText bool) (Claim, error)
	RecordDeliveryStart(ctx context.Context, claimID string, startedAt time.Time) (bool, error)
	CompleteClaim(ctx context.Context, claimID string, completedAt time.Time) error
}

// Applied=false는 다른 carrier가 먼저 claim을 terminal로 만든 경우로, 호출자는
// 중복 계상 없이 조용히 통과해야 한다.
type SendFailureResult struct {
	Attempts int
	State    string
	Applied  bool
}

type FailureRepository interface {
	FailClaim(ctx context.Context, claimID string, failedAt time.Time) error
	RecordSendFailure(ctx context.Context, claimID string, failedAt time.Time) (SendFailureResult, error)
}

type AdmissionMetrics interface {
	ObserveMentionInboxRecord(result string, count int)
	ObserveMentionInboxResolve(reason string, count int)
	ObserveMentionDigestClaim(result string)
	ObserveMentionInboxPolicyBlock(phase, scope string, count int)
}

type RepositoryMetrics interface {
	ObserveMentionInboxResolve(reason string, count int)
	SetMentionDigestPending(count int)
}

type DeliveryMetrics interface {
	ObserveMentionDigestSend(result string)
	ObserveMentionDigestItems(count int)
	ObserveMentionInboxPolicyBlock(phase, scope string, count int)
}

type noopMetrics struct{}

func normalizeAdmissionMetrics(metrics AdmissionMetrics) AdmissionMetrics {
	if metrics == nil {
		return noopMetrics{}
	}

	return metrics
}

func normalizeRepositoryMetrics(metrics RepositoryMetrics) RepositoryMetrics {
	if metrics == nil {
		return noopMetrics{}
	}

	return metrics
}

func (noopMetrics) ObserveMentionInboxRecord(string, int)              {}
func (noopMetrics) ObserveMentionInboxResolve(string, int)             {}
func (noopMetrics) ObserveMentionDigestClaim(string)                   {}
func (noopMetrics) ObserveMentionDigestSend(string)                    {}
func (noopMetrics) ObserveMentionDigestItems(int)                      {}
func (noopMetrics) ObserveMentionInboxPolicyBlock(string, string, int) {}
func (noopMetrics) SetMentionDigestPending(int)                        {}
