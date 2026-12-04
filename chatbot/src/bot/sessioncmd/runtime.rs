use std::time::Duration;

use crate::bot::types::{LockScope, MessageContext, PolicyReplier};

pub trait Runtime: PolicyReplier {
    type Guard: Send;

    fn acquire_lock(
        &self,
        context: &MessageContext,
        scope: LockScope,
        ttl: Duration,
    ) -> impl Future<Output = Option<Self::Guard>> + Send;
}
