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

	"github.com/park285/shared-go/pkg/envutil"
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

func TestCollectionEnvFileLoadsSecureFile(t *testing.T) {
	for name, testCase := range collectionEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := writeSecretFile(t, t.TempDir(), "values", "alpha:1,beta:2", 0o640)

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

		want := envutil.List(key)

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

func TestMapOrSecretFileStrictParsing(t *testing.T) {
	const key = "CHATBOTGO_MAP_PARITY_PROBE"

	for _, sample := range envMapParsingSamples() {
		t.Run(sample.raw, func(t *testing.T) {
			t.Setenv(key, sample.raw)
			t.Setenv(key+"_FILE", "")

			got, err := mapOrSecretFile(key)

			if len(sample.wantErr) != 0 {
				assertErrorContainsAll(t, err, append([]string{"parse " + key}, sample.wantErr...)...)

				return
			}

			if err != nil {
				t.Fatalf("mapOrSecretFile(%q) error = %v", sample.raw, err)
			}

			want := envutil.Map(key)
			if !maps.Equal(got, want) {
				t.Fatalf("mapOrSecretFile(%q) = %#v, want envutil.Map parity %#v", sample.raw, got, want)
			}

			if (got == nil) != (want == nil) {
				t.Fatalf("mapOrSecretFile(%q) nil-ness = %v, want %v", sample.raw, got == nil, want == nil)
			}
		})
	}
}

func TestApplySharedAdminEnvConfigRejectsMalformedMapEntries(t *testing.T) {
	for _, key := range []string{envAdminUserRoles, envDesignatedUserNames, envNicknameHistoryDisplayLimits} {
		t.Run(key, func(t *testing.T) {
			t.Setenv(key, "room/user5")

			err := applySharedAdminEnvConfig(&Config{})
			assertErrorContainsAll(t, err, "parse "+key, "entry #1: missing ':' or '=' separator")
		})
	}
}

func TestPositiveIntMap(t *testing.T) {
	tests := []struct {
		name    string
		values  map[string]string
		want    map[string]int
		wantErr []string
	}{
		{name: "nil input stays nil"},
		{name: "empty input stays nil", values: map[string]string{}},
		{name: "positive entries", values: map[string]string{"room/user": " 5 ", "other": "12"}, want: map[string]int{"room/user": 5, "other": 12}},
		{name: "non-integer rejected", values: map[string]string{"room/user": "not-int"}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "zero rejected", values: map[string]string{"zero": "0"}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "negative rejected", values: map[string]string{"neg": "-1"}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "position follows sorted keys", values: map[string]string{"a": "5", "b": "x", "c": "1"}, wantErr: []string{"entry #2 of 3: value is not a positive integer"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			got, err := positiveIntMap(tc.values)

			if len(tc.wantErr) != 0 {
				assertErrorContainsAll(t, err, tc.wantErr...)

				return
			}

			if err != nil {
				t.Fatalf("positiveIntMap() error = %v", err)
			}

			if !maps.Equal(got, tc.want) {
				t.Fatalf("positiveIntMap() = %#v, want %#v", got, tc.want)
			}
		})
	}
}

func TestLoadSharedRoomDisplayEnvConfigRejectsInvalidNicknameHistoryDisplayLimits(t *testing.T) {
	tests := []struct {
		name  string
		value string
		wants []string
	}{
		{name: "non-integer", value: "room/user:5,ignored:not-int", wants: []string{"NICKNAME_HISTORY_DISPLAY_LIMITS", "entry #1 of 2: value is not a positive integer"}},
		{name: "zero", value: "room/user:5,zero:0", wants: []string{"NICKNAME_HISTORY_DISPLAY_LIMITS", "entry #2 of 2: value is not a positive integer"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv(envNicknameHistoryDisplayLimits, tc.value)

			_, err := loadSharedRoomDisplayEnvConfig()
			assertErrorContainsAll(t, err, tc.wants...)
		})
	}
}

func TestLoadSharedRoomDisplayEnvConfigUnsetNicknameHistoryDisplayLimitsStaysNil(t *testing.T) {
	t.Setenv(envNicknameHistoryDisplayLimits, "")

	acl, err := loadSharedRoomDisplayEnvConfig()
	if err != nil {
		t.Fatalf("loadSharedRoomDisplayEnvConfig() error = %v", err)
	}

	if acl.nicknameHistoryDisplayLimits != nil {
		t.Fatalf("nicknameHistoryDisplayLimits = %#v, want nil", acl.nicknameHistoryDisplayLimits)
	}
}

func TestMalformedMapEntryErrorsRedactEntryContent(t *testing.T) {
	const (
		roomID   = "18219201472247343"
		userID   = "5011091868391606111"
		nickname = "고슴도치"
		other    = "라쿤"
	)

	tests := []struct {
		name  string
		key   string
		value string
	}{
		{name: "designated missing separator", key: envDesignatedUserNames, value: roomID + "/" + userID + " " + nickname},
		{name: "designated empty value", key: envDesignatedUserNames, value: roomID + "/" + userID + "="},
		{name: "designated duplicate", key: envDesignatedUserNames, value: roomID + "/" + userID + "=" + nickname + "," + roomID + "/" + userID + "=" + other},
		{name: "roles missing separator", key: envAdminUserRoles, value: userID + " operator"},
		{name: "limits non-integer value", key: envNicknameHistoryDisplayLimits, value: roomID + "/" + userID + ":" + nickname},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv(tc.key, tc.value)

			err := applySharedAdminEnvConfig(&Config{})
			if err == nil {
				t.Fatalf("%s=%q loaded without error, want rejection", tc.key, tc.value)
			}

			for _, secret := range []string{roomID, userID, nickname, other} {
				if strings.Contains(err.Error(), secret) {
					t.Fatalf("%s error leaks entry content %q: %v", tc.key, secret, err)
				}
			}
		})
	}
}
