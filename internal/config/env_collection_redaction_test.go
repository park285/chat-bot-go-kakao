package config

import (
	"maps"
	"slices"
	"strings"
	"testing"
)

func TestPositiveIntMap(t *testing.T) {
	tests := []struct {
		name    string
		entries []envMapEntry
		want    map[string]int
		wantErr []string
	}{
		{name: "nil input stays nil"},
		{name: "empty input stays nil", entries: []envMapEntry{}},
		{name: "positive entries", entries: []envMapEntry{{key: "room/user", value: " 5 "}, {key: "other", value: "12"}}, want: map[string]int{"room/user": 5, "other": 12}},
		{name: "non-integer rejected", entries: []envMapEntry{{key: "room/user", value: "not-int"}}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "zero rejected", entries: []envMapEntry{{key: "zero", value: "0"}}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "negative rejected", entries: []envMapEntry{{key: "neg", value: "-1"}}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "position follows input order not sorted keys", entries: []envMapEntry{{key: "c", value: "5"}, {key: "a", value: "x"}, {key: "b", value: "1"}}, wantErr: []string{"entry #2 of 3: value is not a positive integer"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			got, err := positiveIntMap(tc.entries)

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
		{name: "non-integer", value: "room/user:5,room/ignored:not-int", wants: []string{envNicknameHistoryDisplayLimits, "entry #2 of 2: value is not a positive integer"}},
		{name: "zero", value: "room/user:5,room/zero:0", wants: []string{envNicknameHistoryDisplayLimits, "entry #2 of 2: value is not a positive integer"}},
		{name: "input order wins over sorted order", value: "room/zeta:5,room/alpha:0,room/mid:3", wants: []string{envNicknameHistoryDisplayLimits, "entry #2 of 3: value is not a positive integer"}},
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

func TestAdminRoleProblemsRedactUserIDs(t *testing.T) {
	t.Parallel()

	const (
		knownUserID   = "5011091868391606111"
		unknownUserID = "18219201472247343"
	)

	cfg := newValidConfig()

	cfg.AdminUserIDs = []string{knownUserID}
	cfg.AdminUserRoles = map[string]string{knownUserID: "super", unknownUserID: "operator"}

	err := cfg.Validate()
	if err == nil {
		t.Fatal("Validate() = nil, want ADMIN_USER_ROLES problems")
	}

	assertErrorContainsAll(t, err,
		"ADMIN_USER_ROLES: 1 entry with a role outside viewer, operator, admin",
		"ADMIN_USER_ROLES: 1 entry with a userId absent from ADMIN_USER_IDS",
	)

	for _, id := range []string{knownUserID, unknownUserID} {
		if strings.Contains(err.Error(), id) {
			t.Fatalf("ADMIN_USER_ROLES problem leaks user id %q: %v", id, err)
		}
	}

	plural := appendAdminRoleProblems(nil, nil, map[string]string{"a": "super", "b": "root", "c": "operator", "d": "admin"})
	if !slices.Equal(plural, []string{
		"ADMIN_USER_ROLES: 2 entries with a role outside viewer, operator, admin",
		"ADMIN_USER_ROLES: 2 entries with a userId absent from ADMIN_USER_IDS",
	}) {
		t.Fatalf("appendAdminRoleProblems() = %#v", plural)
	}
}

// TestLoadSharedRoomDisplayEnvConfigRejectsLegacyGlobalKeys는 방 격리 전 전역 형식(userID:name) 항목을 조용히 버리지 않고
// config 로드 오류로 거절하는지 고정한다. 오류에는 식별자를 싣지 않는다.
func TestLoadSharedRoomDisplayEnvConfigRejectsLegacyGlobalKeys(t *testing.T) {
	tests := []struct {
		name  string
		key   string
		value string
		wants []string
	}{
		{name: "designated global key", key: envDesignatedUserNames, value: "901/902:철수,legacy-user-sentinel:영희", wants: []string{envDesignatedUserNames, "1 of 2 entries are not roomID/userID keys"}},
		{name: "designated empty room", key: envDesignatedUserNames, value: "/legacy-user-sentinel:영희", wants: []string{envDesignatedUserNames, "1 of 1 entries are not roomID/userID keys"}},
		{name: "nickname limit global key", key: envNicknameHistoryDisplayLimits, value: "901/902:5,legacy-user-sentinel:3", wants: []string{envNicknameHistoryDisplayLimits, "entry #2 of 2: key is not roomID/userID"}},
		{name: "nickname limit empty user", key: envNicknameHistoryDisplayLimits, value: "901/:3", wants: []string{envNicknameHistoryDisplayLimits, "entry #1 of 1: key is not roomID/userID"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv(envDesignatedUserNames, "")
			t.Setenv(envNicknameHistoryDisplayLimits, "")
			t.Setenv(tc.key, tc.value)

			_, err := loadSharedRoomDisplayEnvConfig()
			assertErrorContainsAll(t, err, tc.wants...)

			if strings.Contains(err.Error(), "legacy-user-sentinel") {
				t.Fatalf("loadSharedRoomDisplayEnvConfig() error exposes identifier: %v", err)
			}
		})
	}
}
