package config

func (c *Config) validateMemorySpecific() []string {
	if !c.LongTermMemoryEnabled {
		return nil
	}

	problems := make([]string, 0, 24)

	if !c.GuardEnabled {
		problems = append(problems, "GUARD_ENABLED must be true when LONG_TERM_MEMORY_ENABLED is true")
	}

	problems = append(problems, c.validateMemoryGemini()...)
	problems = append(problems, c.validateMemoryDatabase()...)
	problems = append(problems, c.validateMemorySearch()...)

	return problems
}

func (c *Config) validateMemoryGemini() []string {
	var problems []string

	problems = appendRequiredString(problems, c.GCPProject, "GCP_PROJECT is required")

	problems = appendRequiredString(problems, c.GeminiIndexModel, "MEMORY_INDEX_MODEL is required")

	return problems
}

func (c *Config) validateMemoryDatabase() []string {
	var problems []string

	problems = appendRequiredString(problems, c.DatabaseURL, "DATABASE_URL is required")

	problems = appendMinInt(problems, c.DatabaseMaxOpenConns, 1, "DATABASE_MAX_OPEN_CONNS must be >= 1")
	if c.DatabaseMaxIdleConns < 0 {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be >= 0")
	}

	if c.DatabaseMaxIdleConns > c.DatabaseMaxOpenConns {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be <= DATABASE_MAX_OPEN_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxLifetime), "DATABASE_CONN_MAX_LIFETIME must be > 0")
	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxIdleTime), "DATABASE_CONN_MAX_IDLE_TIME must be > 0")

	return problems
}

func (c *Config) validateMemorySearch() []string {
	var problems []string

	problems = appendMinInt(problems, c.MemoryTopK, 1, "MEMORY_TOP_K must be >= 1")

	problems = appendMinInt(problems, c.MemoryContextLimit, 1, "MEMORY_CONTEXT_LIMIT must be >= 1")
	if c.MemoryContextLimit > c.MemoryTopK {
		problems = append(problems, "MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K")
	}

	return problems
}
