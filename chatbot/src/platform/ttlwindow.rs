#[cfg(test)]
mod tests;

use std::fmt;
use std::time::Duration;

use redis::RedisError;
use redis::aio::ConnectionManager;

#[derive(Clone)]
pub struct ValkeyStore {
    connection: ConnectionManager,
}

impl ValkeyStore {
    pub const fn new(connection: ConnectionManager) -> Self {
        Self { connection }
    }

    pub async fn reserve(&self, key: &str, token: &str, ttl: Duration) -> Result<bool, Error> {
        let mut connection = self.connection.clone();
        redis::cmd("SET")
            .arg(key)
            .arg(token)
            .arg("NX")
            .arg("PX")
            .arg(u64::try_from(ttl.as_millis()).unwrap_or(u64::MAX))
            .query_async::<Option<String>>(&mut connection)
            .await
            .map(|reply| reply.is_some())
            .map_err(Error::Reserve)
    }

    pub async fn release(&self, key: &str, token: &str) -> Result<(), Error> {
        let mut connection = self.connection.clone();
        redis::cmd("DELIFEQ")
            .arg(key)
            .arg(token)
            .query_async::<i64>(&mut connection)
            .await
            .map(drop)
            .map_err(Error::Release)
    }
}

#[derive(Debug)]
pub enum Error {
    Reserve(RedisError),
    Release(RedisError),
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Reserve(source) => write!(formatter, "reserve ttl window: {source}"),
            Self::Release(source) => write!(formatter, "release ttl window: {source}"),
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Reserve(source) | Self::Release(source) => Some(source),
        }
    }
}
