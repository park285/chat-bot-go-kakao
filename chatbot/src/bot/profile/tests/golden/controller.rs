use std::collections::HashMap;
use std::future::{Future, ready};
use std::io;
use std::num::NonZeroUsize;
use std::sync::{Arc, Mutex};

use serde_json::{Value, json};

use super::super::guard;
use super::text;
use crate::bot::profile::{
    Controller, HistoryEntry, Lookup, LookupError, MediaDownloader, Member, NicknameMatch,
    RoomNames, Roster,
};
use crate::bot::types::{
    ImageDownloadResult, ImageReplyCommand, IncomingMentionTarget, MessageContext, PolicyReplier,
    ReplyPolicy, ReplySender,
};
use crate::messages::Catalog;

const MESSAGES: &str = include_str!("../../../../../../configs/messages.ko.yml");

#[derive(Default)]
struct Out {
    replies: Vec<Value>,
    downloads: Vec<String>,
    images: Vec<Value>,
    calls: Vec<String>,
}

type Shared = Arc<Mutex<Out>>;

fn entries(value: &Value) -> Vec<HistoryEntry> {
    value
        .as_array()
        .into_iter()
        .flatten()
        .map(|entry| HistoryEntry {
            old_nickname: text(entry, "o").to_owned(),
            new_nickname: text(entry, "n").to_owned(),
            timestamp: entry["ts"].as_i64().expect("timestamp"),
        })
        .collect()
}

fn members(value: &Value) -> Vec<Member> {
    value
        .as_array()
        .into_iter()
        .flatten()
        .map(|member| Member {
            user_id: text(member, "u").to_owned(),
            nickname: text(member, "n").to_owned(),
        })
        .collect()
}

fn unavailable() -> LookupError {
    LookupError::Iris("golden", "iris down".into())
}

struct Stub {
    case: Value,
    out: Shared,
}

impl Stub {
    fn call(&self, call: String) {
        guard(&self.out).calls.push(call);
    }

    fn flagged<T>(flag: &Value, found: T) -> Result<T, LookupError> {
        if flag.as_bool().unwrap_or_default() {
            Err(unavailable())
        } else {
            Ok(found)
        }
    }

    fn image(&self) -> Result<String, LookupError> {
        match text(&self.case, "imageErr") {
            "fail" => Err(unavailable()),
            "notfound" => Err(LookupError::ImageNotFound),
            _ => self.case["image"]
                .as_str()
                .map(str::to_owned)
                .ok_or(LookupError::ImageNotFound),
        }
    }

    fn search(&self) -> Vec<NicknameMatch> {
        self.case["search"]
            .as_array()
            .into_iter()
            .flatten()
            .map(|found| NicknameMatch {
                user_id: text(found, "u").to_owned(),
                nickname: text(found, "n").to_owned(),
                history: entries(&found["h"]),
            })
            .collect()
    }
}

impl Lookup for Stub {
    fn profile_image(
        &self,
        _: &str,
        user_id: &str,
    ) -> impl Future<Output = Result<String, LookupError>> + Send {
        self.call(format!("image:{user_id}"));
        ready(self.image())
    }

    fn members(&self, _: &str) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send {
        self.call("members".to_owned());
        ready(Self::flagged(
            &self.case["membersErr"],
            members(&self.case["members"]),
        ))
    }

    fn members_by_user_id(
        &self,
        _: &str,
        user_ids: &[String],
    ) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send {
        let mut sorted = user_ids.to_vec();
        sorted.sort();
        self.call(format!("byid:{}", sorted.join(",")));
        let found = members(&self.case["members"])
            .into_iter()
            .filter(|member| user_ids.contains(&member.user_id))
            .collect();
        ready(Self::flagged(&self.case["membersErr"], found))
    }

    fn nickname_history(
        &self,
        _: &str,
        user_id: &str,
        limit: NonZeroUsize,
    ) -> impl Future<Output = Result<Vec<HistoryEntry>, LookupError>> + Send {
        self.call(format!("hist:{user_id}:{limit}"));
        ready(Self::flagged(
            &self.case["historyErr"][user_id],
            entries(&self.case["history"][user_id]),
        ))
    }

    fn search_nickname_exact(
        &self,
        _: &str,
        nickname: &str,
    ) -> impl Future<Output = Result<Vec<NicknameMatch>, LookupError>> + Send {
        self.call(format!("search:{nickname}"));
        ready(Self::flagged(&self.case["searchErr"], self.search()))
    }
}

struct Runtime {
    case: Value,
    out: Shared,
}

impl PolicyReplier for Runtime {
    fn send_reply_with_policy(
        &self,
        _: &MessageContext,
        message: &str,
        policy: ReplyPolicy,
    ) -> impl Future<Output = bool> + Send {
        guard(&self.out)
            .replies
            .push(json!([message, policy.failure_log]));
        ready(true)
    }
}

