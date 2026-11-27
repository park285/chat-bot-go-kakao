package pgimport

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/postgres/*.sql
var postgresQueries embed.FS

//go:embed queries/sqlite/*.sql
var sqliteQueries embed.FS

var (
	fenceWriterLeaseSQL   = pgxdb.MustStatement(postgresQueries, "queries/postgres/fence_writer_lease.sql")
	releaseWriterLeaseSQL = pgxdb.MustStatement(postgresQueries, "queries/postgres/release_writer_lease.sql")
	readStateReceiptSQL   = pgxdb.MustStatement(postgresQueries, "queries/postgres/read_state_receipt.sql")
	listColumnsSQL        = pgxdb.MustStatement(postgresQueries, "queries/postgres/list_columns.sql")
	sequenceLastValueSQL  = pgxdb.MustStatement(postgresQueries, "queries/postgres/sequence_last_value.sql")

	countMillisecondCollisionsSQL = sqlitedb.MustQuery(postgresQueries, "queries/postgres/count_millisecond_collisions.sql")

	listTablesSQL     = sqlitedb.MustQuery(sqliteQueries, "queries/sqlite/list_tables.sql")
	listTriggersSQL   = sqlitedb.MustQuery(sqliteQueries, "queries/sqlite/list_triggers.sql")
	tableColumnsSQL   = sqlitedb.MustQuery(sqliteQueries, "queries/sqlite/table_columns.sql")
	raiseSequenceSQL  = sqlitedb.MustQuery(sqliteQueries, "queries/sqlite/raise_sequence.sql")
	insertSequenceSQL = sqlitedb.MustQuery(sqliteQueries, "queries/sqlite/insert_sequence.sql")
)
