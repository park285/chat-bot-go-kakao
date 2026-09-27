package config

import (
	"maps"
	"os"
	"path/filepath"
	"slices"
	"strings"
	"syscall"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

const (
	envAdminUserIDs                 = "ADMIN_USER_IDS"
	envAdminUserRoles               = "ADMIN_USER_ROLES"
	envAdminRoomIDs                 = "ADMIN_ROOM_IDS"
	envBannedUserIDs                = "BANNED_USER_IDS"
	envBannedRoomIDs                = "BANNED_ROOM_IDS"
	envDesignatedUserNames          = "DESIGNATED_USER_NAMES"
	envNicknameHistoryDisplayLimits = "NICKNAME_HISTORY_DISPLAY_LIMITS"
)

type collectionEnvCase struct {
	envKey   string
	fallback string
	apply    func(*Config) error
	list     func(*Config) []string
	pairs    func(*Config) map[string]string
}

func collectionEnvCases() map[string]collectionEnvCase {
	return map[string]collectionEnvCase{
		envAdminUserIDs: {
			envKey: envAdminUserIDs,
			apply:  applySharedAdminEnvConfig,
			list:   func(cfg *Config) []string { return cfg.AdminUserIDs },
		},
		envAdminRoomIDs: {
			envKey: envAdminRoomIDs,
			apply:  applySharedAdminEnvConfig,
			list:   func(cfg *Config) []string { return cfg.AdminRoomIDs },
		},
		envBannedUserIDs: {
			envKey: envBannedUserIDs,
			apply:  applySharedAdminEnvConfig,
			list:   func(cfg *Config) []string { return cfg.BannedUserIDs },
		},
		envBannedRoomIDs: {
			envKey: envBannedRoomIDs,
			apply:  applySharedAdminEnvConfig,
			list:   func(cfg *Config) []string { return cfg.BannedRoomIDs },
		},
		"IMAGE_QUOTA_EXEMPT_ROOM_IDS": {
			envKey: "IMAGE_QUOTA_EXEMPT_ROOM_IDS",
			apply:  applyBotImageEnvConfig,
			list:   func(cfg *Config) []string { return cfg.ImageQuotaExemptRoomIDs },
		},
		"IMAGE_QUOTA_EXEMPT_USER_IDS": {
			envKey: "IMAGE_QUOTA_EXEMPT_USER_IDS",
			apply:  applyBotImageEnvConfig,
			list:   func(cfg *Config) []string { return cfg.ImageQuotaExemptUserIDs },
		},
		"CHATBOTGO_HTTP_TRANSPORTS": {
			envKey:   "CHATBOTGO_HTTP_TRANSPORTS",
			fallback: "h3",
			apply:    applyBotHTTPTransportEnvConfig,
			list:     func(cfg *Config) []string { return cfg.HTTPTransports },
		},
		envAdminUserRoles: {
			envKey: envAdminUserRoles,
			apply:  applySharedAdminEnvConfig,
			pairs:  func(cfg *Config) map[string]string { return cfg.AdminUserRoles },
		},
		envDesignatedUserNames: {
			envKey: envDesignatedUserNames,
			apply:  applySharedAdminEnvConfig,
			pairs:  func(cfg *Config) map[string]string { return cfg.DesignatedUserNames },
		},
		envNicknameHistoryDisplayLimits: {
			envKey: envNicknameHistoryDisplayLimits,
			apply:  applySharedAdminEnvConfig,
			pairs:  nil,
		},
	}
}

func (c collectionEnvCase) isEmpty(cfg *Config) bool {
	switch {
	case c.list != nil:
		return len(c.list(cfg)) == 0
	case c.pairs != nil:
		return len(c.pairs(cfg)) == 0
	default:
		return len(cfg.NicknameHistoryDisplayLimits) == 0
	}
}

func requireCollectionEnvRejected(t *testing.T, testCase collectionEnvCase, path string) {
	t.Helper()

	t.Setenv(testCase.envKey, "")
	t.Setenv(testCase.envKey+"_FILE", path)

	cfg := &Config{}

	err := testCase.apply(cfg)
	if err == nil {
		t.Fatalf("%s_FILE=%q loaded without error, want fail-closed rejection", testCase.envKey, path)
	}

	if !strings.Contains(err.Error(), testCase.envKey) {
		t.Fatalf("%s_FILE rejection error = %v, want error naming the env key", testCase.envKey, err)
	}

	if !testCase.isEmpty(cfg) {
		t.Fatalf("%s stayed populated after rejection, want an empty field", testCase.envKey)
	}

	requireNoPartiallyAppliedCollections(t, testCase.envKey, cfg)
}

func TestCollectionEnvFileRejectsUnsafePaths(t *testing.T) {
	for name, testCase := range collectionEnvCases() {
		t.Run(name, func(t *testing.T) {
			dir := t.TempDir()
			target := writeSecretFile(t, dir, "target", "alpha", 0o600)
			link := filepath.Join(dir, "link")

			if err := os.Symlink(target, link); err != nil {
				t.Fatalf("symlink: %v", err)
			}

			for mode, path := range map[string]string{
				"symlink":        link,
				"world-readable": writeSecretFile(t, dir, "world", "alpha", 0o644),
				"group-writable": writeSecretFile(t, dir, "group", "alpha", 0o660),
				"missing":        filepath.Join(dir, "absent"),
				"directory":      dir,
				"empty":          writeSecretFile(t, dir, "empty", "  \n", 0o600),
			} {
				t.Run(mode, func(t *testing.T) {
					requireCollectionEnvRejected(t, testCase, path)
				})
			}
		})
	}
}

func TestCollectionEnvFileRejectsFIFOWithoutBlocking(t *testing.T) {
	for name, testCase := range collectionEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := filepath.Join(t.TempDir(), "fifo")
			if err := syscall.Mkfifo(path, 0o600); err != nil {
				t.Fatalf("mkfifo: %v", err)
			}

			t.Setenv(testCase.envKey, "")
			t.Setenv(testCase.envKey+"_FILE", path)

			cfg := &Config{}
			loaded := make(chan error, 1)

			go func() { loaded <- testCase.apply(cfg) }()

			select {
			case err := <-loaded:
				if err == nil {
					t.Fatalf("%s_FILE FIFO loaded without error, want fail-closed rejection", testCase.envKey)
				}
			case <-time.After(fifoRejectionBudget):
				t.Fatalf("%s_FILE FIFO load blocked for %v, want immediate rejection", testCase.envKey, fifoRejectionBudget)
			}
		})
	}
}

