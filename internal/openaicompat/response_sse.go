package openaicompat

import (
	"bufio"
	"fmt"
	"io"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	maxSSEEventBytes      = 10 << 20
	maxSSEEventTypeBytes  = 256
	maxSSEEventDataLines  = 1024
	maxSSEScannerLineSize = maxSSEEventBytes
)

// sseStreamOrder는 종단 이벤트 뒤에 [DONE] 한 번만 받도록 readResponseSSE가 기록하는 순서다.
type sseStreamOrder struct {
	terminal bool
	done     bool
}

// sseStreamWording은 텍스트와 이미지 경로가 이미 로그에 남기는 오류 문구를 그대로 두기 위한 경로별 차이다.
// 경로 접두어 scope는 "" 또는 끝에 공백을 둔 문자열이다.
type sseStreamWording struct {
	scope         string
	afterTerminal string
}

var (
	responseSSEWording = sseStreamWording{afterTerminal: "semantic event after stream terminal state"}
	imageSSEWording    = sseStreamWording{scope: "image generation ", afterTerminal: "semantic image event after terminal state"}
)

// sseEventHandler는 [DONE]이 아닌 이벤트를 header type과 data 원문 그대로 받아 type을 해석하고,
// 그 이벤트로 스트림이 종단에 들어섰는지 돌려준다.
type sseEventHandler func(eventType, payload string) (terminal bool, err error)

// readResponseSSE는 /responses SSE 본문을 읽고 [DONE]·종단 순서를 order에 기록한다. 처리 함수 handle이 오류를
// 돌려주면 그 자리에서 읽기를 멈추므로 뒤따르는 이벤트가 결과를 바꾸지 못한다.
func readResponseSSE(body io.Reader, order *sseStreamOrder, wording sseStreamWording, handle sseEventHandler) error {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), maxSSEScannerLineSize)

	event := sseEventBuffer{}

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := order.dispatch(&event, wording, handle); err != nil {
				return fmt.Errorf("process %ssse event: %w", wording.scope, err)
			}

			event.reset()

			continue
		}

		if err := event.addLine(line); err != nil {
			return fmt.Errorf("buffer %ssse event: %w", wording.scope, err)
		}
	}

	if err := scanner.Err(); err != nil {
		return fmt.Errorf("scan %sstreaming response: %w", wording.scope, err)
	}

	if err := order.dispatch(&event, wording, handle); err != nil {
		return fmt.Errorf("process trailing %ssse event: %w", wording.scope, err)
	}

	return nil
}

func (order *sseStreamOrder) dispatch(event *sseEventBuffer, wording sseStreamWording, handle sseEventHandler) error {
	if len(event.dataLines) == 0 {
		return nil
	}

	payload := strings.Join(event.dataLines, "\n")

	if payload == "[DONE]" {
		if strings.TrimSpace(event.eventType) != "" {
			return fmt.Errorf("semantic header on %s[DONE] event: %w", wording.scope, ai.ErrMalformedProviderEnvelope)
		}

		if !order.terminal || order.done {
			return fmt.Errorf("invalid %s[DONE] event: %w", wording.scope, ai.ErrMalformedProviderEnvelope)
		}

		order.done = true

		return nil
	}

	if order.terminal {
		return fmt.Errorf("%s: %w", wording.afterTerminal, ai.ErrMalformedProviderEnvelope)
	}

	terminal, err := handle(event.eventType, payload)
	if err != nil {
		return err
	}

	order.terminal = terminal

	return nil
}

type sseEventBuffer struct {
	eventType string
	dataLines []string
	dataBytes int
}

func (event *sseEventBuffer) reset() {
	event.eventType = ""
	event.dataLines = nil
	event.dataBytes = 0
}

func (event *sseEventBuffer) addLine(line string) error {
	if value, ok := strings.CutPrefix(line, "event:"); ok {
		if len(value) > maxSSEEventTypeBytes {
			return fmt.Errorf("sse event type exceeds %d bytes: %w", maxSSEEventTypeBytes, ai.ErrMalformedProviderEnvelope)
		}

		event.eventType = strings.TrimSpace(value)

		return nil
	}

	value, ok := strings.CutPrefix(line, "data:")
	if !ok {
		return nil
	}

	if len(event.dataLines) >= maxSSEEventDataLines {
		return fmt.Errorf("sse event exceeds %d data lines: %w", maxSSEEventDataLines, ai.ErrMalformedProviderEnvelope)
	}

	separatorBytes := 0

	if len(event.dataLines) > 0 {
		separatorBytes = 1
	}

	remaining := maxSSEEventBytes - event.dataBytes
	if separatorBytes > remaining || len(value) > remaining-separatorBytes {
		return fmt.Errorf("sse event data exceeds %d bytes: %w", maxSSEEventBytes, ai.ErrMalformedProviderEnvelope)
	}

	event.dataLines = append(event.dataLines, strings.TrimSpace(value))

	event.dataBytes += separatorBytes + len(value)

	return nil
}
