package bot

import "context"

type inlineCommandJobsContextKey struct{}

func withInlineCommandJobs(ctx context.Context) context.Context {
	return context.WithValue(ctx, inlineCommandJobsContextKey{}, true)
}

func enqueueCommandJob(ctx context.Context, s *Service, meta *messageContext, release func(), run func(context.Context, *messageContext)) bool {
	if s == nil || s.commandPool == nil || run == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobCtx := withoutCancelWithRequestDeadlineValue(ctx)

	if s.inlineCommandJobs || inlineCommandJobs(ctx) {
		defer releaseCommandLock(release)

		run(jobCtx, jobMeta)

		return true
	}

	s.commandJobs.Add(1)

	if ok := s.commandPool.TrySubmit(func() {
		defer s.commandJobs.Done()
		defer releaseCommandLock(release)

		run(jobCtx, jobMeta)
	}); !ok {
		s.commandJobs.Done()

		return false
	}

	return true
}

func inlineCommandJobs(ctx context.Context) bool {
	inline, _ := ctx.Value(inlineCommandJobsContextKey{}).(bool)

	return inline
}

func releaseCommandLock(release func()) {
	if release != nil {
		release()
	}
}
