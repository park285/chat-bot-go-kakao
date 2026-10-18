package observability

import (
	"fmt"
	"io"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
)

// SetDatabasePools는 HTTP 서버 시작 전에 프로세스 소유 pool을 연결한다.
func (m *Metrics) SetDatabasePools(metadata, quota *pgxpool.Pool) {
	if m != nil {
		m.databasePools = [2]*pgxpool.Pool{metadata, quota}
	}
}

func (m *Metrics) writeDatabasePoolMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	ok := true
	writeHeaders := true

	for i, pool := range m.databasePools {
		if pool == nil {
			continue
		}

		name := "chatbotgo-metadata"

		if i == 1 {
			name = "chatbotgo-quota"
		}

		lastSuffix := ""
		// 동일한 통계 표본에서 모든 값을 읽고 family 설명은 첫 pool에서만 기록한다.
		pgxdb.VisitPoolMetrics(pool.Stat(), func(metric pgxdb.PoolMetric) {
			if !ok {
				return
			}

			if writeHeaders && metric.Suffix != lastSuffix {
				lastSuffix = metric.Suffix

				metricType := "gauge"

				if metric.Type == pgxdb.PoolMetricCounter {
					metricType = "counter"
				}

				if _, err := fmt.Fprintf(w, "# HELP chat_bot_db_pool_%s %s\n# TYPE chat_bot_db_pool_%s %s\n", metric.Suffix, metric.Help, metric.Suffix, metricType); err != nil {
					ok = false
					return
				}
			}

			var err error

			if metric.State == "" {
				_, err = fmt.Fprintf(w, "chat_bot_db_pool_%s{pool=%q} %g\n", metric.Suffix, name, metric.Value)
			} else {
				_, err = fmt.Fprintf(w, "chat_bot_db_pool_%s{pool=%q,state=%q} %g\n", metric.Suffix, name, metric.State, metric.Value)
			}

			ok = err == nil
		})

		if !ok {
			return false
		}

		writeHeaders = false
	}

	return true
}
