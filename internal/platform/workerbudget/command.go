// Package workerbudget은 worker, provider, cleanup 계층이 공유하는 timeout 계약을 계산한다.
package workerbudget

import (
	"fmt"
	"time"
)

const (
	maxDuration = time.Duration(1<<63 - 1)
	// QuotaReleaseTimeout은 취소 뒤에도 실행하는 quota 반환의 최대 수명이다.
	QuotaReleaseTimeout            = 3 * time.Second
	MaxReferencedImageCount        = 10
	ReferencedImageDownloadTimeout = 15 * time.Second
	ReferencedImageDownloadBudget  = 30 * time.Second
	ImageCommandExecutionMargin    = 15 * time.Second
)

// AskTimeoutBudget은 provider stream과 terminal cleanup을 모두 포함하는 command ask 예산이다.
type AskTimeoutBudget struct {
	StreamTimeout    time.Duration
	CleanupTimeout   time.Duration
	GroundingTimeout time.Duration
	Minimum          time.Duration
}

// ImageTimeoutBudget은 참조 이미지 순차 download와 vision provider 호출을 포함하는 command image 실행 예산이다.
// Managed finalizer cleanup은 callback 시작 시점에 별도 context를 받으므로 이 예산에 중복 포함하지 않는다.
type ImageTimeoutBudget struct {
	ImageCount      int
	DownloadTimeout time.Duration
	DownloadBudget  time.Duration
	VisionTimeout   time.Duration
	ExecutionMargin time.Duration
	Minimum         time.Duration
}

// CalculateAskTimeoutBudget은 command ask worker가 가져야 할 최소 timeout을 계산한다.
// 덧셈이 time.Duration으로 표현되지 않으면 포화시키지 않고 오류를 반환한다.
func CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout, groundingTimeout time.Duration) (AskTimeoutBudget, error) {
	if streamTimeout <= 0 {
		return AskTimeoutBudget{}, fmt.Errorf("CLIPROXY_STREAM_TIMEOUT must be positive: %s", streamTimeout)
	}

	if cleanupTimeout <= 0 {
		return AskTimeoutBudget{}, fmt.Errorf("command.cleanup_timeout_ms must be positive: %s", cleanupTimeout)
	}

	if groundingTimeout < 0 {
		return AskTimeoutBudget{}, fmt.Errorf("WEB_SEARCH_GROUNDING_TIMEOUT must not be negative: %s", groundingTimeout)
	}

	if streamTimeout > maxDuration-cleanupTimeout || groundingTimeout > maxDuration-cleanupTimeout-streamTimeout {
		return AskTimeoutBudget{}, fmt.Errorf(
			"command ask timeout budget overflows time.Duration: CLIPROXY_STREAM_TIMEOUT=%s command.cleanup_timeout_ms=%s WEB_SEARCH_GROUNDING_TIMEOUT=%s",
			streamTimeout,
			cleanupTimeout,
			groundingTimeout,
		)
	}

	return AskTimeoutBudget{
		StreamTimeout:    streamTimeout,
		CleanupTimeout:   cleanupTimeout,
		GroundingTimeout: groundingTimeout,
		Minimum:          streamTimeout + cleanupTimeout + groundingTimeout,
	}, nil
}

// ValidateAskTimeout은 명시적 ask timeout이 provider와 cleanup 예산을 모두 포함하는지 검증한다.
func ValidateAskTimeout(askTimeout, streamTimeout, cleanupTimeout, groundingTimeout time.Duration) error {
	budget, err := CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout, groundingTimeout)
	if err != nil {
		return fmt.Errorf("calculate command ask timeout budget: %w", err)
	}

	if askTimeout <= 0 {
		return fmt.Errorf(
			"command.ask_timeout_ms must be positive; actual=%d",
			millisecondsCeil64(askTimeout),
		)
	}

	if askTimeout >= budget.Minimum {
		return nil
	}

	if budget.GroundingTimeout > 0 {
		return fmt.Errorf(
			"command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms + WEB_SEARCH_GROUNDING_TIMEOUT; actual=%d required=%d (CLIPROXY_STREAM_TIMEOUT=%d + command.cleanup_timeout_ms=%d + WEB_SEARCH_GROUNDING_TIMEOUT=%d)",
			millisecondsCeil64(askTimeout),
			millisecondsCeil64(budget.Minimum),
			millisecondsCeil64(budget.StreamTimeout),
			millisecondsCeil64(budget.CleanupTimeout),
			millisecondsCeil64(budget.GroundingTimeout),
		)
	}

	return fmt.Errorf(
		"command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms; actual=%d required=%d (CLIPROXY_STREAM_TIMEOUT=%d + command.cleanup_timeout_ms=%d)",
		millisecondsCeil64(askTimeout),
		millisecondsCeil64(budget.Minimum),
		millisecondsCeil64(budget.StreamTimeout),
		millisecondsCeil64(budget.CleanupTimeout),
	)
}

