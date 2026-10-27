package admin

import (
	"math"
	"net/http"
	"strconv"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"
)

type Role uint8

const (
	RoleViewer Role = iota + 1
	RoleOperator
	RoleAdmin
)

type Principal struct {
	UserID string
	Role   Role
}

// RateLimiter는 관리 요청 한도와, 429 응답의 Retry-After로 쓰는 fixed window 길이를 함께 소유한다.
type RateLimiter struct {
	limiter *httputil.FixedWindowRateLimiter
	window  time.Duration
}

// NewRateLimiter는 identity별 fixed-window 한도를 만든다. 한도(limit)나 기간(window)이 0 이하면 한도가 없다(nil).
func NewRateLimiter(limit int, window time.Duration, opts httputil.FixedWindowOptions) *RateLimiter {
	limiter := httputil.NewFixedWindowRateLimiter(limit, window, opts)
	if limiter == nil {
		return nil
	}

	return &RateLimiter{limiter: limiter, window: window}
}

func (l *RateLimiter) allow(identity string) bool {
	return l == nil || l.limiter.Allow(identity)
}

// retryAfter는 fixed window가 끝날 때까지 기다려야 할 최대 시간을 초 단위로 올림한 값이다.
func (l *RateLimiter) retryAfter() string {
	if l == nil {
		return "1"
	}

	return strconv.FormatInt(int64(math.Ceil(l.window.Seconds())), 10)
}

type Authorizer struct {
	token   string
	users   map[string]Role
	limiter *RateLimiter
}

func NewAuthorizer(token string, allowedUserIDs []string, roleOverrides map[string]string, limiter *RateLimiter) *Authorizer {
	users := make(map[string]Role, len(allowedUserIDs)+len(roleOverrides))
	for _, id := range allowedUserIDs {
		id = strings.TrimSpace(id)
		if id == "" {
			continue
		}

		users[id] = RoleAdmin
	}

	for id, rawRole := range roleOverrides {
		id = strings.TrimSpace(id)
		if id == "" {
			continue
		}

		role, ok := ParseRole(rawRole)
		if !ok {
			continue
		}

		users[id] = role
	}

	return &Authorizer{
		token:   strings.TrimSpace(token),
		users:   users,
		limiter: limiter,
	}
}

func (a *Authorizer) Authorize(r *http.Request, minimum Role) (Principal, int, bool) {
	if a == nil || strings.TrimSpace(a.token) == "" {
		return Principal{}, http.StatusUnauthorized, false
	}

	if !httputil.ConstantTimeStringEqual(r.Header.Get(HeaderAdminToken), a.token) {
		return Principal{}, http.StatusUnauthorized, false
	}

	return a.authorizeUserID(strings.TrimSpace(r.Header.Get(HeaderAdminUserID)), minimum, http.StatusUnauthorized)
}

func (a *Authorizer) AuthorizeUser(userID string, minimum Role) (Principal, int, bool) {
	return a.authorizeUserID(strings.TrimSpace(userID), minimum, http.StatusForbidden)
}

func (a *Authorizer) authorizeUserID(userID string, minimum Role, missingStatus int) (Principal, int, bool) {
	if a == nil {
		return Principal{}, missingStatus, false
	}

	role, ok := a.users[userID]
	if !ok {
		return Principal{}, missingStatus, false
	}

	principal := Principal{UserID: userID, Role: role}
	if !role.Allows(minimum) {
		return principal, http.StatusForbidden, false
	}

	if !a.limiter.allow(userID) {
		return principal, http.StatusTooManyRequests, false
	}

	return principal, 0, true
}

func (a *Authorizer) Wrap(minimum Role, next http.Handler) http.Handler {
	if next == nil {
		return http.NotFoundHandler()
	}

	return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if _, status, ok := a.Authorize(r, minimum); !ok {
			a.writeDenied(w, status)

			return
		}

		next.ServeHTTP(w, r)
	})
}

// writeDenied는 인증·권한·한도 거절을 JSON 오류 본문으로 쓴다. 429에는 Retry-After를 붙여 소비자가 본문 해석
// 실패와 한도 초과를 구분하고 재시도 시점을 알게 한다.
func (a *Authorizer) writeDenied(w http.ResponseWriter, status int) {
	if status == http.StatusTooManyRequests {
		var limiter *RateLimiter

		if a != nil {
			limiter = a.limiter
		}

		w.Header().Set("Retry-After", limiter.retryAfter())
	}

	writeError(w, status, http.StatusText(status))
}

func (r Role) Allows(required Role) bool {
	return r >= required
}

const (
	roleNameViewer   = "viewer"
	roleNameOperator = "operator"
)

func (r Role) String() string {
	switch r {
	case RoleViewer:
		return roleNameViewer
	case RoleOperator:
		return roleNameOperator
	case RoleAdmin:
		return "admin"
	default:
		return "unknown"
	}
}

func ParseRole(raw string) (Role, bool) {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case roleNameViewer:
		return RoleViewer, true
	case roleNameOperator:
		return RoleOperator, true
	case "admin":
		return RoleAdmin, true
	default:
		return 0, false
	}
}
