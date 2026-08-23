package admin

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"
)

const (
	testAdminID      = "admin-1"
	testRoleViewer   = "viewer"
	testRoleOperator = "operator"
)

func TestAuthorizerRoleOverrideAndWrap(t *testing.T) {
	t.Parallel()

	authorizer := NewAuthorizer("secret", []string{"viewer-1", "operator-1", testAdminID}, map[string]string{
		"viewer-1":   testRoleViewer,
		"operator-1": testRoleOperator,
	}, httputil.NewFixedWindowRateLimiter(10, time.Minute, httputil.FixedWindowOptions{}))

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", http.NoBody)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, "viewer-1")

	if principal, status, ok := authorizer.Authorize(req, RoleOperator); ok || status != http.StatusForbidden || principal.Role != RoleViewer {
		t.Fatalf("Authorize(viewer reset) = (%+v,%d,%t)", principal, status, ok)
	}

	req.Header.Set(HeaderAdminUserID, "operator-1")

	if principal, status, ok := authorizer.Authorize(req, RoleOperator); !ok || status != 0 || principal.Role != RoleOperator {
		t.Fatalf("Authorize(operator reset) = (%+v,%d,%t)", principal, status, ok)
	}

	req.Header.Set(HeaderAdminUserID, testAdminID)

	if principal, status, ok := authorizer.Authorize(req, RoleAdmin); !ok || status != 0 || principal.Role != RoleAdmin {
		t.Fatalf("Authorize(admin migrate) = (%+v,%d,%t)", principal, status, ok)
	}
}

func TestParseRole(t *testing.T) {
	t.Parallel()

	tests := []struct {
		raw      string
		wantRole Role
		wantOK   bool
	}{
		{raw: testRoleViewer, wantRole: RoleViewer, wantOK: true},
		{raw: testRoleOperator, wantRole: RoleOperator, wantOK: true},
		{raw: "admin", wantRole: RoleAdmin, wantOK: true},
		{raw: "unknown", wantOK: false},
	}

	for _, tt := range tests {
		t.Run(tt.raw, func(t *testing.T) {
			t.Parallel()

			got, ok := ParseRole(tt.raw)
			if got != tt.wantRole || ok != tt.wantOK {
				t.Fatalf("ParseRole(%q) = (%v,%t), want (%v,%t)", tt.raw, got, ok, tt.wantRole, tt.wantOK)
			}
		})
	}
}

func TestAuthorizerAuthorizeUser(t *testing.T) {
	t.Parallel()

	authorizer := NewAuthorizer("secret", []string{"viewer-1", "operator-1"}, map[string]string{
		"viewer-1":   testRoleViewer,
		"operator-1": testRoleOperator,
	}, httputil.NewFixedWindowRateLimiter(10, time.Minute, httputil.FixedWindowOptions{}))

	if principal, status, ok := authorizer.AuthorizeUser("viewer-1", RoleViewer); !ok || status != 0 || principal.Role != RoleViewer {
		t.Fatalf("AuthorizeUser(viewer) = (%+v,%d,%t)", principal, status, ok)
	}

	if principal, status, ok := authorizer.AuthorizeUser("viewer-1", RoleOperator); ok || status != http.StatusForbidden || principal.Role != RoleViewer {
		t.Fatalf("AuthorizeUser(viewer denied) = (%+v,%d,%t)", principal, status, ok)
	}

	if _, status, ok := authorizer.AuthorizeUser("missing", RoleViewer); ok || status != http.StatusForbidden {
		t.Fatalf("AuthorizeUser(missing) status=%d ok=%t", status, ok)
	}
}
