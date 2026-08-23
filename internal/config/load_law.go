package config

import (
	"strings"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

func applyLawBotEnvConfig(cfg *Config) {
	cfg.LawBotBeopmangURL = envutil.String("LAW_BOT_BEOPMANG_URL", "https://api.beopmang.org/api/v4")
	cfg.LawBotMaxArticles = envutil.Int("LAW_BOT_MAX_ARTICLES", 30)
	cfg.LawBotMaxCases = envutil.Int("LAW_BOT_MAX_CASES", 3)
	cfg.LawIndexDir = envutil.String("LAW_INDEX_DIR", "configs/law-index")
}

func (c *Config) validateBotLawIndex() []string {
	if strings.TrimSpace(c.LawBotBeopmangURL) == "" {
		return nil
	}

	return appendRequiredString(nil, strings.TrimSpace(c.LawIndexDir), "LAW_INDEX_DIR is required when LAW_BOT_BEOPMANG_URL is set")
}
