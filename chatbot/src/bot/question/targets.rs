use std::future::Future;
use std::sync::Arc;
use std::time::SystemTime;

use super::prune::{PruneError, Target};
use crate::bot::{quota, usage};
use crate::session::prune_turn_applications_before;
use crate::storage::statedb::StateDb;

pub fn state_targets(db: &Arc<StateDb>) -> Vec<Target> {
    vec![
        bind(db, "draw_claims", |db, _, limit| async move {
            quota::expire_due_draw_claims(&db, limit).await
        }),
        bind(db, "draw_operations", |db, before, limit| async move {
            quota::prune_terminal_draw_operations(&db, before, limit).await
        }),
        bind(db, "question_replies", |db, before, limit| async move {
            usage::prune_replies_before(&db, before, limit).await
        }),
        bind(db, "turn_applications", |db, before, limit| async move {
            prune_turn_applications_before(&db, before, limit).await
        }),
        bind(db, "session_deletions", |db, before, limit| async move {
            usage::prune_session_deletions_before(&db, before, limit).await
        }),
        bind(db, "ai_usage_ledger", |db, before, limit| async move {
            usage::prune_ledger_before(&db, before, limit).await
        }),
        bind(db, "image_usage", |db, before, limit| async move {
            quota::prune_usage_before(&db, before, limit).await
        }),
    ]
}

fn bind<F, R, E>(db: &Arc<StateDb>, name: &'static str, prune: F) -> Target
where
    F: Fn(Arc<StateDb>, SystemTime, usize) -> R + Send + Sync + 'static,
    R: Future<Output = Result<usize, E>> + Send + 'static,
    E: std::error::Error + Send + Sync + 'static,
{
    let db = Arc::clone(db);
    Target::new(name, move |before, limit, _deadline| {
        let pruned = prune(Arc::clone(&db), before, limit);
        async move { pruned.await.map_err(PruneError::from) }
    })
}
