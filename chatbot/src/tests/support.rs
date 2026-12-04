pub mod logs;
pub mod valkey;

use std::num::NonZeroUsize;
use std::sync::Arc;
use std::time::Duration;

use sqlitedb::WriteOptions;
use sqlitedb::rusqlite::{self, params_from_iter, types::Value};
use tempfile::TempDir;

use crate::platform::promptguard::{BlockingGuard, Config, Guard, OnEvaluation};
use crate::storage::statedb::StateDb;

pub struct TempState {
    pub db: Arc<StateDb>,
    _directory: TempDir,
}

impl TempState {
    pub async fn open() -> Self {
        let directory = tempfile::tempdir().expect("create temporary directory");
        let path = directory.path().join("state").join("chatbot.db");
        let db = Arc::new(StateDb::open(path).await.expect("open state database"));
        Self {
            db,
            _directory: directory,
        }
    }

    pub async fn exec(&self, statement: &str, args: Vec<Value>) -> Result<usize, rusqlite::Error> {
        let statement = statement.to_owned();
        self.db
            .write(WriteOptions::default(), move |tx| {
                tx.execute(&statement, params_from_iter(args))
            })
            .await
            .map_err(|error| match error {
                sqlitedb::WriteError::Aborted(source) => source,
                other => panic!("state write did not run the statement: {other}"),
            })
    }

    pub async fn close(self) {
        self.db.close().await.expect("close state database");
    }
}

pub fn text(value: &str) -> Value {
    Value::Text(value.to_owned())
}

pub fn guard(enabled: bool, on_evaluation: Option<OnEvaluation>) -> BlockingGuard {
    let guard = Guard::new(Config {
        enabled,
        use_embedded_defaults: enabled,
        on_evaluation,
        ..Config::default()
    })
    .expect("build prompt guard");
    BlockingGuard::new(Arc::new(guard), NonZeroUsize::MIN, Duration::from_secs(5))
}
