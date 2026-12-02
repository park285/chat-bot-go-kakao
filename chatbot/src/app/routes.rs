use iris_client::webhook::PATH_WEBHOOK;

use super::settings::Settings;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub(super) enum Route {
    Webhook,
    Health,
    Ready,
    ReadyRuntime,
    Metrics,
    Workers,
}

pub(super) struct Table {
    entries: Vec<(&'static str, Route)>,
}

impl Table {
    pub(super) fn ingress(settings: &Settings) -> Self {
        let mut entries = vec![(PATH_WEBHOOK, Route::Webhook)];
        if settings.metrics.enabled && settings.metrics.public {
            entries.push(("/metrics", Route::Metrics));
        }
        if settings.ready.runtime_public && !settings.ready_runtime_withheld {
            entries.push(("/ready/runtime", Route::ReadyRuntime));
        }
        entries.extend([("/health", Route::Health), ("/ready", Route::Ready)]);
        Self { entries }
    }

    pub(super) fn listener() -> Self {
        Self {
            entries: vec![
                ("/metrics", Route::Metrics),
                ("/diagnostics/workers", Route::Workers),
            ],
        }
    }

    pub(super) fn find(&self, path: &str) -> Option<Route> {
        self.entries
            .iter()
            .find(|(pattern, _)| *pattern == path)
            .map(|(_, route)| *route)
    }
}
