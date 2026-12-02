use std::sync::Arc;
use std::time::Duration;

use iris_client::webhook::SetOnceNonceStore;
use sqlitedb::WriteOptions;
use sqlitedb::rusqlite::params;

use super::queries::{INSERT_NONCE, PRUNE_NONCE};
use super::store::sql_count;
use super::{BoxError, Error, SCOPE};
use crate::platform::digest::sha256_hex;
use crate::storage::statedb::{StateDb, Tx, duration_ms};

pub struct ReplayStore {
    db: Arc<StateDb>,
}

impl ReplayStore {
    pub const fn new(db: Arc<StateDb>) -> Self {
        Self { db }
    }
}

impl SetOnceNonceStore for ReplayStore {
    async fn is_duplicate(&self, key: &str, ttl: Duration) -> Result<bool, BoxError> {
        if key.is_empty() {
            return Err(Error::Invalid("empty webhook replay key").into());
        }
        if ttl.is_zero() {
            return Err(Error::Invalid("webhook replay ttl must be positive").into());
        }
        let digest = sha256_hex(key.as_bytes());
        let ttl_ms = duration_ms(ttl).max(1);
        let recorded = self
            .db
            .write(WriteOptions::default(), move |tx| {
                tx.execute(INSERT_NONCE, params![SCOPE, digest, ttl_ms, tx.now_ms()])
                    .map_err(Error::sql("record nonce"))
            })
            .await
            .map_err(Error::from_write)?;
        Ok(recorded == 0)
    }
}

pub fn prune_nonce(tx: &Tx<'_>, limit: usize) -> Result<usize, Error> {
    tx.execute(PRUNE_NONCE, params![SCOPE, sql_count(limit), tx.now_ms()])
        .map_err(Error::sql("prune nonce"))
}
