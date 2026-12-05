use std::fs;

use super::text::{self, Family};

const USER_HZ: f64 = 100.0;
const HIGH_WORD: f64 = 4_294_967_296.0;

const RESIDENT: Family = Family::gauge(
    "process_resident_memory_bytes",
    "Resident memory size in bytes.",
);
const CPU: Family = Family::counter(
    "process_cpu_seconds_total",
    "Total user and system CPU time spent in seconds.",
);

pub(super) fn write(out: &mut String) {
    if let Some(bytes) = fs::read_to_string("/proc/self/status")
        .ok()
        .and_then(|status| resident_bytes(&status))
    {
        text::gauge(out, &RESIDENT, &bytes.to_string());
    }
    if let Some(seconds) = fs::read_to_string("/proc/self/stat")
        .ok()
        .and_then(|stat| cpu_seconds(&stat))
    {
        CPU.header(out);
        text::sample(out, CPU.name, "", &gotext::float::format_g(seconds));
    }
}

pub(super) fn resident_bytes(status: &str) -> Option<u64> {
    let line = status
        .lines()
        .find_map(|line| line.strip_prefix("VmRSS:"))?;
    let mut fields = line.split_ascii_whitespace();
    let kibibytes: u64 = fields.next()?.parse().ok()?;
    (fields.next()? == "kB").then(|| kibibytes.checked_mul(1024))?
}

pub(super) fn cpu_seconds(stat: &str) -> Option<f64> {
    let (_, after_command) = stat.rsplit_once(')')?;
    let mut fields = after_command.split_ascii_whitespace().skip(11);
    let user: u64 = fields.next()?.parse().ok()?;
    let system: u64 = fields.next()?.parse().ok()?;
    let ticks = user.checked_add(system)?;
    let high = u32::try_from(ticks >> 32).ok()?;
    let low = u32::try_from(ticks & u64::from(u32::MAX)).ok()?;
    Some(f64::from(high).mul_add(HIGH_WORD, f64::from(low)) / USER_HZ)
}
