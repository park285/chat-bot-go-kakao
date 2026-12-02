use std::sync::Arc;

use super::super::projection::{
    HISTORY_PER_USER, NEGATIVE_QUERY_MAX_CHARS, NEGATIVE_QUERY_ROOM_CAP,
};
use super::super::{
    HistoryEntry, NicknameMatch, NicknameProjection, ProjectionError, ProjectionStore,
    SearchSnapshot,
};
use crate::tests::support::TempState;

const ROOM: &str = "100";

fn negative(query: String) -> SearchSnapshot {
    SearchSnapshot {
        complete: true,
        durable_head: 100,
        query,
        matches: Vec::new(),
    }
}

async fn negative_rows(state: &TempState) -> i64 {
    state
        .db
        .read(|connection| {
            connection
                .query_row(
                    "SELECT count(*) FROM nickname_projection_negative_queries",
                    [],
                    |row| row.get(0),
                )
                .map_err(|error| ProjectionError::Sql("count negative markers", error))
        })
        .await
        .expect("negative marker count")
}

#[tokio::test]
async fn negative_markers_are_bounded_per_room() {
    let state = TempState::open().await;
    let projection = NicknameProjection::new(Arc::clone(&state.db));
    let total = NEGATIVE_QUERY_ROOM_CAP + 25;
    for index in 0..total {
        let written = projection
            .write_through(ROOM, negative(format!("없는닉-{index:05}")))
            .await;
        written.expect("negative write-through");
    }
    assert_eq!(negative_rows(&state).await, NEGATIVE_QUERY_ROOM_CAP);
    let newest = format!("없는닉-{:05}", total - 1);
    assert!(
        projection
            .negative_lookup(ROOM, &newest)
            .await
            .expect("newest")
    );
    let oldest = projection.negative_lookup(ROOM, "없는닉-00000").await;
    assert!(!oldest.expect("oldest"));
    drop(projection);
    state.close().await;
}

#[tokio::test]
async fn overlong_negative_query_is_not_cached() {
    let state = TempState::open().await;
    let projection = NicknameProjection::new(Arc::clone(&state.db));
    let overlong = "가".repeat(NEGATIVE_QUERY_MAX_CHARS + 1);
    let written = projection
        .write_through(ROOM, negative(overlong.clone()))
        .await;
    written.expect("overlong write-through");
    assert_eq!(negative_rows(&state).await, 0);
    assert!(
        !projection
            .negative_lookup(ROOM, &overlong)
            .await
            .expect("overlong")
    );
    let at_limit = "가".repeat(NEGATIVE_QUERY_MAX_CHARS);
    let written = projection
        .write_through(ROOM, negative(at_limit.clone()))
        .await;
    written.expect("at-limit write-through");
    assert_eq!(negative_rows(&state).await, 1);
    assert!(
        projection
            .negative_lookup(ROOM, &at_limit)
            .await
            .expect("at limit")
    );
    drop(projection);
    state.close().await;
}

#[tokio::test]
async fn projected_history_is_capped_per_user() {
    let state = TempState::open().await;
    let projection = NicknameProjection::new(Arc::clone(&state.db));
    let cap = usize::try_from(HISTORY_PER_USER).expect("history cap fits");
    let history = (0..cap + 10)
        .map(|index| HistoryEntry {
            old_nickname: "alice".to_owned(),
            new_nickname: format!("nick-{index:03}"),
            timestamp: 1000 + i64::try_from(index).expect("index fits"),
        })
        .collect();
    let snapshot = SearchSnapshot {
        complete: true,
        durable_head: 900,
        query: "alice".to_owned(),
        matches: vec![NicknameMatch {
            user_id: "7".to_owned(),
            nickname: String::new(),
            history,
        }],
    };
    projection
        .write_through(ROOM, snapshot)
        .await
        .expect("write-through");
    let found = projection.lookup(ROOM, "alice").await.expect("lookup");
    let found = found.expect("projection hit");
    assert_eq!(found.len(), 1);
    assert_eq!(found[0].history.len(), cap);
    drop(projection);
    state.close().await;
}
