package config

import (
	"path/filepath"
	"slices"
	"strings"
	"testing"
)

func requireNoPartiallyAppliedCollections(t *testing.T, rejectedKey string, cfg *Config) {
	t.Helper()

	populated := make([]string, 0)

	for field, length := range map[string]int{
		"AdminUserIDs":                 len(cfg.AdminUserIDs),
		"AdminUserRoles":               len(cfg.AdminUserRoles),
		"AdminRoomIDs":                 len(cfg.AdminRoomIDs),
		"BannedUserIDs":                len(cfg.BannedUserIDs),
		"BannedRoomIDs":                len(cfg.BannedRoomIDs),
		"DesignatedUserNames":          len(cfg.DesignatedUserNames),
		"NicknameHistoryDisplayLimits": len(cfg.NicknameHistoryDisplayLimits),
		"ImageQuotaExemptRoomIDs":      len(cfg.ImageQuotaExemptRoomIDs),
		"ImageQuotaExemptUserIDs":      len(cfg.ImageQuotaExemptUserIDs),
		"HTTPTransports":               len(cfg.HTTPTransports),
	} {
		if length > 0 {
			populated = append(populated, field)
		}
	}

	if len(populated) > 0 {
		slices.Sort(populated)
		t.Fatalf("%s rejection left %v populated, want no partially applied config", rejectedKey, populated)
	}
}

// 5개 ACL 키가 먼저 성공하고 room display 키가 뒤에 실패하는 조합에서만 부분 적용이
// 드러난다. 키 하나만 세팅하는 케이스들은 나머지가 어차피 비어 있어 이 회귀를 못 잡는다.
func TestSharedAccessControlRejectionAppliesNoACLField(t *testing.T) {
	for _, failing := range []string{envDesignatedUserNames, envNicknameHistoryDisplayLimits} {
		t.Run(failing, func(t *testing.T) {
			for key, value := range map[string]string{
				envAdminUserIDs:   "admin-1,admin-2",
				envAdminUserRoles: "admin-1:admin",
				envAdminRoomIDs:   "room-1",
				envBannedUserIDs:  "banned-1",
				envBannedRoomIDs:  "banned-room-1",
			} {
				t.Setenv(key, value)
			}

			t.Setenv(failing, "")
			t.Setenv(failing+"_FILE", filepath.Join(t.TempDir(), "absent"))

			cfg := &Config{}

			err := applySharedAdminEnvConfig(cfg)
			if err == nil {
				t.Fatalf("%s_FILE pointing at a missing path loaded without error, want fail-closed rejection", failing)
			}

			if !strings.Contains(err.Error(), failing) {
				t.Fatalf("%s_FILE rejection error = %v, want error naming the env key", failing, err)
			}

			requireNoPartiallyAppliedCollections(t, failing, cfg)
		})
	}
}
