package app

import (
	"net"
	"strings"
	"testing"
)

func TestBuildIrisH3DialGuardIPv4LiteralAllowsAndDenies(t *testing.T) {
	t.Parallel()

	guard := buildIrisH3DialGuard(t.Context(), "https://192.0.2.10:31001", nil)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuard returned nil for IPv4 literal base URL")
	}

	if err := guard(net.ParseIP("192.0.2.10")); err != nil {
		t.Fatalf("guard denied allowed IP: %v", err)
	}

	if err := guard(net.IPv4(192, 0, 2, 10)); err != nil {
		t.Fatalf("guard denied allowed IP (4-byte form): %v", err)
	}

	err := guard(net.ParseIP("198.51.100.7"))
	if err == nil {
		t.Fatal("guard allowed disallowed IP")
	}

	if !strings.Contains(err.Error(), "198.51.100.7") {
		t.Fatalf("deny error missing denied IP: %v", err)
	}

	if !strings.Contains(err.Error(), "192.0.2.10") {
		t.Fatalf("deny error missing allowed set: %v", err)
	}
}

func TestBuildIrisH3DialGuardIPv6LiteralAllowsAndDenies(t *testing.T) {
	t.Parallel()

	guard := buildIrisH3DialGuard(t.Context(), "https://[2001:db8::1]:31001", nil)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuard returned nil for IPv6 literal base URL")
	}

	if err := guard(net.ParseIP("2001:db8::1")); err != nil {
		t.Fatalf("guard denied allowed IPv6: %v", err)
	}

	if err := guard(net.ParseIP("2001:db8::2")); err == nil {
		t.Fatal("guard allowed disallowed IPv6")
	}
}

func TestBuildIrisH3DialGuardEmptyBaseURLReturnsNil(t *testing.T) {
	t.Parallel()

	if guard := buildIrisH3DialGuard(t.Context(), "   ", nil); guard != nil {
		t.Fatal("buildIrisH3DialGuard returned non-nil for empty base URL")
	}
}

func TestBuildIrisH3DialGuardResolveFailureDeniesAll(t *testing.T) {
	t.Parallel()

	guard := buildIrisH3DialGuard(t.Context(), "https://iris-h3-guard.invalid:31001", nil)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuard returned nil for unresolvable host")
	}

	if err := guard(net.ParseIP("192.0.2.10")); err == nil {
		t.Fatal("guard allowed egress after base host resolution failed")
	}
}

func TestIrisH3IPAllowGuardMultipleAllowed(t *testing.T) {
	t.Parallel()

	guard := irisH3IPAllowGuard([]net.IP{
		net.ParseIP("192.0.2.10"),
		net.ParseIP("192.0.2.11"),
	})

	for _, ip := range []string{"192.0.2.10", "192.0.2.11"} {
		if err := guard(net.ParseIP(ip)); err != nil {
			t.Fatalf("guard denied allowed IP %s: %v", ip, err)
		}
	}

	if err := guard(net.ParseIP("192.0.2.12")); err == nil {
		t.Fatal("guard allowed IP outside allowed set")
	}
}