impl ReplySender for Runtime {
    type Error = io::Error;

    fn send_image_reply(
        &self,
        command: ImageReplyCommand,
    ) -> impl Future<Output = Result<(), Self::Error>> + Send {
        guard(&self.out).images.push(json!([
            command.room_id,
            command.mime_type,
            command.image_data.len(),
            command.client_request_id,
            command.thread_id,
        ]));
        let failed = self.case["sendErr"].as_bool().unwrap_or_default();
        ready(if failed {
            Err(io::Error::other("send failed"))
        } else {
            Ok(())
        })
    }
}

impl MediaDownloader for Runtime {
    type Error = io::Error;

    fn download_profile_media(
        &self,
        url: &str,
    ) -> impl Future<Output = Result<ImageDownloadResult, Self::Error>> + Send {
        guard(&self.out).downloads.push(url.to_owned());
        let size = self.case["size"].as_u64().unwrap_or_default();
        let size = usize::try_from(size).expect("media size fits");
        ready(if text(&self.case, "media") == "fail" {
            Err(io::Error::other("download failed"))
        } else {
            Ok(ImageDownloadResult {
                data: vec![0; size].into(),
                mime_type: text(&self.case, "mime").to_owned(),
            })
        })
    }
}

fn designated(case: &Value) -> HashMap<String, RoomNames> {
    let rooms = case["designated"].as_object().into_iter().flatten();
    rooms
        .map(|(room, users)| {
            let names = users.as_object().into_iter().flatten();
            let names = names
                .map(|(user, name)| (user.clone(), name.as_str().unwrap_or_default().to_owned()));
            (room.clone(), names.collect())
        })
        .collect()
}

fn positive(limit: &Value) -> Option<NonZeroUsize> {
    usize::try_from(limit.as_i64()?)
        .ok()
        .and_then(NonZeroUsize::new)
}

fn limits(case: &Value) -> HashMap<String, HashMap<String, NonZeroUsize>> {
    let rooms = case["limits"].as_object().into_iter().flatten();
    rooms
        .map(|(room, users)| {
            let users = users.as_object().into_iter().flatten();
            let limits = users.filter_map(|(user, limit)| Some((user.clone(), positive(limit)?)));
            (room.clone(), limits.collect())
        })
        .collect()
}

fn mention(value: &Value) -> IncomingMentionTarget {
    IncomingMentionTarget {
        user_id: text(value, "u").to_owned(),
        nickname: text(value, "n").to_owned(),
        at: value["at"]
            .as_array()
            .into_iter()
            .flatten()
            .filter_map(Value::as_i64)
            .collect(),
        len: value["len"].as_i64().unwrap_or_default(),
    }
}

fn context(case: &Value) -> MessageContext {
    MessageContext {
        room_id: text(case, "room").to_owned(),
        user_id: text(case, "user").to_owned(),
        chat_log_id: text(case, "chatLog").to_owned(),
        thread_id: text(case, "thread").to_owned(),
        thread_scope: case["scope"].as_i64().unwrap_or_default(),
        mentions: case["mentions"]
            .as_array()
            .into_iter()
            .flatten()
            .map(mention)
            .collect(),
        ..MessageContext::default()
    }
}

async fn without_prompt(
    controller: &Controller<Runtime, Stub>,
    meta: &MessageContext,
    command: &str,
) {
    match command {
        "whotip" => controller.who_usage(meta).await,
        "nicktip" => controller.nick_search_usage(meta).await,
        "profiletip" => controller.profile_usage(meta).await,
        _ => controller.designated_list(meta).await,
    }
}

async fn run(controller: &Controller<Runtime, Stub>, case: &Value) {
    let meta = context(case);
    let prompt = text(case, "prompt");
    match text(case, "cmd") {
        "who" => controller.who(&meta, prompt).await,
        "nick" => controller.nick_search(&meta, prompt).await,
        "profile" => controller.profile(&meta, prompt).await,
        "dsearch" => controller.designated_search(&meta, prompt).await,
        command => without_prompt(controller, &meta, command).await,
    }
}

pub(super) async fn evaluate(case: &Value) -> Value {
    let out = Shared::default();
    let lookup = case.get("lookup").filter(|lookup| !lookup.is_null());
    let lookup = lookup.map(|lookup| Stub {
        case: lookup.clone(),
        out: Arc::clone(&out),
    });
    let runtime = Runtime {
        case: case.clone(),
        out: Arc::clone(&out),
    };
    let roster = Roster::new(designated(case), limits(case));
    let catalog = Catalog::from_yaml(MESSAGES).expect("message catalog");
    let controller = Controller::new(runtime, lookup, Arc::new(roster), Arc::new(catalog));
    run(&controller, case).await;
    let out = guard(&out);
    json!({"replies": out.replies, "downloads": out.downloads, "images": out.images, "calls": out.calls})
}
