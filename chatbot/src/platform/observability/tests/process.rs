use super::render;
use crate::platform::observability::Metrics;
use crate::platform::observability::process::{cpu_seconds, resident_bytes};

#[test]
fn resident_memory_reads_vmrss_in_kibibytes() {
    let status = "Name:\tchat-bot\nVmPeak:\t  9000 kB\nVmRSS:\t   1536 kB\nThreads:\t4\n";
    assert_eq!(resident_bytes(status), Some(1536 * 1024));
    assert_eq!(resident_bytes("VmRSS:\t12 MB\n"), None);
    assert_eq!(resident_bytes("VmRSS:\n"), None);
    assert_eq!(resident_bytes("VmHWM:\t1 kB\n"), None);
    assert_eq!(resident_bytes(&format!("VmRSS:\t{} kB\n", u64::MAX)), None);
}

#[test]
fn cpu_seconds_sum_user_and_system_ticks_after_the_command_name() {
    let stat = "4242 (chat bot) (x)) S 1 2 3 4 5 6 7 8 9 10 250 150 0 0 20 0 4 0 77";
    assert_eq!(cpu_seconds(stat), Some(4.0));
    let ticks = |user: u64| format!("1 (a) S 1 2 3 4 5 6 7 8 9 10 {user} 0");
    assert_eq!(
        cpu_seconds(&ticks(401))
            .map(gotext::float::format_g)
            .as_deref(),
        Some("4.01")
    );
    assert_eq!(
        cpu_seconds(&ticks(7))
            .map(gotext::float::format_g)
            .as_deref(),
        Some("0.07")
    );
    assert_eq!(
        cpu_seconds(&ticks(1 << 53))
            .map(gotext::float::format_g)
            .as_deref(),
        Some("9.007199254740992e+13")
    );
    assert_eq!(cpu_seconds("4242 chat S 1 2"), None);
    assert_eq!(cpu_seconds("4242 (a) S 1 2 3 4 5 6 7 8 9 10 x 1"), None);
    assert_eq!(
        cpu_seconds(&format!("1 (a) S 1 2 3 4 5 6 7 8 9 10 {} 1", u64::MAX)),
        None
    );
}

#[test]
fn live_process_reports_resident_memory_and_cpu_time() {
    let text = render(&Metrics::default());
    let value = |name: &str| {
        text.lines()
            .find_map(|line| line.strip_prefix(name))
            .and_then(|rest| rest.trim().parse::<f64>().ok())
    };
    assert!(
        value("process_resident_memory_bytes ").is_some_and(|rss| rss > 0.0),
        "{text}"
    );
    assert!(
        value("process_cpu_seconds_total ").is_some_and(|cpu| cpu >= 0.0),
        "{text}"
    );
    assert!(text.ends_with('\n'));
}
