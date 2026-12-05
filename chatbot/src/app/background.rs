use std::fmt;
use std::sync::{Mutex, MutexGuard, PoisonError};

use tokio::task::{AbortHandle, JoinHandle};
use tokio::time::Instant;
use tokio_util::sync::CancellationToken;

use crate::inbox::panic_message;

#[derive(Debug)]
pub struct LoopTimeout {
    name: &'static str,
}

impl fmt::Display for LoopTimeout {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(formatter, "stop {}: deadline exceeded", self.name)
    }
}

pub(super) struct BackgroundLoop {
    name: &'static str,
    cancel: CancellationToken,
    task: Mutex<Option<Running>>,
}

struct Running {
    observer: JoinHandle<()>,
    work: AbortHandle,
}

impl BackgroundLoop {
    pub(super) fn start<F, R>(parent: &CancellationToken, name: &'static str, run: F) -> Self
    where
        F: FnOnce(CancellationToken) -> R,
        R: Future<Output = ()> + Send + 'static,
    {
        let cancel = parent.child_token();
        let inner = tokio::spawn(run(cancel.clone()));
        let work = inner.abort_handle();
        let observer = tokio::spawn(async move {
            if let Err(error) = inner.await
                && error.is_panic()
            {
                tracing::error!(
                    task = name,
                    panic = %panic_message(error.into_panic()),
                    "task_panic_recovered"
                );
            }
        });
        Self {
            name,
            cancel,
            task: Mutex::new(Some(Running { observer, work })),
        }
    }

    pub(super) async fn stop(&self, deadline: Instant) -> Result<(), LoopTimeout> {
        self.cancel.cancel();
        let Some(mut running) = self.lock().take() else {
            return Ok(());
        };
        if tokio::time::timeout_at(deadline, &mut running.observer)
            .await
            .is_ok()
        {
            return Ok(());
        }
        running.work.abort();
        *self.lock() = Some(running);
        Err(LoopTimeout { name: self.name })
    }

    fn lock(&self) -> MutexGuard<'_, Option<Running>> {
        self.task.lock().unwrap_or_else(PoisonError::into_inner)
    }
}
