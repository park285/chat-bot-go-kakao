use std::sync::Arc;

use tokio::time::{Instant, Interval, MissedTickBehavior, interval_at};

use super::diagnostics::BacklogSchedule;
use super::item::{self, Slot};
use super::processing::Dispatcher;
use super::shared::Shared;
use crate::storage::webhook_inbox::Item;

struct Consumer<D> {
    shared: Arc<Shared>,
    dispatcher: Arc<D>,
    schedule: BacklogSchedule,
}

pub(super) async fn run<D: Dispatcher>(shared: Arc<Shared>, dispatcher: Arc<D>) {
    let period = shared.settings.poll_interval;
    let mut ticks = interval_at(Instant::now() + period, period);
    ticks.set_missed_tick_behavior(MissedTickBehavior::Delay);
    let mut consumer = Consumer {
        shared,
        dispatcher,
        schedule: BacklogSchedule::default(),
    };
    while !consumer.shared.loops.is_cancelled() {
        consumer.poll().await;
        if !consumer.idle(&mut ticks).await {
            break;
        }
    }
}

impl<D: Dispatcher> Consumer<D> {
    async fn poll(&mut self) {
        let now = Instant::now();
        let available = self.shared.capacity.available(&self.shared.settings);
        if available > 0 {
            self.claim(available.min(self.shared.settings.claim_batch_size))
                .await;
        }
        self.shared.refresh_backlog(&mut self.schedule, now).await;
    }

    async fn claim(&self, limit: usize) {
        match self.shared.repo.claim(limit).await {
            Ok(claimed) => {
                self.shared
                    .record_decode_failures(&claimed.decode_failed_row_ids);
                for item in claimed.items {
                    self.spawn(item);
                }
            }
            Err(error) if self.shared.quiet(&error) => {}
            Err(error) => tracing::warn!(
                error = &error as &(dyn std::error::Error + 'static),
                "webhook_inbox_claim_failed"
            ),
        }
    }

    fn spawn(&self, item: Item) {
        let slot = Slot::claim(&self.shared, &item);
        let task = item::run(
            Arc::clone(&self.shared),
            Arc::clone(&self.dispatcher),
            item,
            slot,
        );
        self.shared.tasks.spawn(task);
    }

    async fn idle(&self, ticks: &mut Interval) -> bool {
        tokio::select! {
            biased;
            () = self.shared.loops.cancelled() => false,
            () = self.shared.wake.notified() => true,
            _ = ticks.tick() => true,
        }
    }
}

impl Shared {
    pub(super) async fn refresh_backlog(&self, schedule: &mut BacklogSchedule, now: Instant) {
        if schedule.active_due(now) {
            self.refresh_active().await;
        }
        if schedule.terminal_due(now) && self.refresh_terminal().await {
            schedule.terminal_refreshed(now);
        }
    }

    async fn refresh_active(&self) {
        match self.repo.active_backlog().await {
            Ok(active) => self.ledger().backlog.oldest_retry_age = active.oldest_retry_age,
            Err(error) if self.quiet(&error) => {}
            Err(error) => tracing::warn!(
                error = &error as &(dyn std::error::Error + 'static),
                "webhook_inbox_active_snapshot_failed"
            ),
        }
    }

    async fn refresh_terminal(&self) -> bool {
        match self.repo.terminal_backlog().await {
            Ok(terminal) => {
                let mut ledger = self.ledger();
                ledger.backlog.dead = terminal.dead;
                ledger.backlog.unresolved_dead = terminal.unresolved_dead;
                ledger.backlog.oldest_dead_age = terminal.oldest_dead_age;
                true
            }
            Err(error) => {
                if !self.quiet(&error) {
                    tracing::warn!(
                        error = &error as &(dyn std::error::Error + 'static),
                        "webhook_inbox_terminal_snapshot_failed"
                    );
                }
                false
            }
        }
    }
}
