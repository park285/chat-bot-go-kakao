# Database maintenance SQL

This directory contains operator-run SQL that is not applied by the runtime bootstrap path.

## pg18-observe-chatbotgo.sql

This read-only observation query reports PostgreSQL activity and index usage for runtime diagnostics. Run it with `psql` against the target database and do not store its output in the repository.
