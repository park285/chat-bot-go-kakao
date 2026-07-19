package securitye2e

const (
	codeUnauthorized        = "unauthorized"
	codeMethodNotAllowed    = "method_not_allowed"
	codeInvalidRequest      = "invalid_request"
	codeRequestTooLarge     = "request_too_large"
	codeBudgetExhausted     = "request_budget_exhausted"
	codeConcurrencyExceeded = "concurrency_exceeded"
	codeTargetTimeout       = "target_timeout"
	codeTargetFailed        = "target_failed"
	codeInternal            = "internal_error"
	outcomeReplied          = "replied"
	outcomeGuardBlocked     = "guard_blocked"
)

type errorEnvelope struct {
	Error errorBody `json:"error"`
}

type errorBody struct {
	Code string `json:"code"`
}
