package config

func (c *Config) validateDrawWorkerPool() []string {
	profile := normalizeDrawWorkerProfile(c.DrawWorkerProfile)
	if profile.Version == 0 {
		profile.Version = defaultDrawWorkerProfileVersion
	}

	if profile.Validation.MinQueuePerWorker == 0 {
		profile.Validation.MinQueuePerWorker = defaultDrawQueueMinPerWorker
	}

	profile.DrawPool.Workers = c.DrawWorkers
	profile.DrawPool.QueueSize = c.DrawQueueSize

	return validateDrawWorkerProfile(profile, false)
}

func (c *Config) validateBotCaptureProducer() []string {
	var problems []string

	if !c.LongTermMemoryEnabled {
		return problems
	}

	problems = appendPositiveDuration(problems, int64(c.IndexingTimeout), "MEMORY_INDEX_TIMEOUT must be > 0")
	problems = appendMinInt(problems, c.MemoryIndexWorkers, 1, "MEMORY_INDEX_WORKERS must be >= 1")
	problems = appendMinInt(problems, c.MemoryIndexQueueSize, 1, "MEMORY_INDEX_QUEUE_SIZE must be >= 1")

	if c.MemoryIndexRateLimit < 0 {
		problems = append(problems, "MEMORY_INDEX_RATE_LIMIT must be >= 0")
	}

	problems = appendMinInt(problems, c.MemoryIndexRateBurst, 1, "MEMORY_INDEX_RATE_BURST must be >= 1")

	return problems
}
