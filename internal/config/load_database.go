package config

import (
	"github.com/park285/shared-go/core/envutil"
)

func StateDBPathFromEnv() string {
	return envutil.String("STATE_DB_PATH", "")
}
