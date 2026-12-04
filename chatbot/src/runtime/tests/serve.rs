use std::net::{SocketAddr, UdpSocket};
use std::sync::Arc;
use std::sync::atomic::{AtomicBool, Ordering};
use std::time::{Duration, SystemTime};

use http::Request;
use tokio::task::JoinHandle;
use tokio_util::bytes::Bytes;
use tokio_util::sync::CancellationToken;
use workercontract::{
    ExecutorSnapshot, QueueBackend, QueueScope, QueueSnapshot, QueueValues, Registration, Totals,
    WorkerTotals,
};

use super::super::{Assembly, AssemblyError, Core, Foundation};
use super::support::{Fixture, Outcome, run};
use crate::app::Drain;
use crate::app::tests::cert::{self, Identity};
use crate::app::tests::support::{Dispatched, PATIENCE, WEBHOOK_TOKEN, body, h3_client, signed};
use crate::storage::statedb::{StateDb, Tx};
use crate::storage::webhook_inbox::{BoxError, DrawEvidence, RecoveryReconciler};
use crate::tests::support::valkey;

struct NoDraws;

impl RecoveryReconciler for NoDraws {
    fn reconcile_inbox_draws(
        &self,
        _tx: &Tx<'_>,
        _message_ids: &[String],
    ) -> Result<DrawEvidence, BoxError> {
        Ok(DrawEvidence::default())
    }
}

struct Recording {
    dispatched: Arc<Dispatched>,
    drained: Arc<AtomicBool>,
}

fn memory_worker(id: &str) -> Registration {
    Registration {
        worker_id: id.to_owned(),
        queue_backend: QueueBackend::Memory,
        queue_scope: QueueScope::Process,
        per_job_deadline_validated: true,
        executor: Some(Box::new(|| Some(ExecutorSnapshot::default()))),
        queue: Some(Box::new(|| {
            QueueSnapshot::current(QueueValues::default(), SystemTime::now())
        })),
        totals: Totals::Snapshot(Box::new(WorkerTotals::default)),
    }
}

impl Assembly for Recording {
    type Dispatcher = Dispatched;

    fn assemble(
        self,
        foundation: &Foundation,
    ) -> impl Future<Output = Result<Core<Dispatched>, AssemblyError>> + Send {
        let workers = ["command", "draw", "summary", "compaction"]
            .into_iter()
            .filter(|id| *id != "draw" || foundation.config.workers.draw.enabled)
            .map(memory_worker)
            .collect();
        let drained = self.drained;
        std::future::ready(Ok(Core {
            dispatcher: self.dispatched,
            reconciler: Arc::new(NoDraws),
            workers,
            admin: None,
            drains: vec![Drain::new("bot", move |_deadline| {
                drained.store(true, Ordering::SeqCst);
                std::future::ready(Ok(()))
            })],
        }))
    }
}

struct Listener {
    fixture: Fixture,
    identity: Identity,
    port: u16,
}

impl Listener {
    async fn prepare(valkey: &str) -> Self {
        let mut fixture = Fixture::new();
        let identity = cert::localhost(fixture.directory.path());
        let port = UdpSocket::bind("127.0.0.1:0")
            .and_then(|socket| socket.local_addr())
            .expect("pick a free port")
            .port();
        let cert = identity.cert_file.to_str().expect("cert path");
        fixture
            .set("VALKEY_URL", &format!("redis://{valkey}/0"))
            .set("IRIS_WEBHOOK_TOKEN", WEBHOOK_TOKEN)
            .set("IRIS_BASE_URL", "https://127.0.0.1:9")
            .set("IRIS_H3_CA_FILE", cert)
            .set("CHATBOTGO_H3_ADDR", &format!("127.0.0.1:{port}"))
            .set("CHATBOTGO_H3_CERT_FILE", cert)
            .set(
                "CHATBOTGO_H3_KEY_FILE",
                identity.key_file.to_str().expect("key path"),
            );
        let db = StateDb::open(fixture.state_db_path().into())
            .await
            .expect("open state");
        db.record_fresh_origin().await.expect("record origin");
        db.close().await.expect("close state");
        Self {
            fixture,
            identity,
            port,
        }
    }

    async fn deliver(&self, serving: &JoinHandle<Outcome>, id: &str) -> Option<iris_h3::Client> {
        let client = h3_client(
            &self.identity,
            SocketAddr::from(([127, 0, 0, 1], self.port)),
        );
        let deadline = tokio::time::Instant::now() + PATIENCE * 6;
        while tokio::time::Instant::now() < deadline && !serving.is_finished() {
            let (head, payload) =
                signed(&format!("localhost:{}", self.port), id, body(id, "hello")).into_parts();
            let head = Request::from_parts(head, ());
            let sent = client.send(&head, &[Bytes::from(payload)]).await;
            if sent.is_ok_and(|response| response.head.status.is_success()) {
                return Some(client);
            }
            tokio::time::sleep(Duration::from_millis(50)).await;
        }
        None
    }
}

#[tokio::test]
async fn serving_delivers_webhooks_to_the_assembled_dispatcher_and_drains_on_shutdown() {
    if valkey::connect().await.is_none() {
        return;
    }
    let address = std::env::var("TEST_VALKEY_ADDR").expect("valkey address");
    let listener = Listener::prepare(&address).await;
    let dispatched = Arc::new(Dispatched::default());
    let drained = Arc::new(AtomicBool::new(false));
    let assembly = Recording {
        dispatched: Arc::clone(&dispatched),
        drained: Arc::clone(&drained),
    };
    let shutdown = CancellationToken::new();
    let serving = tokio::spawn(run(
        listener.fixture.env(),
        &["chat-bot"],
        assembly,
        shutdown.clone(),
    ));
    let Some(client) = listener.deliver(&serving, "message-serve-1").await else {
        shutdown.cancel();
        let outcome = serving.await.expect("serving task");
        panic!(
            "webhook was not accepted: exit {} {}",
            outcome.code, outcome.stderr
        );
    };
    assert_eq!(dispatched.wait_for(1).await, ["message:message-serve-1"]);
    client.close().await;
    shutdown.cancel();
    let Outcome { code, stderr, .. } = serving.await.expect("serving task");
    assert_eq!((code, stderr.as_str()), (0, ""));
    assert!(drained.load(Ordering::SeqCst));
}
