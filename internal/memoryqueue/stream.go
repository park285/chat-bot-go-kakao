// Package memoryqueue는 Valkey 스트림 기반 캡처 태스크 큐 헬퍼를 제공한다.
package memoryqueue

import "time"

// CaptureTask는 메모리 캡처 스트림에 저장되는 페이로드이다.
type CaptureTask struct {
	CaptureID   string    `json:"captureId"`
	RoomID      string    `json:"roomId"`
	UserID      string    `json:"userId"`
	ThreadID    string    `json:"threadId,omitempty"`
	Prompt      string    `json:"prompt"`
	Answer      string    `json:"answer"`
	ModelAnswer string    `json:"modelAnswer"`
	Model       string    `json:"model"`
	When        time.Time `json:"when"`
	Attempts    int       `json:"attempts"`
	LastError   string    `json:"lastError,omitempty"`
	FailedAt    time.Time `json:"failedAt,omitzero"`
}

// DLQItem은 dead-letter queue 항목과 디코딩된 태스크를 나타낸다.
type DLQItem struct {
	ID   string      `json:"id"`
	Task CaptureTask `json:"task"`
}
