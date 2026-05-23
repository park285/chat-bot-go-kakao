package bot

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
)

type (
	QuotaEnforcer      = quota.Enforcer
	QuotaExceededError = quota.ExceededError
	QuotaRepo          = quota.Repo
	QuotaReserveResult = quota.ReserveResult
	PostgresQuotaRepo  = quota.PostgresRepo
)

var (
	ErrQuotaExceeded            = quota.ErrExceeded
	ErrQuotaUnavailable         = quota.ErrUnavailable
	NewQuotaEnforcer            = quota.NewEnforcer
	NewQuotaEnforcerWithPolicy  = quota.NewEnforcerWithPolicy
	NewUnavailableQuotaEnforcer = quota.NewUnavailableEnforcer
	NewPostgresQuotaRepo        = quota.NewPostgresRepo
	MigrateQuotaSchema          = quota.MigrateSchema
)
