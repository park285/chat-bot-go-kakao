use super::text::{self, Family};
use crate::platform::logging::stats;

const STDOUT_DROPPED: Family = Family::counter(
    "iris_stack_logging_stdout_dropped_total",
    "Total stdout log copies dropped by admission or target write failures.",
);
const STDOUT_TRUNCATED: Family = Family::counter(
    "iris_stack_logging_stdout_truncated_total",
    "Total oversized stdout log copies successfully written as truncated JSON.",
);
const FILE_WRITE_FAILED: Family = Family::counter(
    "iris_stack_logging_file_write_failed_total",
    "Total file log writes that returned an error or short write.",
);

pub(super) fn write(out: &mut String) {
    let stats = stats();
    text::counter(out, &STDOUT_DROPPED, stats.stdout_dropped);
    text::counter(out, &STDOUT_TRUNCATED, stats.stdout_truncated);
    text::counter(out, &FILE_WRITE_FAILED, stats.file_write_failed);
}
