package admin

import (
	"net/http"
	"strings"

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

type Authorizer struct {
	token   string
	users   map[string]Role
	limiter *httputil.FixedWindowRateLimiter
}

func NewAuthorizer(token string, allowedUserIDs []string, roleOverrides map[string]string, limiter *httputil.FixedWindowRateLimiter) *Authorizer {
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

	if a.limiter != nil && !a.limiter.Allow(userID) {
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
			w.WriteHeader(status)

			return
		}

		next.ServeHTTP(w, r)
	})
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
