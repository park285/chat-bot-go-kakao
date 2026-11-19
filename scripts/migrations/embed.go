package migrations

import "embed"

const BaselineName = "0055_chatbotgo_baseline.sql"

//go:embed manifest.txt *.sql
var FS embed.FS
