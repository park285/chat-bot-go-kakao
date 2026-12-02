use super::roster::RoomNames;
use crate::platform::plaintext::strip_bidi_controls;

const MILLISECOND_EPOCH_THRESHOLD: i64 = 1_000_000_000_000;
const SECONDS_PER_DAY: i64 = 86_400;
const KST_OFFSET_SECONDS: i64 = 9 * 3_600;
const DAYS_FROM_CIVIL_EPOCH: i64 = 719_468;
const DAYS_PER_ERA: i64 = 146_097;

pub const fn normalize_event_timestamp(timestamp: i64) -> i64 {
    if timestamp >= MILLISECOND_EPOCH_THRESHOLD || timestamp <= -MILLISECOND_EPOCH_THRESHOLD {
        timestamp / 1000
    } else {
        timestamp
    }
}

const fn civil_from_days(days: i64) -> (i64, i64, i64) {
    let shifted = days + DAYS_FROM_CIVIL_EPOCH;
    let era = shifted.div_euclid(DAYS_PER_ERA);
    let day_of_era = shifted.rem_euclid(DAYS_PER_ERA);
    let year_of_era =
        (day_of_era - day_of_era / 1460 + day_of_era / 36_524 - day_of_era / 146_096) / 365;
    let day_of_year = day_of_era - (365 * year_of_era + year_of_era / 4 - year_of_era / 100);
    let month_index = (5 * day_of_year + 2) / 153;
    let day = day_of_year - (153 * month_index + 2) / 5 + 1;
    let month = if month_index < 10 {
        month_index + 3
    } else {
        month_index - 9
    };
    let year = year_of_era + era * 400 + if month <= 2 { 1 } else { 0 };
    (year, month, day)
}

pub fn format_history_timestamp(timestamp: i64) -> String {
    let local = normalize_event_timestamp(timestamp).saturating_add(KST_OFFSET_SECONDS);
    let (year, month, day) = civil_from_days(local.div_euclid(SECONDS_PER_DAY));
    let second_of_day = local.rem_euclid(SECONDS_PER_DAY);
    format!(
        "{:02}{month:02}{day:02} {:02}:{:02}",
        year.unsigned_abs() % 100,
        second_of_day / 3_600,
        second_of_day % 3_600 / 60
    )
}

pub fn display_nickname(value: &str) -> String {
    strip_bidi_controls(value).trim().to_owned()
}

pub fn history_display_value(value: &str, placeholder: &str) -> String {
    match display_nickname(value) {
        visible if visible.is_empty() => placeholder.to_owned(),
        visible => visible,
    }
}

pub fn designated_name_line(
    user_id: &str,
    nickname: &str,
    names: Option<&RoomNames>,
) -> Option<String> {
    let designated = display_nickname(names?.get(user_id.trim())?);
    (!designated.is_empty() && designated != display_nickname(nickname))
        .then(|| format!("고정닉 : [{designated}]"))
}
