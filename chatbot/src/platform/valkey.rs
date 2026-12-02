mod address;
mod bootstrap;
mod sampler;
mod target;
#[cfg(test)]
mod tests;

use std::sync::Arc;

use redis::RedisError;
use redis::aio::ConnectionManager;

use crate::app::{Dependency, DependencyFuture, ProbeError};

pub use address::{SplitError, join_host_port, split_host_port};
pub use bootstrap::{
    BootstrapError, CONNECTION_TIMEOUT, Failure, RESPONSE_TIMEOUT, Retry, connect,
};
pub use sampler::{InfoSource, SAMPLE_INTERVAL, SAMPLE_TIMEOUT, run_sampler};
pub use target::{ConfigError, DEFAULT_PORT, MAX_CA_FILE_BYTES, Settings, Target};

#[derive(Clone)]
pub struct Valkey {
    connection: ConnectionManager,
    endpoint: Arc<str>,
}

impl Valkey {
    fn new(connection: ConnectionManager, endpoint: String) -> Self {
        Self {
            connection,
            endpoint: endpoint.into(),
        }
    }

    pub fn connection(&self) -> ConnectionManager {
        self.connection.clone()
    }

    pub async fn ping(&self) -> Result<(), RedisError> {
        redis::cmd("PING")
            .query_async::<()>(&mut self.connection.clone())
            .await
    }
}

impl Dependency for Valkey {
    fn ping(&self) -> DependencyFuture<'_, Result<(), ProbeError>> {
        Box::pin(async move { Self::ping(self).await.map_err(ProbeError::from) })
    }

    fn close(&self) -> DependencyFuture<'_, ()> {
        Box::pin(async {})
    }
}

impl InfoSource for Valkey {
    type Error = RedisError;

    fn endpoint(&self) -> &str {
        &self.endpoint
    }

    async fn info(&self) -> Result<String, RedisError> {
        redis::cmd("INFO")
            .arg("memory")
            .arg("stats")
            .arg("errorstats")
            .arg("persistence")
            .query_async(&mut self.connection.clone())
            .await
    }
}
