package webhookinbox

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	insertMetadataSQL     = sqlitedb.MustQuery(queryFS, "queries/insert_metadata.sql")
	countClaimMetadataSQL = sqlitedb.MustQuery(queryFS, "queries/count_claim_metadata.sql")
	updateRetryErrorsSQL  = sqlitedb.MustQuery(queryFS, "queries/update_retry_errors.sql")
	selectExpiredInboxSQL = sqlitedb.MustQuery(queryFS, "queries/select_expired_inbox.sql")
	selectStaleInboxSQL   = sqlitedb.MustQuery(queryFS, "queries/select_stale_inbox.sql")
	selectStaleClaimSQL   = sqlitedb.MustQuery(queryFS, "queries/select_stale_claim.sql")
	classifyInboxSQL      = sqlitedb.MustQuery(queryFS, "queries/classify_inbox.sql")

	readActiveBacklogSnapshotSQL   = sqlitedb.MustQuery(queryFS, "queries/read_active_backlog_snapshot.sql")
	readTerminalBacklogSnapshotSQL = sqlitedb.MustQuery(queryFS, "queries/read_terminal_backlog_snapshot.sql")

	checkDeadResolutionSQL        = sqlitedb.MustQuery(queryFS, "queries/check_dead_resolution.sql")
	readDeadResolutionInboxSQL    = sqlitedb.MustQuery(queryFS, "queries/read_dead_resolution_inbox.sql")
	readDeadResolutionMetadataSQL = sqlitedb.MustQuery(queryFS, "queries/read_dead_resolution_metadata.sql")
	readDeadResolutionOutboxSQL   = sqlitedb.MustQuery(queryFS, "queries/read_dead_resolution_outbox.sql")
	blockDeadResolutionOutboxSQL  = sqlitedb.MustQuery(queryFS, "queries/block_dead_resolution_outbox.sql")
	resolveDeadMetadataSQL        = sqlitedb.MustQuery(queryFS, "queries/resolve_dead_metadata.sql")
)
