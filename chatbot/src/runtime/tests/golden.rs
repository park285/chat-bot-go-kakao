use std::collections::BTreeMap;

use http::StatusCode;
use serde::Deserialize;
use time::OffsetDateTime;

use super::super::cli::{self, Mode};
use super::super::flags::{FlagSet, Rejection, Spec};
use super::super::probe::Report;
use super::super::report;
use super::super::resolve::{self, parse_ids};

const GOLDEN: &str = include_str!("../testdata/cli.jsonl");

#[derive(Deserialize)]
#[serde(tag = "kind", rename_all = "lowercase")]
enum Row {
    Flags {
        set: String,
        args: Vec<String>,
        code: i32,
        stderr: Option<String>,
        values: BTreeMap<String, String>,
        rest: Vec<String>,
    },
    Ids {
        raw: String,
        ids: Vec<String>,
        error: String,
    },
    Failure {
        ms: i64,
        event: String,
        error: String,
        line: String,
    },
    Ready {
        status: u16,
        body: String,
        report: Option<String>,
    },
}

type FlagOutcome = (i32, String, BTreeMap<String, String>, Vec<String>);

fn flag_set(set: &str) -> FlagSet<'static> {
    let (name, specs): (&'static str, &'static [Spec]) = match set {
        "main" => ("chat-bot", cli::FLAGS),
        "resolve" => (resolve::COMMAND, resolve::FLAGS),
        _ => ("probe-ready-runtime", &[]),
    };
    FlagSet { name, specs }
}

fn parse(set: &str, args: &[String]) -> FlagOutcome {
    let flags = flag_set(set);
    let main = set == "main";
    match flags.parse(args) {
        Err(rejection) => {
            let code = if main && rejection == Rejection::Help {
                0
            } else {
                2
            };
            (code, flags.report(&rejection), BTreeMap::new(), Vec::new())
        }
        Ok(parsed) => {
            let valid = if main {
                Mode::from_flags(&parsed).is_some()
            } else {
                parsed.rest.is_empty()
            };
            let (code, stderr) = if valid {
                (-1, String::new())
            } else {
                (2, flags.usage())
            };
            let values = parsed
                .values
                .iter()
                .map(|(name, value)| ((*name).to_owned(), value.clone()))
                .collect();
            (code, stderr, values, parsed.rest)
        }
    }
}

fn ready(status: u16, body: &str) -> Option<String> {
    let status = StatusCode::from_u16(status).expect("status");
    Report::decode(status, body.as_bytes())
        .ok()
        .map(|report| serde_json::to_string(&report).expect("encode report"))
}

fn check(row: Row) -> Option<String> {
    match row {
        Row::Flags {
            set,
            args,
            code,
            stderr,
            values,
            rest,
        } => {
            let stderr = stderr.unwrap_or_else(|| flag_set(&set).usage());
            let got = parse(&set, &args);
            (got != (code, stderr, values, rest)).then(|| format!("{set} {args:?}: {got:?}"))
        }
        Row::Ids { raw, ids, error } => {
            let got = parse_ids(&raw)
                .map(|ids| ids.iter().map(i64::to_string).collect())
                .map_err(|error| error.to_string());
            let want = if error.is_empty() {
                Ok(ids)
            } else {
                Err(error)
            };
            (got != want).then(|| format!("ids {raw:?}: {got:?}"))
        }
        Row::Failure {
            ms,
            event,
            error,
            line,
        } => {
            let at = OffsetDateTime::from_unix_timestamp_nanos(i128::from(ms) * 1_000_000)
                .expect("time");
            let got = report::render(at, &event, &error);
            (got != line).then(|| format!("failure {error:?}: {got}"))
        }
        Row::Ready {
            status,
            body,
            report,
        } => {
            let got = ready(status, &body);
            (got != report).then(|| format!("ready {body:?}: {got:?}"))
        }
    }
}

#[test]
fn command_line_surfaces_match_the_golden_corpus() {
    let mismatches: Vec<String> = GOLDEN
        .lines()
        .map(|line| serde_json::from_str::<Row>(line).expect("golden row"))
        .filter_map(check)
        .collect();
    assert_eq!(mismatches, Vec::<String>::new());
}
