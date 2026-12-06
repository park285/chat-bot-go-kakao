use std::time::Duration;

use http::StatusCode;

#[cfg(test)]
mod tests;

pub const MAX_SAMPLES: usize = 1 << 20;

pub struct Measurement {
    pub latency: Duration,
    pub bytes: usize,
    pub status: StatusCode,
}

#[derive(Clone, Copy)]
pub struct Run<'a> {
    pub transport: &'a str,
    pub url: &'a str,
    pub duration: Duration,
    pub concurrency: usize,
}

pub struct Tally {
    samples: Vec<Duration>,
    ok: u64,
    min: Duration,
    max: Duration,
    bytes: u64,
    failures: u64,
    status_failures: u64,
    first_error: Option<String>,
    random: u64,
}

impl Default for Tally {
    fn default() -> Self {
        Self {
            samples: Vec::new(),
            ok: 0,
            min: Duration::MAX,
            max: Duration::ZERO,
            bytes: 0,
            failures: 0,
            status_failures: 0,
            first_error: None,
            random: 0x9E37_79B9_7F4A_7C15,
        }
    }
}

impl Tally {
    pub fn record(&mut self, measured: Result<Measurement, String>) {
        let measured = measured.and_then(|measurement| {
            if measurement.status.is_success() {
                Ok(measurement)
            } else {
                self.status_failures += 1;
                Err(format!("status {}", measurement.status.as_u16()))
            }
        });
        match measured {
            Ok(measurement) => self.accept(&measurement),
            Err(error) => {
                self.failures += 1;
                self.first_error.get_or_insert(error);
            }
        }
    }

    fn accept(&mut self, measurement: &Measurement) {
        self.ok += 1;
        self.bytes += u64::try_from(measurement.bytes).unwrap_or(u64::MAX);
        self.min = self.min.min(measurement.latency);
        self.max = self.max.max(measurement.latency);
        if self.samples.len() < MAX_SAMPLES {
            self.samples.push(measurement.latency);
            return;
        }
        let slot = self.next_random() % self.ok;
        if let Some(sample) = usize::try_from(slot)
            .ok()
            .and_then(|slot| self.samples.get_mut(slot))
        {
            *sample = measurement.latency;
        }
    }

    const fn next_random(&mut self) -> u64 {
        self.random ^= self.random << 13;
        self.random ^= self.random >> 7;
        self.random ^= self.random << 17;
        self.random
    }

    pub const fn passed(&self) -> bool {
        self.ok > 0 && self.failures == 0
    }

    pub fn percentiles(&self) -> [Duration; 5] {
        if self.ok == 0 {
            return [Duration::ZERO; 5];
        }
        let mut sorted = self.samples.clone();
        sorted.sort_unstable();
        let at = |permille: usize| {
            let last = sorted.len().saturating_sub(1);
            sorted
                .get(last * permille / 1000)
                .copied()
                .unwrap_or_default()
        };
        [self.min, at(500), at(950), at(990), self.max]
    }

    pub fn summary(&self, run: &Run<'_>, elapsed: Duration) -> Vec<String> {
        let Run {
            transport,
            url,
            duration,
            concurrency,
        } = *run;
        let seconds = elapsed.as_secs_f64();
        let ok = u32::try_from(self.ok).map_or_else(|_| f64::from(u32::MAX), f64::from);
        let rps = if seconds > 0.0 { ok / seconds } else { 0.0 };
        let [min, p50, p95, p99, max] = self.percentiles().map(chatbot::platform::duration::format);
        let mut lines = vec![
            format!(
                "transport={transport} url={url} duration={} concurrency={concurrency} total={} ok={} fail={} status_fail={} rps={rps:.2} bytes={}",
                chatbot::platform::duration::format(duration),
                self.ok + self.failures,
                self.ok,
                self.failures,
                self.status_failures,
                self.bytes,
            ),
            format!("latency min={min} p50={p50} p95={p95} p99={p99} max={max}"),
        ];
        if let Some(error) = &self.first_error {
            lines.push(format!("first_error={error}"));
        }
        lines
    }
}
