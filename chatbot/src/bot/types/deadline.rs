use std::time::Duration;

use tokio::time::Instant;

pub fn request_timeout_remaining(deadline: Instant) -> Duration {
    deadline.saturating_duration_since(Instant::now())
}
