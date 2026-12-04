use std::sync::Arc;
use std::time::{Duration, SystemTime};

use sqlitedb::WriteOptions;
use sqlitedb::rusqlite::{Connection, params};

use super::keys::{check_coordinates, scope_keys};
use super::record::{decode, encode};
use super::{
    ImageState, MAX_RECORDS, MAX_STORE_KEYS, MAX_TOTAL_ENCODED_BYTES, MAX_USER_ENCODED_BYTES,
    MAX_USER_RECORDS, STATE_TTL, StateError, check_image, limit,
};
use crate::bot::types::MessageContext;
use crate::platform::digest::{sha256, sha256_hex};
use crate::storage::statedb::{StateDb, Tx, duration_ms, unix_ms};

const UPSERT: &str = include_str!("../../../../../internal/bot/draw/queries/upsert_draw_state.sql");
const RECENT_EXISTS: &str =
    include_str!("../../../../../internal/bot/draw/queries/recent_draw_state_exists.sql");
const USAGE: &str = include_str!("../../../../../internal/bot/draw/queries/draw_state_usage.sql");
const GET: &str = include_str!("../../../../../internal/bot/draw/queries/get_draw_state.sql");
const PRUNE: &str = include_str!("../../../../../internal/bot/draw/queries/prune_draw_state.sql");

pub struct StateStore {
    db: Arc<StateDb>,
    clock: fn() -> SystemTime,
}

struct Prepared {
    scopes: String,
    owner: [u8; 32],
    raw: Vec<u8>,
    keys: usize,
}

#[derive(Default)]
struct Usage {
    records: usize,
    bytes: usize,
    user_records: usize,
    user_bytes: usize,
}

impl StateStore {
    pub const fn new(db: Arc<StateDb>) -> Self {
        Self {
            db,
            clock: SystemTime::now,
        }
    }

    #[must_use]
    pub const fn with_clock(mut self, clock: fn() -> SystemTime) -> Self {
        self.clock = clock;
        self
    }

    pub async fn store(&self, state: ImageState, meta: &MessageContext) -> Result<(), StateError> {
        let now = (self.clock)();
        let meta = meta.clone();
        let prepared = tokio::task::spawn_blocking(move || prepare(state, &meta, now))
            .await
            .map_err(|_| StateError::Encoding)??;
        let clock = self.clock;
        self.db
            .write(WriteOptions::default(), move |tx| {
                upsert(tx, &prepared, now, clock())
            })
            .await
            .map_err(StateError::from_write)
    }

    pub async fn get(&self, meta: &MessageContext) -> Result<Option<ImageState>, StateError> {
        let keys = scope_keys(meta)?;
        let scopes = scope_ids(&keys);
        let now = (self.clock)();
        self.db
            .read(move |connection| select(connection, &scopes, &keys, now))
            .await
    }
}

fn prepare(
    state: ImageState,
    meta: &MessageContext,
    now: SystemTime,
) -> Result<Prepared, StateError> {
    check_image(&state.image)?;
    check_coordinates(meta)?;
    let keys = scope_keys(meta)?;
    limit("store key count", keys.len(), MAX_STORE_KEYS)?;
    Ok(Prepared {
        scopes: scope_ids(&keys),
        owner: sha256(meta.user_id.trim().as_bytes()),
        raw: encode(state, meta, now)?,
        keys: keys.len(),
    })
}

pub(super) fn scope_ids(keys: &[String]) -> String {
    let ids: Vec<String> = keys.iter().map(|key| sha256_hex(key.as_bytes())).collect();
    serde_json::Value::from(ids).to_string()
}

fn upsert(
    tx: &Tx<'_>,
    prepared: &Prepared,
    now: SystemTime,
    admitted: SystemTime,
) -> Result<(), StateError> {
    let (now, admitted) = (unix_ms(now), unix_ms(admitted));
    let stale: bool = tx
        .query_row(
            RECENT_EXISTS,
            params![prepared.scopes, now, admitted],
            |row| row.get(0),
        )
        .map_err(StateError::sql("read recent draw state"))?;
    if stale {
        return Ok(());
    }
    check_capacity(&usage(tx, prepared, admitted)?, prepared)?;
    let expires = now + duration_ms(STATE_TTL);
    tx.execute(
        UPSERT,
        params![
            prepared.scopes,
            prepared.owner,
            prepared.raw,
            now,
            expires,
            expires
        ],
    )
    .map(drop)
    .map_err(StateError::sql("upsert draw state"))
}

