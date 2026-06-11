package app

import "testing"

func TestResolveQuotaMaxOpenConns(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name       string
		configured int
		want       int
	}{
		{"zero clamps to default", 0, defaultQuotaMaxOpenConns},
		{"negative clamps to default", -1, defaultQuotaMaxOpenConns},
		{"positive preserved", 6, 6},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := resolveQuotaMaxOpenConns(tc.configured); got != tc.want {
				t.Fatalf("resolveQuotaMaxOpenConns(%d) = %d, want %d", tc.configured, got, tc.want)
			}
		})
	}
}
