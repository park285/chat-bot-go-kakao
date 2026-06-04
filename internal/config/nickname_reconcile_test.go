package config

import (
	"reflect"
	"testing"
)

func TestApplyBotIrisEnvConfigIgnoresRetiredNicknameReconcileEnv(t *testing.T) {
	cfg := &Config{}

	t.Setenv("NICKNAME_HISTORY_RECONCILE_INTERVAL", "1h")
	t.Setenv("NICKNAME_HISTORY_RECONCILE_ROOMS", "room-1, room-2 ,,room-3")

	applyBotIrisEnvConfig(cfg)

	if got := reflect.TypeFor[IrisConfig](); fieldExists(got, "NicknameReconcileInterval") || fieldExists(got, "NicknameReconcileRooms") {
		t.Fatalf("IrisConfig still exposes retired nickname reconcile fields: %s", got)
	}
}

func fieldExists(t reflect.Type, name string) bool {
	_, ok := t.FieldByName(name)

	return ok
}
