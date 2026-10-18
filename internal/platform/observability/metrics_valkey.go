package observability

import (
	"errors"
	"io"
	"strconv"
	"strings"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

const valkeyObservationMaxAge = 32 * time.Second

var errValkeyInfoUnavailable = errors.New("valkey observation unavailable")

type valkeyObservation struct {
	usedBytes   uint64
	rssBytes    uint64
	limitBytes  uint64
	evictedKeys uint64
	oomErrors   uint64
	noeviction  bool
	lastSuccess time.Time
	success     bool
}

type valkeyMetrics struct {
	mu          sync.RWMutex
	observation valkeyObservation
}

// ObserveValkeyInfo는 지원되는 세 섹션을 모두 검증한 뒤 숫자 표본만 보관한다.
// 실패한 원문이나 부분 값은 보관·노출하지 않는다.
func (m *Metrics) ObserveValkeyInfo(info string, now time.Time) error {
	observation, err := parseValkeyInfo(info)
	if err != nil {
		m.ObserveValkeyUnavailable()

		return err
	}

	observation.lastSuccess = now
	observation.success = true

	m.valkey.mu.Lock()

	m.valkey.observation = observation
	m.valkey.mu.Unlock()

	return nil
}

// ObserveValkeyUnavailable은 마지막 성공 시각만 보존하며 현재 값을 무효화한다.
func (m *Metrics) ObserveValkeyUnavailable() {
	m.valkey.mu.Lock()

	m.valkey.observation = valkeyObservation{lastSuccess: m.valkey.observation.lastSuccess}
	m.valkey.mu.Unlock()
}

func parseValkeyInfo(info string) (valkeyObservation, error) {
	// valkey-go preserves the RESP3 verbatim-string format tag; RESP2 has no tag.
	info = strings.TrimPrefix(info, "txt:")

	var (
		observation      valkeyObservation
		sections, fields uint8
	)

	section := ""

	for line := range strings.SplitSeq(info, "\n") {
		line = strings.TrimSuffix(line, "\r")
		if line == "" {
			continue
		}

		if name, ok := strings.CutPrefix(line, "# "); ok {
			section = name

			bit := valkeySectionBit(name)

			if sections&bit != 0 {
				return valkeyObservation{}, errValkeyInfoUnavailable
			}

			sections |= bit

			continue
		}

		key, value, ok := strings.Cut(line, ":")
		if !ok {
			return valkeyObservation{}, errValkeyInfoUnavailable
		}

		bit, err := observation.readInfoField(section, key, value)
		if err != nil || fields&bit != 0 {
			return valkeyObservation{}, errValkeyInfoUnavailable
		}

		fields |= bit
	}

	// Errorstats 헤더가 있어야 OOM 행 부재를 서버 오류 0건으로 해석할 수 있다.
	if sections != 7 || fields&31 != 31 {
		return valkeyObservation{}, errValkeyInfoUnavailable
	}

	return observation, nil
}

func valkeySectionBit(name string) uint8 {
	switch name {
	case "Memory":
		return 1
	case "Stats":
		return 2
	case "Errorstats":
		return 4
	default:
		return 0
	}
}

func (o *valkeyObservation) readInfoField(section, key, value string) (uint8, error) {
	var (
		target *uint64
		bit    uint8
	)

	switch section {
	case "Memory":
		switch key {
		case "used_memory":
			target, bit = &o.usedBytes, 1
		case "used_memory_rss":
			target, bit = &o.rssBytes, 2
		case "maxmemory":
			target, bit = &o.limitBytes, 4
		case "maxmemory_policy":
			if value == "" || strings.ContainsAny(value, " \t\r\n") {
				return 0, errValkeyInfoUnavailable
			}

			o.noeviction = value == "noeviction"

			return 8, nil
		}
	case "Stats":
		if key == "evicted_keys" {
			target, bit = &o.evictedKeys, 16
		}
	case "Errorstats":
		return o.readErrorStat(key, value)
	}

	if target == nil {
		return 0, nil
	}

	parsed, err := strconv.ParseUint(value, 10, 64)
	if err != nil {
		return 0, errValkeyInfoUnavailable
	}

	*target = parsed

	return bit, nil
}

func (o *valkeyObservation) readErrorStat(key, value string) (uint8, error) {
	if key == "errorstat_ERRORSTATS_DISABLED" {
		return 0, errValkeyInfoUnavailable
	}

	if !strings.HasPrefix(key, "errorstat_") {
		return 0, nil
	}

	count, ok := strings.CutPrefix(value, "count=")
	if !ok {
		return 0, errValkeyInfoUnavailable
	}

	parsed, err := strconv.ParseUint(count, 10, 64)
	if err != nil {
		return 0, errValkeyInfoUnavailable
	}

	if key != "errorstat_OOM" {
		return 0, nil
	}

	o.oomErrors = parsed

	return 32, nil
}

func (m *Metrics) writeValkeyMetrics(w io.Writer, now time.Time) bool {
	m.valkey.mu.RLock()

	observation := m.valkey.observation
	m.valkey.mu.RUnlock()

	success := observation.success && now.Sub(observation.lastSuccess) <= valkeyObservationMaxAge
	successValue := "0"

	if success {
		successValue = "1"
	}

	lastSuccess := "0"
	if !observation.lastSuccess.IsZero() {
		lastSuccess = strconv.FormatInt(observation.lastSuccess.Unix(), 10)
	}

	if !obsmetrics.WriteGauge(w, "chat_bot_valkey_observation_success", "Whether the latest Valkey observation succeeded and is at most 32 seconds old.", successValue) ||
		!obsmetrics.WriteGauge(w, "chat_bot_valkey_observation_last_success_timestamp_seconds", "Unix timestamp of the last successful Valkey observation, or zero before any success.", lastSuccess) {
		return false
	}

	if !success {
		return true
	}

	noeviction := "0"
	if observation.noeviction {
		noeviction = "1"
	}

	return obsmetrics.WriteGauge(w, "chat_bot_valkey_memory_used_bytes", "Valkey used memory in bytes.", strconv.FormatUint(observation.usedBytes, 10)) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_memory_rss_bytes", "Valkey process resident memory in bytes.", strconv.FormatUint(observation.rssBytes, 10)) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_memory_limit_bytes", "Valkey maxmemory in bytes; zero means no configured limit.", strconv.FormatUint(observation.limitBytes, 10)) &&
		obsmetrics.WriteCounter(w, "chat_bot_valkey_evicted_keys_total", "Server evicted keys since Valkey statistics were reset.", observation.evictedKeys) &&
		obsmetrics.WriteCounter(w, "chat_bot_valkey_oom_errors_total", "Server OOM errors since Valkey error statistics were reset.", observation.oomErrors) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_noeviction", "Whether the observed Valkey maxmemory policy is noeviction.", noeviction)
}
