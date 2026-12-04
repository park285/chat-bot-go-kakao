use std::time::Duration;

use serde::Serialize;

use super::health::{DependencySnapshot, DependencyStatus};
use crate::config::Config;
use crate::platform::observability::DrawCounters;

#[derive(Clone, Debug, PartialEq, Eq, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorkerProfileSummary {
    pub contract_version: u32,
    pub profile_id: String,
    pub profile_hash: String,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DrawPoolSummary {
    pub workers_configured: usize,
    pub queue_size: usize,
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DrawCountersSummary {
    pub accepted_count: u64,
    pub queue_full_count: u64,
}

impl From<DrawCounters> for DrawCountersSummary {
    fn from(counters: DrawCounters) -> Self {
        Self {
            accepted_count: counters.accepted,
            queue_full_count: counters.queue_full,
        }
    }
}

#[derive(Clone, Debug, Default, PartialEq, Eq, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct RuntimeSummary {
    pub metrics_enabled: bool,
    pub guard_enabled: bool,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stack_worker_profile: Option<WorkerProfileSummary>,
    pub handler_timeout: String,
    pub shutdown_timeout: String,
    pub worker_shutdown_timeout: String,
    pub transport: String,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub draw_pool: Option<DrawPoolSummary>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub draw_counters: Option<DrawCountersSummary>,
}

impl RuntimeSummary {
    pub fn from_config(config: &Config) -> Self {
        let workers = &config.workers;
        let profile = &workers.profile;
        let draw = &workers.draw.pool;
        Self {
            metrics_enabled: config.metrics.enabled,
            guard_enabled: config.guard.enabled,
            stack_worker_profile: Some(WorkerProfileSummary {
                contract_version: workercontract::CONTRACT_VERSION,
                profile_id: profile.profile().profile_id.clone(),
                profile_hash: profile.hash().to_owned(),
            }),
            handler_timeout: duration_text(workers.inbox.attempt_timeout),
            shutdown_timeout: duration_text(config.http.shutdown),
            worker_shutdown_timeout: duration_text(workers.shutdown_timeout),
            transport: config.iris.client.transport.as_str().to_owned(),
            draw_pool: (draw.workers != 0 || draw.queue_capacity != 0).then_some(DrawPoolSummary {
                workers_configured: draw.workers,
                queue_size: draw.queue_capacity,
            }),
            draw_counters: Some(DrawCountersSummary::default()),
        }
    }

    #[must_use]
    pub fn with_draw_counters(mut self, counters: DrawCounters) -> Self {
        if self.draw_counters.is_some() {
            self.draw_counters = Some(counters.into());
        }
        self
    }
}

#[derive(Clone, Debug, Default, PartialEq, Eq, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StatusResponse {
    pub status: &'static str,
    pub started_at: String,
    pub uptime_seconds: u64,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub admin_user_id: String,
    #[serde(skip_serializing_if = "str::is_empty")]
    pub admin_role: &'static str,
    pub dependencies: DependencyStatus,
    pub runtime: RuntimeSummary,
}

impl StatusResponse {
    pub fn new(snapshot: &DependencySnapshot, runtime: RuntimeSummary) -> Self {
        Self {
            status: snapshot.status_text(),
            dependencies: snapshot.dependencies,
            runtime,
            ..Self::default()
        }
    }
}

pub(super) fn duration_text(duration: Duration) -> String {
    let nanos = duration.as_nanos();
    match nanos {
        0 => "0s".to_owned(),
        1..1_000 => format!("{nanos}ns"),
        1_000..1_000_000 => format!("{}\u{b5}s", decimal(nanos, 1_000)),
        1_000_000..1_000_000_000 => format!("{}ms", decimal(nanos, 1_000_000)),
        _ => clock(nanos),
    }
}

fn clock(nanos: u128) -> String {
    let seconds = nanos / 1_000_000_000;
    let fraction = decimal(
        seconds % 60 * 1_000_000_000 + nanos % 1_000_000_000,
        1_000_000_000,
    );
    let (hours, minutes) = (seconds / 3600, seconds / 60 % 60);
    if hours > 0 {
        format!("{hours}h{minutes}m{fraction}s")
    } else if minutes > 0 {
        format!("{minutes}m{fraction}s")
    } else {
        format!("{fraction}s")
    }
}

fn decimal(value: u128, unit: u128) -> String {
    let (whole, rest) = (value / unit, value % unit);
    if rest == 0 {
        return whole.to_string();
    }
    let width = unit.ilog10() as usize;
    let digits = format!("{rest:0width$}");
    format!("{whole}.{}", digits.trim_end_matches('0'))
}