// 방별 표시 설정(DESIGNATED_USER_NAMES·NICKNAME_HISTORY_DISPLAY_LIMITS)은 roomID/userID key만 받으므로 공통 표본도
// 그 형식을 쓴다. 다른 collection에는 '/'가 든 일반 문자열이다.
func TestCollectionEnvFileLoadsSecureFile(t *testing.T) {
	for name, testCase := range collectionEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := writeSecretFile(t, t.TempDir(), "values", "r/alpha:1,r/beta:2", 0o640)

			t.Setenv(testCase.envKey, "")
			t.Setenv(testCase.envKey+"_FILE", path)

			cfg := &Config{}
			if err := testCase.apply(cfg); err != nil {
				t.Fatalf("%s_FILE load error = %v", testCase.envKey, err)
			}

			if testCase.isEmpty(cfg) {
				t.Fatalf("%s stayed empty for a readable secure file", testCase.envKey)
			}
		})
	}
}

func TestCollectionInlineValueTakesPrecedenceOverFile(t *testing.T) {
	for name, testCase := range collectionEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := writeSecretFile(t, t.TempDir(), "values", "r/file:2", 0o600)

			t.Setenv(testCase.envKey, "r/inline:1")
			t.Setenv(testCase.envKey+"_FILE", path)

			cfg := &Config{}
			if err := testCase.apply(cfg); err != nil {
				t.Fatalf("%s inline load error = %v", testCase.envKey, err)
			}

			switch {
			case testCase.list != nil:
				if !slices.Equal(testCase.list(cfg), []string{"r/inline:1"}) {
					t.Fatalf("%s = %#v, want inline value", testCase.envKey, testCase.list(cfg))
				}
			case testCase.pairs != nil:
				if !maps.Equal(testCase.pairs(cfg), map[string]string{"r/inline": "1"}) {
					t.Fatalf("%s = %#v, want inline map", testCase.envKey, testCase.pairs(cfg))
				}
			default:
				if !maps.Equal(cfg.NicknameHistoryDisplayLimits, map[string]int{"r/inline": 1}) {
					t.Fatalf("%s = %#v, want inline typed map", testCase.envKey, cfg.NicknameHistoryDisplayLimits)
				}
			}
		})
	}
}

