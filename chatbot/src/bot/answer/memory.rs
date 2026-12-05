use std::future::Future;
use std::sync::Arc;

use sqlitedb::{Priority, WriteOptions};
use tokio::time::Instant;

use crate::session::{
    Exchange, MetadataRepo, PreGeneration, Session, SessionError, Store, StoreError,
    TurnApplication, TurnCountApplyResult,
};

pub trait Memory: Send + Sync + 'static {
    fn load(&self, session_id: &str) -> impl Future<Output = Result<Session, StoreError>> + Send;

    fn append(
        &self,
        exchange: &Exchange<'_>,
        deadline: Instant,
    ) -> impl Future<Output = Result<(), StoreError>> + Send;

    fn remove_applied(
        &self,
        session_id: &str,
        idempotency_key: &str,
        deadline: Instant,
    ) -> impl Future<Output = Result<(), StoreError>> + Send;

    fn compact(
        &self,
        request: PreGeneration<'_>,
    ) -> impl Future<Output = Result<bool, StoreError>> + Send;

    fn admission_limit(&self, model: &str) -> i64;

    fn count_turn(
        &self,
        application: TurnApplication<'_>,
        deadline: Instant,
    ) -> impl Future<Output = Result<TurnCountApplyResult, SessionError>> + Send;
}

pub struct SessionMemory {
    pub store: Store,
    pub metadata: Arc<MetadataRepo>,
}

impl Memory for SessionMemory {
    async fn load(&self, session_id: &str) -> Result<Session, StoreError> {
        self.store.load(session_id).await
    }

    async fn append(&self, exchange: &Exchange<'_>, deadline: Instant) -> Result<(), StoreError> {
        self.store
            .append_turn_pair_idempotent(exchange, Some(deadline))
            .await
    }

    async fn remove_applied(
        &self,
        session_id: &str,
        idempotency_key: &str,
        deadline: Instant,
    ) -> Result<(), StoreError> {
        self.store
            .remove_applied_exchange(session_id, idempotency_key, Some(deadline))
            .await
    }

    async fn compact(&self, request: PreGeneration<'_>) -> Result<bool, StoreError> {
        self.store.compact_before_generation(request).await
    }

    fn admission_limit(&self, model: &str) -> i64 {
        self.store.input_admission_limit(model)
    }

    async fn count_turn(
        &self,
        application: TurnApplication<'_>,
        deadline: Instant,
    ) -> Result<TurnCountApplyResult, SessionError> {
        let options = WriteOptions {
            priority: Priority::High,
            deadline: Some(deadline),
        };
        self.metadata
            .increment_turn_count_once(application, options)
            .await
    }
}

impl<M: Memory> Memory for Arc<M> {
    fn load(&self, session_id: &str) -> impl Future<Output = Result<Session, StoreError>> + Send {
        M::load(self, session_id)
    }

    fn append(
        &self,
        exchange: &Exchange<'_>,
        deadline: Instant,
    ) -> impl Future<Output = Result<(), StoreError>> + Send {
        M::append(self, exchange, deadline)
    }

    fn remove_applied(
        &self,
        session_id: &str,
        idempotency_key: &str,
        deadline: Instant,
    ) -> impl Future<Output = Result<(), StoreError>> + Send {
        M::remove_applied(self, session_id, idempotency_key, deadline)
    }

    fn compact(
        &self,
        request: PreGeneration<'_>,
    ) -> impl Future<Output = Result<bool, StoreError>> + Send {
        M::compact(self, request)
    }

    fn admission_limit(&self, model: &str) -> i64 {
        M::admission_limit(self, model)
    }

    fn count_turn(
        &self,
        application: TurnApplication<'_>,
        deadline: Instant,
    ) -> impl Future<Output = Result<TurnCountApplyResult, SessionError>> + Send {
        M::count_turn(self, application, deadline)
    }
}
