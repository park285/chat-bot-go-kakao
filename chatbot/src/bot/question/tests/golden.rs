use std::sync::Arc;
use std::time::Duration;

use serde::Deserialize;

use crate::bot::question::{
    Dashboard, Draft, Layout, Replies, StatusSnapshot, Timeouts, sanitized_status_name,
};
use crate::bot::questionhelp::Help;
use crate::bot::types::MessageContext;
use crate::bot::usage::{Answer, Content, ReplyState, Repository, Tokens};
use crate::messages::Catalog;
use crate::tests::support::TempState;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const MESSAGES: &str = include_str!("../../../../../configs/messages.ko.yml");

#[derive(Deserialize)]
#[serde(tag = "kind", rename_all = "snake_case")]
enum Case {
    Name(NameCase),
    Dashboard(DashboardCase),
    Stage(StageCase),
}

#[derive(Deserialize)]
struct NameCase {
    name: String,
    want: String,
    previous: Option<String>,
    reason: Option<String>,
}

#[derive(Deserialize)]
struct DashboardCase {
    name: String,
    layout: String,
    template: String,
    thread: String,
    image: String,
    usage: String,
    want: String,
    previous: Option<String>,
    reason: Option<String>,
}

#[derive(Deserialize)]
struct StageCase {
    id: u64,
    reply_kind: String,
    canonical: String,
    user: String,
    room: String,
    thread_id: String,
    thread_scope: i64,
    thread_replies: Option<bool>,
    graft: bool,
    active_session: String,
    rich: bool,
    text: String,
    total: u64,
    model: String,
    want: Option<StoredColumns>,
}

#[derive(Debug, Deserialize, PartialEq, Eq)]
struct StoredColumns {
    thread_id: String,
    thread_scope: i64,
    client_request_id: String,
    active_session: String,
    session_thread: String,
    state: String,
}

fn cases() -> Vec<Case> {
    GOLDEN
        .lines()
        .map(|line| serde_json::from_str(line).expect("golden line parses"))
        .collect()
}

fn assert_explained(previous: Option<&String>, reason: Option<&String>) {
    assert_eq!(
        previous.is_some(),
        reason.is_some_and(|reason| !reason.is_empty())
    );
}

struct Catalogs {
    repository: Catalog,
    pipe: Catalog,
    compact_only: Catalog,
    none: Catalog,
}

impl Catalogs {
    fn load() -> Self {
        let parse = |yaml: &str| Catalog::from_yaml(yaml).expect("parse catalog");
        Self {
            repository: parse(MESSAGES),
            pipe: parse(
                "bot:\n  status:\n    dashboard: \"{Name}|{Thread}|{Image}|{Usage}|{Help}\"\n    dashboard_with_help: \"H:{Name}|{Thread}|{Image}|{Usage}|{Help}\"\n",
            ),
            compact_only: parse("bot:\n  status:\n    dashboard: \"{Name}/{Usage}/{Thread}\"\n"),
            none: parse("bot:\n  other: x\n"),
        }
    }

    fn named(&self, template: &str) -> &Catalog {
        match template {
            "repository" => &self.repository,
            "pipe" => &self.pipe,
            "compact_only" => &self.compact_only,
            _ => &self.none,
        }
    }
}

#[test]
fn golden_names_and_dashboards_render_their_recorded_text() {
    let help = Help::embedded().expect("embedded help");
    let catalogs = Catalogs::load();
    let mut checked = 0;
    for case in cases() {
        match case {
            Case::Name(case) => {
                assert_explained(case.previous.as_ref(), case.reason.as_ref());
                assert_eq!(
                    sanitized_status_name(&case.name),
                    case.want,
                    "{:?}",
                    case.name
                );
            }
            Case::Dashboard(case) => {
                assert_explained(case.previous.as_ref(), case.reason.as_ref());
                let layout = if case.layout == "with_help" {
                    Layout::WithHelp
                } else {
                    Layout::Compact
                };
                let status = StatusSnapshot {
                    thread: case.thread,
                    image: case.image,
                    usage: case.usage,
                };
                let dashboard = Dashboard::new(catalogs.named(&case.template), help.plaintext());
                assert_eq!(
                    dashboard.render(&case.name, layout, &status),
                    case.want,
                    "{:?}",
                    case.name
                );
            }
            Case::Stage(_) => continue,
        }
        checked += 1;
    }
    assert!(checked > 500, "{checked}");
}

impl StageCase {
    fn meta(&self) -> MessageContext {
        MessageContext {
            canonical_message_id: self.canonical.clone(),
            user_id: self.user.clone(),
            room_id: self.room.clone(),
            thread_id: self.thread_id.clone(),
            thread_scope: self.thread_scope,
            thread_replies: self.thread_replies,
            thread_from_chat_log_graft: self.graft,
            active_session_id: self.active_session.clone(),
            ..MessageContext::default()
        }
    }

    fn draft(&self) -> Draft {
        let content = if self.reply_kind == "notice" {
            Content::Notice
        } else {
            Content::Answer(Box::new(Answer {
                storage_text: self.text.clone(),
                tokens: Tokens {
                    total: self.total,
                    ..Tokens::default()
                },
                model: self.model.clone(),
                ..Answer::default()
            }))
        };
        Draft {
            rich_text: self.rich,
            reply_text: self.text.clone(),
            content,
        }
    }

    async fn replay(&self, replies: &Replies, repository: &Repository) -> Option<StoredColumns> {
        let meta = self.meta();
        replies.stage_reply(&meta, self.draft(), None).await.ok()?;
        if self.id % 3 >= 1 {
            replies.mark_delivered(&meta).await.expect("mark delivered");
        }
        if self.id % 3 == 2 {
            replies.clear(&meta).await.expect("clear");
        }
        let stored = repository
            .load_reply(&self.canonical)
            .await
            .expect("load")
            .expect("stored");
        let answer = stored.reply.content.answer().cloned().unwrap_or_default();
        Some(StoredColumns {
            thread_id: stored.reply.thread_id,
            thread_scope: stored.reply.thread_scope,
            client_request_id: stored.reply.client_request_id,
            active_session: answer.active_session_id,
            session_thread: answer.session_thread_id,
            state: state_name(stored.state).to_owned(),
        })
    }
}

const fn state_name(state: ReplyState) -> &'static str {
    match state {
        ReplyState::Staged => "staged",
        ReplyState::Delivered => "delivered",
        ReplyState::Blocked => "blocked",
        ReplyState::Finalized => "finalized",
        ReplyState::Canceled => "canceled",
    }
}

#[tokio::test]
async fn golden_staged_rows_keep_their_recorded_columns() {
    let state = TempState::open().await;
    let repository = Repository::new(Arc::clone(&state.db));
    let timeouts = Timeouts {
        lookup: Duration::from_secs(5),
        write: Duration::from_secs(5),
    };
    let replies = Replies::new(repository.clone(), timeouts);
    let mut checked = 0;
    for case in cases() {
        let Case::Stage(case) = case else { continue };
        assert_eq!(
            case.replay(&replies, &repository).await,
            case.want,
            "{}",
            case.canonical
        );
        checked += 1;
    }
    assert!(checked >= 40, "{checked}");
    state.close().await;
}
