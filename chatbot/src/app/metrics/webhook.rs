use std::array;
use std::sync::Arc;
use std::sync::atomic::{AtomicU64, Ordering};
use std::time::Duration;

use super::text;

const PREFIX: &str = "chat_bot_webhook_";
const BUCKETS: [f64; 14] = [
    0.005, 0.01, 0.025, 0.05, 0.1, 0.25, 0.5, 1.0, 2.5, 5.0, 10.0, 30.0, 60.0, 120.0,
];

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
enum Counter {
    Requests,
    Unauthorized,
    BadRequest,
    Duplicates,
    EnqueueFailures,
    Accepted,
}

impl Counter {
    const ALL: [Self; 6] = [
        Self::Requests,
        Self::Unauthorized,
        Self::BadRequest,
        Self::Duplicates,
        Self::EnqueueFailures,
        Self::Accepted,
    ];

    const fn name(self) -> &'static str {
        match self {
            Self::Requests => "requests_total",
            Self::Unauthorized => "unauthorized_total",
            Self::BadRequest => "bad_request_total",
            Self::Duplicates => "duplicates_total",
            Self::EnqueueFailures => "enqueue_failures_total",
            Self::Accepted => "accepted_total",
        }
    }

    const fn help(self) -> &'static str {
        match self {
            Self::Requests => "Total number of inbound webhook requests.",
            Self::Unauthorized => {
                "Total number of webhook requests rejected due to token mismatch."
            }
            Self::BadRequest => "Total number of webhook requests rejected due to invalid JSON.",
            Self::Duplicates => {
                "Total number of duplicate webhook requests short-circuited by deduplication."
            }
            Self::EnqueueFailures => {
                "Total number of webhook requests rejected because durable admission failed."
            }
            Self::Accepted => {
                "Total number of webhook requests accepted for asynchronous processing."
            }
        }
    }
}

#[derive(Default)]
struct Histogram {
    counts: [AtomicU64; BUCKETS.len()],
    sum_bits: AtomicU64,
    total: AtomicU64,
}

impl Histogram {
    fn observe(&self, value: f64) {
        self.total.fetch_add(1, Ordering::Relaxed);
        let mut current = self.sum_bits.load(Ordering::Relaxed);
        while let Err(actual) = self.sum_bits.compare_exchange_weak(
            current,
            (f64::from_bits(current) + value).to_bits(),
            Ordering::Relaxed,
            Ordering::Relaxed,
        ) {
            current = actual;
        }
        if let Some(index) = BUCKETS.iter().position(|bound| value <= *bound) {
            self.counts[index].fetch_add(1, Ordering::Relaxed);
        }
    }

    fn write(&self, out: &mut String, name: &str, help: &str) {
        text::header(out, name, help, "histogram");
        let bucket = format!("{name}_bucket");
        let mut running = 0_u64;
        for (bound, count) in BUCKETS.iter().zip(&self.counts) {
            running += count.load(Ordering::Relaxed);
            let bound = text::format_float(*bound);
            text::sample(out, &bucket, Some(("le", &bound)), &running.to_string());
        }
        let total = self.total.load(Ordering::Relaxed).to_string();
        text::sample(out, &bucket, Some(("le", "+Inf")), &total);
        let sum = f64::from_bits(self.sum_bits.load(Ordering::Relaxed));
        text::sample(out, &format!("{name}_sum"), None, &text::format_float(sum));
        text::sample(out, &format!("{name}_count"), None, &total);
    }
}

#[derive(Default)]
pub struct WebhookMetrics {
    counters: [AtomicU64; Counter::ALL.len()],
    handler_duration: Histogram,
    decode_latency: Histogram,
}

impl WebhookMetrics {
    fn add(&self, counter: Counter) {
        self.counters[counter as usize].fetch_add(1, Ordering::Relaxed);
    }

    pub(super) fn write(&self, out: &mut String) {
        let values: [u64; Counter::ALL.len()] =
            array::from_fn(|index| self.counters[index].load(Ordering::Relaxed));
        for (counter, value) in Counter::ALL.into_iter().zip(values) {
            let name = format!("{PREFIX}{}", counter.name());
            text::counter(out, &name, counter.help(), value);
        }
        self.handler_duration.write(
            out,
            "chat_bot_webhook_handler_duration_seconds",
            "Webhook durable admission duration in seconds.",
        );
        self.decode_latency.write(
            out,
            "chat_bot_webhook_decode_latency_seconds",
            "Webhook request JSON decode latency in seconds.",
        );
    }
}

pub(in crate::app) struct Observer(pub Arc<WebhookMetrics>);

impl iris_client::webhook::Metrics for Observer {
    fn observe_request(&self) {
        self.0.add(Counter::Requests);
    }

    fn observe_unauthorized(&self) {
        self.0.add(Counter::Unauthorized);
    }

    fn observe_bad_request(&self) {
        self.0.add(Counter::BadRequest);
    }

    fn observe_duplicate(&self) {
        self.0.add(Counter::Duplicates);
    }

    fn observe_enqueue_failure(&self) {
        self.0.add(Counter::EnqueueFailures);
    }

    fn observe_accepted(&self) {
        self.0.add(Counter::Accepted);
    }

    fn observe_decode_latency(&self, elapsed: Duration) {
        self.0.decode_latency.observe(elapsed.as_secs_f64());
    }

    fn observe_handler_duration(&self, elapsed: Duration) {
        self.0.handler_duration.observe(elapsed.as_secs_f64());
    }
}