func TestCollectionEnvUnsetKeepsFallbackOnly(t *testing.T) {
	for name, testCase := range collectionEnvCases() {
		t.Run(name, func(t *testing.T) {
			t.Setenv(testCase.envKey, "")
			t.Setenv(testCase.envKey+"_FILE", "")

			cfg := &Config{}
			if err := testCase.apply(cfg); err != nil {
				t.Fatalf("%s unset load error = %v", testCase.envKey, err)
			}

			if testCase.fallback == "" && !testCase.isEmpty(cfg) {
				t.Fatalf("%s populated while unset, want empty", testCase.envKey)
			}

			if testCase.fallback != "" && !slices.Equal(testCase.list(cfg), []string{testCase.fallback}) {
				t.Fatalf("%s = %#v, want fallback %q", testCase.envKey, testCase.list(cfg), testCase.fallback)
			}
		})
	}
}

func envCollectionParsingSamples() []string {
	return []string{
		"",
		"   ",
		"alpha",
		"alpha,beta,gamma",
		"  alpha , beta ,, gamma  ",
		"alpha\nbeta\tgamma delta",
		"alpha\r\nbeta",
		"alpha,alpha,beta",
		", , ,",
		"\v",
		"alpha \vbeta",
		"alpha beta",
		"alpha:1,beta=2",
		" alpha : 1 , beta = 2 ",
		"alpha:1 beta:2",
		"alpha:1,alpha:2",
		"alpha:,:1,alpha",
		"alpha:1\nbeta:2",
		":",
		"=x",
	}
}

func TestListOrSecretFileMatchesEnvutilListSemantics(t *testing.T) {
	const key = "CHATBOTGO_LIST_PARITY_PROBE"

	for _, sample := range envCollectionParsingSamples() {
		t.Setenv(key, sample)
		t.Setenv(key+"_FILE", "")

		want, wantErr := envutil.List(key)
		if wantErr != nil {
			t.Fatalf("envutil.List(%q) error = %v", sample, wantErr)
		}

		got, err := listOrSecretFile(key, "")
		if err != nil {
			t.Fatalf("listOrSecretFile(%q) error = %v", sample, err)
		}

		if !slices.Equal(got, want) {
			t.Fatalf("listOrSecretFile(%q) = %#v, want envutil.List parity %#v", sample, got, want)
		}

		if (got == nil) != (want == nil) {
			t.Fatalf("listOrSecretFile(%q) nil-ness = %v, want %v", sample, got == nil, want == nil)
		}
	}
}

type envMapParsingSample struct {
	raw     string
	wantErr []string
}

func envMapParsingSamples() []envMapParsingSample {
	return []envMapParsingSample{
		{raw: ""},
		{raw: " \t "},
		{raw: ", , ,"},
		{raw: "\v"},
		{raw: "alpha:1,beta=2"},
		{raw: " alpha : 1 , beta = 2 "},
		{raw: "alpha:1 beta:2"},
		{raw: "alpha:1\nbeta:2"},
		{raw: "alpha", wantErr: []string{"entry #1: missing ':' or '=' separator"}},
		{raw: "alpha,beta,gamma", wantErr: []string{"entry #1: missing ':' or '=' separator"}},
		{raw: "alpha:1,beta", wantErr: []string{"entry #2: missing ':' or '=' separator"}},
		{raw: "alpha:1,,beta:2,\n,beta:3", wantErr: []string{"entry #3: duplicate key of entry #2"}},
		{raw: "alpha:1,alpha:2", wantErr: []string{"entry #2: duplicate key of entry #1"}},
		{raw: "alpha:,:1,alpha", wantErr: []string{"entry #1: empty value"}},
		{raw: ":", wantErr: []string{"entry #1: empty key"}},
		{raw: ":1", wantErr: []string{"entry #1: empty key"}},
		{raw: "=x", wantErr: []string{"entry #1: empty key"}},
		{raw: "alpha:", wantErr: []string{"entry #1: empty value"}},
	}
}

