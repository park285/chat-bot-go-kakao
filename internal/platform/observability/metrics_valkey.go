package observability

import (
	"errors"
	"fmt"
	"io"
	"net"
	"strconv"
	"strings"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

const valkeyObservationMaxAge = 32 * time.Second

var errValkeyInfoUnavailable = errors.New("valkey observation unavailable")

type valkeyObservation struct {
	usedBytes    uint64
	rssBytes     uint64
	limitBytes   uint64
	evictedKeys  uint64
	oomErrors    uint64
	noeviction   bool
	endpoint     string
	aofEnabled   bool
	aofWriteOK   bool
	aofRewriteOK bool
	lastSuccess  time.Time
	success      bool
}

type valkeyMetrics struct {
	mu          sync.RWMutex
	observation valkeyObservation
}

// ObserveValkeyInfo는 네 섹션과 실제 조회한 노드를 검증한 뒤 숫자 표본만 보관한다.
// 실패한 원문이나 부분 값은 보관·노출하지 않는다.
func (m *Metrics) ObserveValkeyInfo(info, endpoint string, now time.Time) error {
	observation, err := parseValkeyInfo(info)
	if err != nil {
		m.ObserveValkeyUnavailable()

		return err
	}

	host, port, addressErr := net.SplitHostPort(endpoint)
	if addressErr != nil || host == "" || port == "" {
		m.ObserveValkeyUnavailable()

		return errValkeyInfoUnavailable
	}

	observation.endpoint = endpoint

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
	// valkey-go는 RESP3 원문 문자열의 형식 태그를 보존하며 RESP2에는 태그가 없다.
	info = strings.TrimPrefix(info, "txt:")

	var (
		observation valkeyObservation
		sections    uint8
		fields      uint16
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
	if sections != 15 || fields&(31|64|128|256) != 31|64|128|256 {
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
	case "Persistence":
		return 8
	default:
		return 0
	}
}

func (o *valkeyObservation) readInfoField(section, key, value string) (uint16, error) {
	var (
		target *uint64
		bit    uint16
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
	case "Persistence":
		return o.readPersistenceField(key, value)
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

func (o *valkeyObservation) readErrorStat(key, value string) (uint16, error) {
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

func (o *valkeyObservation) readPersistenceField(key, value string) (uint16, error) {
	if key == "aof_enabled" {
		if value != "0" && value != "1" {
			return 0, errValkeyInfoUnavailable
		}

		o.aofEnabled = value == "1"

		return 64, nil
	}

	var (
		target *bool
		bit    uint16
	)

	switch key {
	case "aof_last_write_status":
		target, bit = &o.aofWriteOK, 128
	case "aof_last_bgrewrite_status":
		target, bit = &o.aofRewriteOK, 256
	default:
		return 0, nil
	}

	if value != "ok" && value != "err" {
		return 0, errValkeyInfoUnavailable
	}

	*target = value == "ok"

	return bit, nil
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

	aofEnabled, aofHealthy := "0", "0"
	if observation.aofEnabled {
		aofEnabled = "1"

		if observation.aofWriteOK && observation.aofRewriteOK {
			aofHealthy = "1"
		}
	}

	// 노드가 바뀐 누적값을 같은 counter로 이어 붙이면 실제 없던 증가로 해석될 수 있다.
	const nodeMetrics = "# HELP chat_bot_valkey_node_info Endpoint of the observed Valkey node.\n# TYPE chat_bot_valkey_node_info gauge\nchat_bot_valkey_node_info{valkey_endpoint=%q} 1\n" +
		"# HELP chat_bot_valkey_evicted_keys_total Server evicted keys since Valkey statistics were reset.\n# TYPE chat_bot_valkey_evicted_keys_total counter\nchat_bot_valkey_evicted_keys_total{valkey_endpoint=%q} %d\n" +
		"# HELP chat_bot_valkey_oom_errors_total Server OOM errors since Valkey error statistics were reset.\n# TYPE chat_bot_valkey_oom_errors_total counter\nchat_bot_valkey_oom_errors_total{valkey_endpoint=%q} %d\n"

	if _, err := fmt.Fprintf(w, nodeMetrics, observation.endpoint, observation.endpoint, observation.evictedKeys, observation.endpoint, observation.oomErrors); err != nil {
		return false
	}

	return obsmetrics.WriteGauge(w, "chat_bot_valkey_memory_used_bytes", "Valkey used memory in bytes.", strconv.FormatUint(observation.usedBytes, 10)) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_memory_rss_bytes", "Valkey process resident memory in bytes.", strconv.FormatUint(observation.rssBytes, 10)) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_memory_limit_bytes", "Valkey maxmemory in bytes; zero means no configured limit.", strconv.FormatUint(observation.limitBytes, 10)) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_noeviction", "Whether the observed Valkey maxmemory policy is noeviction.", noeviction) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_aof_enabled", "Whether AOF persistence is enabled on the observed node.", aofEnabled) &&
		obsmetrics.WriteGauge(w, "chat_bot_valkey_aof_healthy", "Whether enabled AOF has successful latest write and rewrite status.", aofHealthy)
}
