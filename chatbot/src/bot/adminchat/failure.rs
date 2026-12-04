use std::fmt;

use crate::admin::TargetError;
use crate::admin::audit;
use crate::bot::parse::AdminAction;
use crate::messages::Catalog;

#[derive(Debug)]
pub(super) enum Failure {
    Invalid(&'static str),
    UserRequired,
    Forbidden,
    AuditList(audit::Error),
    SessionLoad(TargetError),
    SessionReset(TargetError),
}

impl Failure {
    pub(super) fn reply(&self, action: AdminAction, messages: &Catalog) -> String {
        let detail = match self {
            Self::Invalid(reason) => format!("{reason}\n{}", invalid(messages)),
            Self::Forbidden => messages.get("bot.admin.errors.forbidden", &[]),
            _ => self.to_string(),
        };
        format!("admin {} command: {detail}", action.as_str())
    }
}

impl fmt::Display for Failure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Invalid(reason) => formatter.write_str(reason),
            Self::UserRequired => formatter.write_str("userId is required"),
            Self::Forbidden => formatter.write_str("forbidden"),
            Self::AuditList(source) => write!(formatter, "감사 로그 조회 실패: {source}"),
            Self::SessionLoad(source) => write!(formatter, "세션 조회 실패: {source}"),
            Self::SessionReset(source) => write!(formatter, "세션 리셋 실패: {source}"),
        }
    }
}

impl std::error::Error for Failure {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::AuditList(source) => Some(source),
            Self::SessionLoad(source) | Self::SessionReset(source) => Some(source),
            Self::Invalid(_) | Self::UserRequired | Self::Forbidden => None,
        }
    }
}

pub(super) fn usage(messages: &Catalog) -> String {
    messages.get("bot.admin.usage", &[])
}

fn invalid(messages: &Catalog) -> String {
    let usage = usage(messages);
    messages.get("bot.admin.errors.invalid", &[("usage", &usage)])
}