// CalculateImageTimeoutBudget은 command image worker가 가져야 할 최소 실행 timeout을 계산한다.
func CalculateImageTimeoutBudget(imageCount int, downloadTimeout, visionTimeout time.Duration) (ImageTimeoutBudget, error) {
	if imageCount < 1 {
		return ImageTimeoutBudget{}, fmt.Errorf("referenced image count must be positive: %d", imageCount)
	}

	if imageCount > MaxReferencedImageCount {
		return ImageTimeoutBudget{}, fmt.Errorf("referenced image count exceeds maximum: actual=%d maximum=%d", imageCount, MaxReferencedImageCount)
	}

	if downloadTimeout <= 0 {
		return ImageTimeoutBudget{}, fmt.Errorf("image download timeout must be positive: %s", downloadTimeout)
	}

	if visionTimeout <= 0 {
		return ImageTimeoutBudget{}, fmt.Errorf("IMAGE_VISION_TIMEOUT must be positive: %s", visionTimeout)
	}

	if downloadTimeout > maxDuration/time.Duration(imageCount) {
		return ImageTimeoutBudget{}, fmt.Errorf(
			"command image download budget overflows time.Duration: image_count=%d image_download_timeout=%s",
			imageCount,
			downloadTimeout,
		)
	}

	downloadBudget := min(time.Duration(int64(downloadTimeout)*int64(imageCount)), ReferencedImageDownloadBudget)

	if visionTimeout > maxDuration-downloadBudget || ImageCommandExecutionMargin > maxDuration-downloadBudget-visionTimeout {
		return ImageTimeoutBudget{}, fmt.Errorf(
			"command image timeout budget overflows time.Duration: download_budget=%s IMAGE_VISION_TIMEOUT=%s execution_margin=%s",
			downloadBudget,
			visionTimeout,
			ImageCommandExecutionMargin,
		)
	}

	return ImageTimeoutBudget{
		ImageCount:      imageCount,
		DownloadTimeout: downloadTimeout,
		DownloadBudget:  downloadBudget,
		VisionTimeout:   visionTimeout,
		ExecutionMargin: ImageCommandExecutionMargin,
		Minimum:         downloadBudget + visionTimeout + ImageCommandExecutionMargin,
	}, nil
}

// ValidateImageTimeout은 명시적 image timeout이 순차 download와 vision provider 예산을 모두 포함하는지 검증한다.
func ValidateImageTimeout(imageTimeout time.Duration, imageCount int, downloadTimeout, visionTimeout time.Duration) error {
	budget, err := CalculateImageTimeoutBudget(imageCount, downloadTimeout, visionTimeout)
	if err != nil {
		return fmt.Errorf("calculate command image timeout budget: %w", err)
	}

	if imageTimeout <= 0 {
		return fmt.Errorf(
			"command.image_timeout_ms must be positive; actual=%d",
			millisecondsCeil64(imageTimeout),
		)
	}

	if imageTimeout >= budget.Minimum {
		return nil
	}

	return fmt.Errorf(
		"command.image_timeout_ms must be >= cumulative_image_download_budget + IMAGE_VISION_TIMEOUT + execution_margin; actual=%d required=%d (cumulative_image_download_budget=%d + IMAGE_VISION_TIMEOUT=%d + execution_margin=%d)",
		millisecondsCeil64(imageTimeout),
		millisecondsCeil64(budget.Minimum),
		millisecondsCeil64(budget.DownloadBudget),
		millisecondsCeil64(budget.VisionTimeout),
		millisecondsCeil64(budget.ExecutionMargin),
	)
}

// DurationFromMilliseconds는 profile 정수값을 overflow 없이 time.Duration으로 변환한다.
func DurationFromMilliseconds(name string, value int) (time.Duration, error) {
	if value <= 0 {
		return 0, fmt.Errorf("%s must be positive; actual=%d", name, value)
	}

	maximum := int64(maxDuration / time.Millisecond)
	if int64(value) > maximum {
		return 0, fmt.Errorf("%s overflows time.Duration; actual=%d maximum=%d", name, value, maximum)
	}

	return time.Duration(value) * time.Millisecond, nil
}

// MillisecondsCeil은 duration을 하한 손실 없이 profile millisecond 정수로 변환한다.
func MillisecondsCeil(name string, value time.Duration) (int, error) {
	if value <= 0 {
		return 0, fmt.Errorf("%s must be positive: %s", name, value)
	}

	milliseconds := millisecondsCeil64(value)
	maximum := int64(^uint(0) >> 1)

	if milliseconds > maximum {
		return 0, fmt.Errorf("%s overflows int milliseconds; actual=%d maximum=%d", name, milliseconds, maximum)
	}

	return int(milliseconds), nil
}

func millisecondsCeil64(value time.Duration) int64 {
	if value <= 0 {
		return 0
	}

	milliseconds := int64(value / time.Millisecond)
	if value%time.Millisecond != 0 {
		milliseconds++
	}

	return milliseconds
}
