package migrations

import _ "embed"

const BaselineName = "0055_chatbotgo_baseline.sql"

//go:embed 0055_chatbotgo_baseline.sql
var Baseline string
