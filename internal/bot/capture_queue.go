package bot

type captureTaskQueue interface {
	TrySubmit(task func()) bool
	StopAndWait()
}
