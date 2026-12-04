use serde::Deserialize;

use crate::bot::parse::Command;
use crate::bot::service::dispatch::{
    ChatRoute, CoreRoute, DrawRoute, ImageRoute, ProfileRoute, QuestionRoute, Route, SessionRoute,
};

const GOLDEN: &str = include_str!("../dispatch/testdata/routes.jsonl");

#[derive(Deserialize, Debug, PartialEq, Eq)]
struct Emoticon {
    pack: String,
    query: String,
    sub: String,
}

#[derive(Deserialize)]
struct Case {
    text: String,
    handler: Option<String>,
    prompt: String,
    #[serde(default)]
    emoticon: Option<Emoticon>,
    #[serde(default)]
    previous: Option<String>,
    #[serde(default)]
    reason: Option<String>,
}

const fn core_label(route: CoreRoute<'_>) -> &'static str {
    match route {
        CoreRoute::RoomId => "core.room_id",
        CoreRoute::UserId => "core.user_id",
        CoreRoute::ThreadReplies(true) => "core.thread_replies_on",
        CoreRoute::ThreadReplies(false) => "core.thread_replies_off",
        CoreRoute::PersonaStatus => "core.persona_status",
        CoreRoute::PersonaSet(_) => "core.persona_set",
        CoreRoute::Hangang => "core.hangang",
        CoreRoute::Emoticon(_) => "core.emoticon",
        CoreRoute::Convert(_) => "core.convert",
        CoreRoute::ConvertUsage => "core.convert_usage",
        CoreRoute::Stock(_) => "core.stock",
    }
}

const fn named_label(route: &Route<'_>) -> &'static str {
    match route {
        Route::Profile(ProfileRoute::Profile(_)) => "profile.profile",
        Route::Profile(ProfileRoute::ProfileUsage) => "profile.profile_usage",
        Route::Profile(ProfileRoute::Who(_)) => "profile.who",
        Route::Profile(ProfileRoute::WhoUsage) => "profile.who_usage",
        Route::Profile(ProfileRoute::NickSearch(_)) => "profile.nick_search",
        Route::Profile(ProfileRoute::NickSearchUsage) => "profile.nick_search_usage",
        Route::Profile(ProfileRoute::DesignatedList) => "profile.designated_list",
        Route::Profile(ProfileRoute::DesignatedSearch(_)) => "profile.designated_search",
        Route::Session(SessionRoute::Reset) => "session.reset",
        Route::Session(SessionRoute::List) => "session.list",
        Route::Session(SessionRoute::Load(_)) => "session.load",
        Route::Session(SessionRoute::New) => "session.new",
        Route::Session(SessionRoute::Delete(_)) => "session.delete",
        Route::Session(SessionRoute::Pin(_)) => "session.pin",
        Route::Session(SessionRoute::Unpin(_)) => "session.unpin",
        _ => "",
    }
}

fn label(route: &Route<'_>) -> &'static str {
    match route {
        Route::Question(QuestionRoute::Ask) => "question.ask",
        Route::Question(QuestionRoute::Usage { text_only: false }) => "question.usage",
        Route::Question(QuestionRoute::Usage { text_only: true }) => "question.usage_text",
        Route::Core(core) => core_label(*core),
        Route::Image(ImageRoute::Ask) => "image.ask",
        Route::Image(ImageRoute::Usage) => "image.usage",
        Route::Draw(DrawRoute::Create(_)) => "draw.create",
        Route::Draw(DrawRoute::Usage) => "draw.usage",
        Route::Chat(ChatRoute::Summary) => "chat.summary",
        Route::Chat(ChatRoute::Volume) => "chat.volume",
        Route::Chat(ChatRoute::Stats(_)) => "chat.stats",
        Route::Admin(_) => "admin",
        named => named_label(named),
    }
}

fn emoticon(route: Option<&Route<'_>>) -> Option<Emoticon> {
    match route {
        Some(Route::Core(CoreRoute::Emoticon(command))) => Some(Emoticon {
            pack: command.pack.to_owned(),
            query: command.query().to_owned(),
            sub: command.sub_arg(),
        }),
        _ => None,
    }
}

#[test]
fn command_text_reaches_the_same_handler_with_the_same_prompt() {
    let mut checked = 0;
    for line in GOLDEN.lines() {
        let case: Case = serde_json::from_str(line).expect("golden line");
        let command = Command::parse(&case.text);
        let prompt = command
            .as_ref()
            .and_then(Command::prompt)
            .unwrap_or_default();
        let route = command.and_then(Route::of);
        let routed = route.as_ref().map(|route| label(route).to_owned());
        assert_eq!(routed, case.handler, "{:?}", case.text);
        assert_eq!(emoticon(route.as_ref()), case.emoticon, "{:?}", case.text);
        if case.handler.is_some() {
            assert_eq!(prompt, case.prompt, "{:?}", case.text);
        }
        assert_eq!(
            case.previous.is_some(),
            case.reason.is_some(),
            "{:?}",
            case.text
        );
        checked += 1;
    }
    assert!(checked >= 1000, "{checked}");
}
