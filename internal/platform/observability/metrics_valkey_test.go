package observability

import (
	"strings"
	"testing"
	"time"
)

const validValkeyInfo = "# Memory\r\nused_memory:101\r\nused_memory_rss:202\r\nmaxmemory:303\r\nmaxmemory_policy:noeviction\r\n\r\n# Stats\r\nevicted_keys:4\r\n\r\n# Persistence\r\naof_enabled:1\r\naof_last_write_status:ok\r\naof_last_bgrewrite_status:ok\r\n\r\n# Errorstats\r\nerrorstat_OOM:count=5\r\n"

func TestParseValkeyInfo(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		info string
		want valkeyObservation
	}{
		{
			name: "all numeric observations",
			info: validValkeyInfo,
			want: valkeyObservation{usedBytes: 101, rssBytes: 202, limitBytes: 303, evictedKeys: 4, oomErrors: 5, noeviction: true, aofEnabled: true, aofWriteOK: true, aofRewriteOK: true},
		},
		{
			name: "RESP3 verbatim text",
			info: "txt:" + validValkeyInfo,
			want: valkeyObservation{usedBytes: 101, rssBytes: 202, limitBytes: 303, evictedKeys: 4, oomErrors: 5, noeviction: true, aofEnabled: true, aofWriteOK: true, aofRewriteOK: true},
		},
		{
			name: "supported empty errorstats means no OOM errors",
			info: strings.ReplaceAll(validValkeyInfo, "errorstat_OOM:count=5\r\n", ""),
			want: valkeyObservation{usedBytes: 101, rssBytes: 202, limitBytes: 303, evictedKeys: 4, noeviction: true, aofEnabled: true, aofWriteOK: true, aofRewriteOK: true},
		},
		{
			name: "other server errors do not count as OOM",
			info: strings.ReplaceAll(validValkeyInfo, "errorstat_OOM:count=5", "errorstat_ERR:count=99"),
			want: valkeyObservation{usedBytes: 101, rssBytes: 202, limitBytes: 303, evictedKeys: 4, noeviction: true, aofEnabled: true, aofWriteOK: true, aofRewriteOK: true},
		},
		{
			name: "unlimited actual eviction policy",
			info: strings.ReplaceAll(strings.ReplaceAll(validValkeyInfo, "maxmemory:303", "maxmemory:0"), "noeviction", "allkeys-lru"),
			want: valkeyObservation{usedBytes: 101, rssBytes: 202, evictedKeys: 4, oomErrors: 5, aofEnabled: true, aofWriteOK: true, aofRewriteOK: true},
		},
		{
			name: "unrelated fields are not retained",
			info: validValkeyInfo + "errorstat_ERR:count=10\r\n# Server\r\nredis_version:9.1.2\r\n",
			want: valkeyObservation{usedBytes: 101, rssBytes: 202, limitBytes: 303, evictedKeys: 4, oomErrors: 5, noeviction: true, aofEnabled: true, aofWriteOK: true, aofRewriteOK: true},
		},
	}
	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got, err := parseValkeyInfo(tc.info)
			if err != nil || got != tc.want {
				t.Fatalf("parseValkeyInfo() = %+v, %v; want %+v", got, err, tc.want)
			}
		})
	}
}

