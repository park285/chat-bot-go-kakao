package runtimekit

import (
	"strings"
	"testing"
)

func TestNewValkeyClientRejectsInvalidURL(t *testing.T) {
	t.Parallel()

	_, err := NewValkeyClient("://bad", true)
	if err == nil || !strings.Contains(err.Error(), "parse valkey url") {
		t.Fatalf("NewValkeyClient() error = %v", err)
	}
}

func TestValkeyAddressAndServerName(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name           string
		host           string
		wantAddr       string
		wantServerName string
	}{
		{name: "hostname default port", host: testComponentValkey, wantAddr: "valkey:6379", wantServerName: testComponentValkey},
		{name: "hostname explicit port", host: "valkey:6380", wantAddr: "valkey:6380", wantServerName: testComponentValkey},
		{name: "ipv4 default port", host: "127.0.0.1", wantAddr: "127.0.0.1:6379", wantServerName: "127.0.0.1"},
		{name: "ipv6 default port", host: "[::1]", wantAddr: "[::1]:6379", wantServerName: "::1"},
		{name: "ipv6 explicit port", host: "[::1]:6380", wantAddr: "[::1]:6380", wantServerName: "::1"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			gotAddr, gotServerName, err := valkeyAddressAndServerName(tt.host)
			if err != nil {
				t.Fatalf("valkeyAddressAndServerName(%q) error = %v", tt.host, err)
			}

			if gotAddr != tt.wantAddr || gotServerName != tt.wantServerName {
				t.Fatalf("valkeyAddressAndServerName(%q) = (%q, %q), want (%q, %q)", tt.host, gotAddr, gotServerName, tt.wantAddr, tt.wantServerName)
			}
		})
	}
}