fn usage(tx: &Tx<'_>, prepared: &Prepared, admitted: i64) -> Result<Usage, StateError> {
    let count = |value: i64| usize::try_from(value).unwrap_or(usize::MAX);
    tx.query_row(
        USAGE,
        params![prepared.scopes, prepared.owner, admitted],
        |row| {
            Ok(Usage {
                records: count(row.get(0)?),
                bytes: count(row.get(1)?),
                user_records: count(row.get(2)?),
                user_bytes: count(row.get(3)?),
            })
        },
    )
    .map_err(StateError::sql("read draw state usage"))
}

fn check_capacity(usage: &Usage, prepared: &Prepared) -> Result<(), StateError> {
    let records = prepared.keys;
    let bytes = prepared.raw.len().saturating_mul(records);
    limit(
        "global record count",
        usage.records.saturating_add(records),
        MAX_RECORDS,
    )?;
    limit(
        "global encoded bytes",
        usage.bytes.saturating_add(bytes),
        MAX_TOTAL_ENCODED_BYTES,
    )?;
    limit(
        "user record count",
        usage.user_records.saturating_add(records),
        MAX_USER_RECORDS,
    )?;
    limit(
        "user encoded bytes",
        usage.user_bytes.saturating_add(bytes),
        MAX_USER_ENCODED_BYTES,
    )
}

fn select(
    connection: &Connection,
    scopes: &str,
    keys: &[String],
    now: SystemTime,
) -> Result<Option<ImageState>, StateError> {
    let mut statement = connection
        .prepare(GET)
        .map_err(StateError::sql("read draw state"))?;
    let mut rows = statement
        .query(params![scopes, unix_ms(now)])
        .map_err(StateError::sql("read draw state"))?;
    let mut candidates = Candidates::default();
    while let Some(row) = rows.next().map_err(StateError::sql("read draw state"))? {
        let ordinal: i64 = row.get(0).map_err(StateError::sql("read draw state"))?;
        let raw: Vec<u8> = row.get(1).map_err(StateError::sql("read draw state"))?;
        let key = usize::try_from(ordinal - 1)
            .ok()
            .and_then(|index| keys.get(index));
        match key {
            Some(key) => candidates.consider(&raw, key, now),
            None => candidates.invalid += 1,
        }
    }
    candidates.finish()
}

#[derive(Default)]
struct Candidates {
    found: Option<(SystemTime, ImageState)>,
    invalid: usize,
}

impl Candidates {
    fn consider(&mut self, raw: &[u8], key: &str, now: SystemTime) {
        let Ok(decoded) = decode(raw, now) else {
            self.invalid += 1;
            return;
        };
        let age = now
            .duration_since(decoded.state.stored_at)
            .unwrap_or(Duration::ZERO);
        if age > STATE_TTL {
            return;
        }
        if !scope_keys(&decoded.meta).is_ok_and(|scopes| scopes.iter().any(|scope| scope == key)) {
            self.invalid += 1;
            return;
        }
        let at = decoded.state.stored_at.min(now);
        if self.found.as_ref().is_none_or(|(found, _)| at > *found) {
            self.found = Some((at, decoded.state));
        }
    }

    fn finish(self) -> Result<Option<ImageState>, StateError> {
        match self.found {
            Some((_, state)) => {
                if self.invalid > 0 {
                    tracing::warn!(
                        count = self.invalid,
                        "draw_state_invalid_candidates_ignored"
                    );
                }
                Ok(Some(state))
            }
            None if self.invalid > 0 => Err(StateError::NoValidCandidate(self.invalid)),
            None => Ok(None),
        }
    }
}

pub fn prune_expired(tx: &Tx<'_>, limit: usize) -> Result<usize, StateError> {
    let limit = i64::try_from(limit).unwrap_or(i64::MAX);
    tx.execute(PRUNE, params![limit, tx.now_ms()])
        .map_err(StateError::sql("prune draw state"))
}
