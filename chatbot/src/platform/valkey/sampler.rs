use std::fmt;
use std::time::Duration;

use tokio::time::{MissedTickBehavior, interval, timeout};
use tokio_util::sync::CancellationToken;

use crate::platform::observability::{InfoError, Metrics, Moment};

pub const SAMPLE_INTERVAL: Duration = Duration::from_secs(15);
pub const SAMPLE_TIMEOUT: Duration = Duration::from_secs(2);

pub trait InfoSource: Send + Sync {
    type Error: fmt::Display + Send;

    fn endpoint(&self) -> &str;

    fn info(&self) -> impl Future<Output = Result<String, Self::Error>> + Send;
}

enum Unavailable<E> {
    Fetch(E),
    TimedOut,
    Info(InfoError),
}

impl<E: fmt::Display> fmt::Display for Unavailable<E> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Fetch(error) => write!(formatter, "fetch valkey INFO: {error}"),
            Self::TimedOut => write!(formatter, "valkey INFO exceeded {SAMPLE_TIMEOUT:?}"),
            Self::Info(error) => error.fmt(formatter),
        }
    }
}

pub async fn run_sampler<S: InfoSource>(source: &S, metrics: &Metrics, cancel: &CancellationToken) {
    let mut ticks = interval(SAMPLE_INTERVAL);
    ticks.set_missed_tick_behavior(MissedTickBehavior::Delay);
    loop {
        tokio::select! {
            biased;
            () = cancel.cancelled() => break,
            _ = ticks.tick() => sample(source, metrics, cancel).await,
        }
    }
    metrics.observe_valkey_unavailable();
}

async fn sample<S: InfoSource>(source: &S, metrics: &Metrics, cancel: &CancellationToken) {
    let fetched = tokio::select! {
        biased;
        () = cancel.cancelled() => return,
        fetched = timeout(SAMPLE_TIMEOUT, source.info()) => fetched,
    };
    let outcome = match fetched {
        Ok(Ok(info)) => metrics
            .observe_valkey_info(&info, source.endpoint(), Moment::now())
            .map_err(Unavailable::Info),
        Ok(Err(error)) => Err(Unavailable::Fetch(error)),
        Err(_) => Err(Unavailable::TimedOut),
    };
    if let Err(unavailable) = outcome {
        metrics.observe_valkey_unavailable();
        tracing::warn!(error = %unavailable, "valkey_observation_unavailable");
    }
}