func TestParseValkeyInfoRejectsUnavailable(t *testing.T) {
	t.Parallel()

	cases := map[string]string{
		"empty":                       "",
		"missing memory section":      strings.ReplaceAll(validValkeyInfo, "# Memory\r\n", ""),
		"missing stats section":       strings.ReplaceAll(validValkeyInfo, "# Stats\r\n", ""),
		"missing errorstats":          strings.ReplaceAll(validValkeyInfo, "# Errorstats\r\n", ""),
		"missing persistence":         strings.ReplaceAll(validValkeyInfo, "# Persistence\r\n", ""),
		"missing AOF enabled":         strings.ReplaceAll(validValkeyInfo, "aof_enabled:1\r\n", ""),
		"missing AOF write status":    strings.ReplaceAll(validValkeyInfo, "aof_last_write_status:ok\r\n", ""),
		"invalid AOF status":          strings.ReplaceAll(validValkeyInfo, "aof_last_bgrewrite_status:ok", "aof_last_bgrewrite_status:unknown"),
		"missing used memory":         strings.ReplaceAll(validValkeyInfo, "used_memory:101\r\n", ""),
		"missing RSS":                 strings.ReplaceAll(validValkeyInfo, "used_memory_rss:202\r\n", ""),
		"missing limit":               strings.ReplaceAll(validValkeyInfo, "maxmemory:303\r\n", ""),
		"missing policy":              strings.ReplaceAll(validValkeyInfo, "maxmemory_policy:noeviction\r\n", ""),
		"empty policy":                strings.ReplaceAll(validValkeyInfo, "noeviction", ""),
		"missing eviction count":      strings.ReplaceAll(validValkeyInfo, "evicted_keys:4\r\n", ""),
		"wrong section":               strings.ReplaceAll(validValkeyInfo, "used_memory:101\r\n", "") + "used_memory:101\r\n",
		"duplicate section":           validValkeyInfo + "# Errorstats\r\n",
		"duplicate OOM":               validValkeyInfo + "errorstat_OOM:count=6\r\n",
		"duplicate used memory":       strings.ReplaceAll(validValkeyInfo, "used_memory:101", "used_memory:101\r\nused_memory:102"),
		"disabled errorstats":         validValkeyInfo + "errorstat_ERRORSTATS_DISABLED:count=1\r\n",
		"missing count prefix":        strings.ReplaceAll(validValkeyInfo, "count=5", "5"),
		"invalid other error count":   validValkeyInfo + "errorstat_ERR:count=NaN\r\n",
		"malformed line":              validValkeyInfo + "invalid\r\n",
		"unsupported verbatim format": "mkd:" + validValkeyInfo,
		"repeated verbatim format":    "txt:txt:" + validValkeyInfo,
	}

	for _, value := range []string{"", "-1", "+1", "1.5", "NaN", "Inf", "18446744073709551616", " 1", "1 "} {
		cases["invalid memory "+value] = strings.ReplaceAll(validValkeyInfo, "used_memory:101", "used_memory:"+value)
		cases["invalid OOM "+value] = strings.ReplaceAll(validValkeyInfo, "count=5", "count="+value)
	}

	for name, info := range cases {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			got, err := parseValkeyInfo(info)
			if err == nil || got != (valkeyObservation{}) {
				t.Fatalf("invalid observation = %+v, %v; want empty and generic error", got, err)
			}
		})
	}
}

func TestValkeyMetricsFreshnessAndRecovery(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	now := time.Unix(1700000000, 0)

	assertValkeyMetrics(t, metrics, now, false, "0")
	metrics.ObserveValkeyUnavailable()
	assertValkeyMetrics(t, metrics, now, false, "0")

	if err := metrics.ObserveValkeyInfo(validValkeyInfo, "127.0.0.1:16380", now); err != nil {
		t.Fatal(err)
	}

	assertValkeyMetrics(t, metrics, now, true, "1700000000")
	assertValkeyMetrics(t, metrics, now.Add(32*time.Second), true, "1700000000")
	assertValkeyMetrics(t, metrics, now.Add(32*time.Second+time.Nanosecond), false, "1700000000")

	metrics.ObserveValkeyUnavailable()
	assertValkeyMetrics(t, metrics, now, false, "1700000000")

	if err := metrics.ObserveValkeyInfo(validValkeyInfo, "127.0.0.1:16380", now.Add(time.Second)); err != nil {
		t.Fatal(err)
	}

	assertValkeyMetrics(t, metrics, now.Add(time.Second), true, "1700000001")

	if err := metrics.ObserveValkeyInfo("invalid", "127.0.0.1:16380", now.Add(2*time.Second)); err == nil {
		t.Fatal("invalid INFO unexpectedly accepted")
	}

	assertValkeyMetrics(t, metrics, now.Add(2*time.Second), false, "1700000001")
}

