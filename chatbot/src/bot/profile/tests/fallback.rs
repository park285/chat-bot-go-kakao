use std::sync::Arc;

use iris_client::{
    NicknameHistoryEntry, NicknameHistorySearchMatch, NicknameHistorySearchResponse,
};

use super::super::{
    IrisLookup, Lookup, LookupError, NicknameProjection, ProjectionStore, SearchSnapshot,
};
use super::{Directory, ROOM, Requests, guard};
use crate::tests::support::TempState;

const NAME: &str = "카푸";
const ABSENT: &str = "없는닉";

struct Setup {
    state: TempState,
    projection: NicknameProjection,
    lookup: IrisLookup<Directory>,
    requests: Requests,
}

impl Setup {
    async fn open(search: NicknameHistorySearchResponse) -> Self {
        let state = TempState::open().await;
        let directory = Directory {
            search,
            ..Directory::default()
        };
        let requests = Arc::clone(&directory.requests);
        let projection = NicknameProjection::new(Arc::clone(&state.db));
        let lookup = IrisLookup::with_projection(directory, projection.clone());
        Self {
            state,
            projection,
            lookup,
            requests,
        }
    }

    fn searches(&self) -> usize {
        guard(&self.requests).len()
    }

    async fn found(&self, name: &str) -> usize {
        let found = self.lookup.search_nickname_exact(ROOM, name).await;
        found.expect("search").len()
    }

    async fn mark_absent(&self, query: &str) {
        let snapshot = SearchSnapshot {
            complete: true,
            durable_head: 7,
            query: query.to_owned(),
            matches: Vec::new(),
        };
        let written = self.projection.write_through(ROOM, snapshot).await;
        written.expect("negative write-through");
    }

    async fn exec(&self, statement: &str) {
        let applied = self.state.exec(statement, Vec::new()).await;
        applied.expect("statement");
    }

    async fn close(self) {
        drop(self.lookup);
        drop(self.projection);
        self.state.close().await;
    }
}

fn response(complete: bool, users: i64) -> NicknameHistorySearchResponse {
    let matches = (1..=users)
        .map(|user_id| NicknameHistorySearchMatch {
            user_id,
            latest_nickname: NAME.to_owned(),
            history: vec![NicknameHistoryEntry {
                previous_display_name: "알파".to_owned(),
                current_display_name: NAME.to_owned(),
                source_log_id: user_id,
                created_at_ms: 1_700_000_000_000 + user_id,
            }],
        })
        .collect();
    NicknameHistorySearchResponse {
        complete,
        durable_head_source_log_id: 7,
        matches,
        ..NicknameHistorySearchResponse::default()
    }
}

#[tokio::test]
async fn negative_marker_skips_iris() {
    let setup = Setup::open(response(true, 1)).await;
    setup.mark_absent(ABSENT).await;
    assert_eq!(setup.found(ABSENT).await, 0);
    assert_eq!(setup.searches(), 0);
    setup.close().await;
}

#[tokio::test]
async fn empty_projection_hit_falls_back_to_iris() {
    let setup = Setup::open(response(true, 1)).await;
    setup.mark_absent("알파").await;
    assert_eq!(setup.found(NAME).await, 1);
    assert_eq!(setup.searches(), 1);
    setup.close().await;
}

#[tokio::test]
async fn truncated_iris_result_is_not_served_from_the_projection() {
    let setup = Setup::open(response(true, 60)).await;
    assert_eq!(setup.found(NAME).await, 50);
    assert_eq!(setup.found(NAME).await, 50);
    assert_eq!(setup.searches(), 2);
    setup.close().await;
}

#[tokio::test]
async fn incomplete_iris_response_is_an_error_not_an_empty_result() {
    let setup = Setup::open(response(false, 1)).await;
    let found = setup.lookup.search_nickname_exact(ROOM, NAME).await;
    assert!(
        matches!(found, Err(LookupError::SearchIncomplete)),
        "{found:?}"
    );
    setup.close().await;
}

#[tokio::test]
async fn expired_projection_and_marker_fall_back_to_iris() {
    let setup = Setup::open(response(true, 1)).await;
    assert_eq!(setup.found(NAME).await, 1);
    assert_eq!(setup.found(NAME).await, 1);
    assert_eq!(setup.searches(), 1);
    setup
        .exec("UPDATE nickname_projection_sync_state SET expires_at = 0")
        .await;
    assert_eq!(setup.found(NAME).await, 1);
    assert_eq!(setup.searches(), 2);
    setup.mark_absent(ABSENT).await;
    assert_eq!(setup.found(ABSENT).await, 0);
    setup
        .exec("UPDATE nickname_projection_negative_queries SET expires_at = 0")
        .await;
    assert_eq!(setup.found(ABSENT).await, 1);
    assert_eq!(setup.searches(), 3);
    setup.close().await;
}
