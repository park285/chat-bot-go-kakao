use crate::bot::types::{Locker, PolicyReplier};

pub trait Runtime: PolicyReplier + Locker {}
