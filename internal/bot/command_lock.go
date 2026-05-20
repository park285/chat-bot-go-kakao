package bot

import "time"

func (s *Service) askLockTimeout() time.Duration {
	lockTimeout := s.generationTimeout
	if s.streamGen != nil {
		lockTimeout = s.streamGenerationTimeout
	}

	return commandLockTimeout(s, lockTimeout)
}

func (s *Service) imageLockTimeout() time.Duration {
	return commandLockTimeout(s, s.imageVisionTimeout+s.generationTimeout)
}

func commandLockTimeout(s *Service, jobTimeout time.Duration) time.Duration {
	if jobTimeout <= 0 {
		jobTimeout = s.generationTimeout
	}

	maxJobTimeout := maxCommandJobTimeout(s)
	workers := max(s.commandWorkers, 1)
	queueSize := max(s.commandQueueSize, 0)

	queuedBatches := (queueSize + workers - 1) / workers

	return time.Duration(queuedBatches+2)*max(jobTimeout, maxJobTimeout) + userLockSlack
}

func maxCommandJobTimeout(s *Service) time.Duration {
	maxTimeout := max(s.generationTimeout, s.imageVisionTimeout+s.generationTimeout)
	if s.streamGen != nil {
		maxTimeout = max(maxTimeout, s.streamGenerationTimeout)
	}

	return maxTimeout
}