func assertValkeyMetrics(t *testing.T, metrics *Metrics, now time.Time, success bool, timestamp string) {
	t.Helper()

	var output strings.Builder

	if !metrics.writeValkeyMetrics(&output, now) {
		t.Fatal("writeValkeyMetrics failed")
	}

	body := output.String()
	status := "0"

	if success {
		status = "1"
	}

	for _, line := range []string{
		"chat_bot_valkey_observation_success " + status,
		"chat_bot_valkey_observation_last_success_timestamp_seconds " + timestamp,
	} {
		if !hasExactMetricLine(body, line) {
			t.Fatalf("missing metric %q: %s", line, body)
		}
	}

	const gaugeType = "gauge"

	for _, sample := range []struct{ name, value, metricType string }{
		{"memory_used_bytes", "101", gaugeType},
		{"memory_rss_bytes", "202", gaugeType},
		{"memory_limit_bytes", "303", gaugeType},
		{"evicted_keys_total", "4", "counter"},
		{"oom_errors_total", "5", "counter"},
		{"noeviction", "1", gaugeType},
		{"aof_enabled", "1", gaugeType},
		{"aof_healthy", "1", gaugeType},
	} {
		name := "chat_bot_valkey_" + sample.name

		if !success {
			if strings.Contains(body, name) {
				t.Fatalf("unavailable observation exposes current metric %s: %s", name, body)
			}

			continue
		}

		sampleName := name

		if sample.metricType == "counter" {
			sampleName += `{valkey_endpoint="127.0.0.1:16380"}`
		}

		if !hasExactMetricLine(body, sampleName+" "+sample.value) || !hasExactMetricLine(body, "# TYPE "+name+" "+sample.metricType) {
			t.Fatalf("missing numeric metric/type %s: %s", name, body)
		}
	}
}

func TestMetricsHandlerIncludesValkeyObservation(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	if err := metrics.ObserveValkeyInfo(validValkeyInfo, "127.0.0.1:16380", time.Now()); err != nil {
		t.Fatal(err)
	}

	body := renderMetrics(t, metrics)
	if !hasExactMetricLine(body, "chat_bot_valkey_observation_success 1") || !hasExactMetricLine(body, `chat_bot_valkey_oom_errors_total{valkey_endpoint="127.0.0.1:16380"} 5`) {
		t.Fatalf("handler omitted cached Valkey observation: %s", body)
	}
}

func TestValkeyPersistenceFailuresRemainObservable(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ name, old, replacement, enabled string }{
		{"disabled", "aof_enabled:1", "aof_enabled:0", "0"},
		{"write failure", "aof_last_write_status:ok", "aof_last_write_status:err", "1"},
		{"rewrite failure", "aof_last_bgrewrite_status:ok", "aof_last_bgrewrite_status:err", "1"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			metrics := NewMetrics()
			now := time.Now()

			if err := metrics.ObserveValkeyInfo(strings.Replace(validValkeyInfo, tc.old, tc.replacement, 1), "127.0.0.1:16380", now); err != nil {
				t.Fatal(err)
			}

			var body strings.Builder

			if !metrics.writeValkeyMetrics(&body, now) {
				t.Fatal("metric write failed")
			}

			if !hasExactMetricLine(body.String(), "chat_bot_valkey_aof_enabled "+tc.enabled) ||
				!hasExactMetricLine(body.String(), "chat_bot_valkey_aof_healthy 0") ||
				!hasExactMetricLine(body.String(), "chat_bot_valkey_observation_success 1") {
				t.Fatalf("known persistence failure was hidden or treated as unavailable: %s", body.String())
			}
		})
	}
}

func TestValkeyNodeChangeReplacesCounterIdentity(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	now := time.Now()

	if err := metrics.ObserveValkeyInfo(validValkeyInfo, "127.0.0.1:16380", now); err != nil {
		t.Fatal(err)
	}

	if err := metrics.ObserveValkeyInfo(strings.Replace(validValkeyInfo, "count=5", "count=19", 1), "127.0.0.2:16380", now); err != nil {
		t.Fatal(err)
	}

	var body strings.Builder

	if !metrics.writeValkeyMetrics(&body, now) {
		t.Fatal("metric write failed")
	}

	if strings.Contains(body.String(), "127.0.0.1:16380") ||
		!hasExactMetricLine(body.String(), `chat_bot_valkey_oom_errors_total{valkey_endpoint="127.0.0.2:16380"} 19`) {
		t.Fatalf("node change retained or merged a previous node counter: %s", body.String())
	}
}