func TestOrderedMapEntriesOrSecretFileStrictParsing(t *testing.T) {
	const key = "CHATBOTGO_MAP_PARITY_PROBE"

	for _, sample := range envMapParsingSamples() {
		t.Run(sample.raw, func(t *testing.T) {
			t.Setenv(key, sample.raw)
			t.Setenv(key+"_FILE", "")

			got, err := orderedMapEntriesOrSecretFile(key)

			if len(sample.wantErr) != 0 {
				assertErrorContainsAll(t, err, append([]string{"parse " + key}, sample.wantErr...)...)

				return
			}

			if err != nil {
				t.Fatalf("orderedMapEntriesOrSecretFile(%q) error = %v", sample.raw, err)
			}

			want, wantErr := envutil.Map(key)
			if wantErr != nil {
				t.Fatalf("envutil.Map(%q) error = %v", sample.raw, wantErr)
			}

			gotMap := envMapEntriesToMap(got)
			if !maps.Equal(gotMap, want) {
				t.Fatalf("orderedMapEntriesOrSecretFile(%q) = %#v, want envutil.Map parity %#v", sample.raw, got, want)
			}

			if (gotMap == nil) != (want == nil) {
				t.Fatalf("orderedMapEntriesOrSecretFile(%q) nil-ness = %v, want %v", sample.raw, gotMap == nil, want == nil)
			}
		})
	}
}

func TestUnorderedCollectionMapsMatchEnvutilSemantics(t *testing.T) {
	tests := []struct {
		key     string
		get     func(sharedAccessControlConfig) map[string]string
		samples []string
	}{
		{
			key:     envAdminUserRoles,
			get:     func(acl sharedAccessControlConfig) map[string]string { return acl.adminUserRoles },
			samples: []string{"", "alpha:1,beta=2", " alpha : 1 , beta = 2 ", "alpha:1\nbeta:2", "alpha:1,alpha:2"},
		},
		{
			// DESIGNATED_USER_NAMES는 roomID/userID key만 받으므로 같은 파싱 표본을 그 형식으로 쓴다.
			key:     envDesignatedUserNames,
			get:     func(acl sharedAccessControlConfig) map[string]string { return acl.designatedUserNames },
			samples: []string{"", "r/alpha:1,r/beta=2", " r/alpha : 1 , r/beta = 2 ", "r/alpha:1\nr/beta:2", "r/alpha:1,r/alpha:2"},
		},
	}

	for _, test := range tests {
		t.Run(test.key, func(t *testing.T) {
			for _, collection := range collectionEnvCases() {
				t.Setenv(collection.envKey, "")
				t.Setenv(collection.envKey+"_FILE", "")
			}

			for _, sample := range test.samples {
				t.Setenv(test.key, sample)

				want, wantErr := envutil.Map(test.key)
				got, gotErr := loadSharedAccessControlEnvConfig()

				if (gotErr != nil) != (wantErr != nil) {
					t.Fatalf("%s=%q error = %v, want envutil.Map error = %v", test.key, sample, gotErr, wantErr)
				}

				if gotErr == nil && !maps.Equal(test.get(got), want) {
					t.Fatalf("%s=%q map = %#v, want envutil.Map parity %#v", test.key, sample, test.get(got), want)
				}
			}
		})
	}
}

func envMapEntriesToMap(entries []envMapEntry) map[string]string {
	if len(entries) == 0 {
		return nil
	}

	out := make(map[string]string, len(entries))
	for _, entry := range entries {
		out[entry.key] = entry.value
	}

	return out
}

func TestApplySharedAdminEnvConfigRejectsMalformedMapEntries(t *testing.T) {
	for _, key := range []string{envAdminUserRoles, envDesignatedUserNames, envNicknameHistoryDisplayLimits} {
		t.Run(key, func(t *testing.T) {
			t.Setenv(key, "room/user5")

			err := applySharedAdminEnvConfig(&Config{})

			if key == envNicknameHistoryDisplayLimits {
				assertErrorContainsAll(t, err, "parse "+key, "entry #1: missing ':' or '=' separator")
			} else {
				assertErrorContainsAll(t, err, "invalid map env "+key+" entry #1")
			}
		})
	}
}
