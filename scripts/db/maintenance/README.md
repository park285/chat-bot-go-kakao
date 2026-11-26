# Database maintenance SQL

This directory contains operator-run SQL that is not applied by the runtime bootstrap path.

## Current operations

- `pg19-runtime-contract.sql` checks the supported PostgreSQL runtime.
- `hold-runtime-logins.sql` holds runtime logins during an operator-managed maintenance window.
- `resolve-webhook-inbox-dead.sql` resolves selected dead webhook inbox entries.

Use the current operation's runbook and selected database. Do not store query output in the repository.
