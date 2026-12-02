use std::sync::Arc;

use tokio::time::Instant;
use tokio_util::sync::CancellationToken;
use workercontract::{
    ProfileFileChecker, QueueBackend, QueueScope, Registration, Registry, RegistryBuilder, Totals,
};

use super::auth::BearerToken;
use super::background::BackgroundLoop;
use super::close::{Budgets, Plan, Step};
use super::ingress::{self, Ingress, WebhookHandler};
use super::listener::Diagnostics;
use super::loops::{self, EXPIRY_INTERVAL};
use super::metrics::{Exposition, WebhookMetrics};
use super::readiness::{self, Checks, Dependency, ProbeReads, Readiness};
use super::routes::Table;
use super::serve::Servers;
use super::{App, Parts, Settings, StartError};
use crate::admin::audit::AuditLog;
use crate::bot::parse::ordering_partition_key;
use crate::inbox::{self, Dispatcher, Inbox};
use crate::platform::analytics::{self, PRUNE_INTERVAL, Recorder};
use crate::storage::statedb::StateDb;
use crate::storage::webhook_inbox::{InboxPolicy, ReplayStore, Repository};

struct Core {
    db: Arc<StateDb>,
    inbox: Inbox,
    handler: Arc<WebhookHandler>,
    readiness: Arc<Readiness>,
    reads: ProbeReads,
    exposition: Arc<Exposition>,
    writer: Arc<analytics::Writer>,
    clients: Clients,
    runtime: CancellationToken,
}

struct Clients {
    iris: Option<Arc<dyn Dependency>>,
    valkey: Option<Arc<dyn Dependency>>,
}

struct Maintenance {
    checker: Arc<ProfileFileChecker>,
    analytics: Arc<analytics::Repository>,
    audit: AuditLog,
}

struct Loops {
    profile: Arc<BackgroundLoop>,
    maintenance: Vec<Arc<BackgroundLoop>>,
}

pub(super) async fn start<D: Dispatcher>(
    parts: Parts<D>,
    settings: Settings,
) -> Result<App, StartError> {
    let runtime = CancellationToken::new();
    let inbox = start_inbox(&parts, &settings, &runtime)?;
    let budget = settings.worker_shutdown;
    match assemble(parts, settings, inbox.clone(), runtime) {
        Ok(app) => Ok(app),
        Err(failure) => Err(StartError(
            match inbox.close(Instant::now() + budget).await {
                Ok(()) => failure,
                Err(error) => format!("{failure}; {error}"),
            },
        )),
    }
}

fn start_inbox<D: Dispatcher>(
    parts: &Parts<D>,
    settings: &Settings,
    runtime: &CancellationToken,
) -> Result<Inbox, StartError> {
    let policy = InboxPolicy {
        lease: settings.inbox.processing_lease,
        terminal_retention: settings.inbox.terminal_retention,
    };
    let repo = Repository::new(
        Arc::clone(&parts.db),
        policy,
        Arc::clone(&parts.reconciler),
        ordering_partition_key,
    )
    .map_err(|error| StartError(format!("create durable webhook inbox repository: {error}")))?;
    let analytics: Arc<dyn Recorder> = parts.writer.clone();
    let inbox_parts = inbox::Parts {
        repo: Arc::new(repo),
        dispatcher: Arc::clone(&parts.dispatcher),
        analytics,
    };
    Inbox::start(inbox_parts, inbox::Settings::from(&settings.inbox), runtime)
        .map_err(|error| StartError(format!("create durable webhook inbox runtime: {error}")))
}

fn assemble<D>(
    parts: Parts<D>,
    settings: Settings,
    inbox: Inbox,
    runtime: CancellationToken,
) -> Result<App, String> {
    let Parts {
        db,
        analytics,
        writer,
        registry,
        checker,
        audit,
        iris,
        valkey,
        ..
    } = parts;
    let metrics = Arc::new(WebhookMetrics::default());
    let replay = ReplayStore::new(Arc::clone(&db));
    let handler = ingress::webhook_handler(inbox.clone(), replay, &settings, &metrics)
        .map_err(|error| format!("create iris webhook handler: {error}"))?;
    let handler = Arc::new(handler);
    let registry = Arc::new(seal(registry, &inbox)?);
    let clients = Clients { iris, valkey };
    let (readiness, reads) = readiness(&db, &clients, &inbox, &settings);
    let exposition = exposition(metrics, &handler, &inbox, registry);
    let core = Core {
        db,
        inbox,
        handler,
        readiness: Arc::new(readiness),
        reads,
        exposition: Arc::new(exposition),
        writer,
        clients,
        runtime,
    };
    let maintenance = Maintenance {
        checker,
        analytics,
        audit,
    };
    Ok(finish(
        &core,
        start_loops(&core, &settings, maintenance),
        settings,
    ))
}

fn finish(core: &Core, loops: Loops, settings: Settings) -> App {
    let servers = Arc::new(Servers::default());
    let plan = plan(core, loops, &servers, &settings);
    let ingress = Ingress {
        table: Table::ingress(&settings),
        handler: Arc::clone(&core.handler),
        readiness: Arc::clone(&core.readiness),
        exposition: Arc::clone(&core.exposition),
        token: BearerToken::new(&settings.metrics.auth_token),
    };
    let diagnostics = Diagnostics {
        table: Table::listener(),
        exposition: Arc::clone(&core.exposition),
        token: BearerToken::new(&settings.metrics.auth_token),
    };
    App {
        settings,
        ingress: Arc::new(ingress),
        diagnostics: Arc::new(diagnostics),
        servers,
        inbox: core.inbox.clone(),
        plan,
        runtime: core.runtime.clone(),
    }
}

fn readiness(
    db: &Arc<StateDb>,
    clients: &Clients,
    inbox: &Inbox,
    settings: &Settings,
) -> (Readiness, ProbeReads) {
    let reads = ProbeReads::default();
    let checks = Checks {
        valkey: clients.valkey.clone(),
        iris: clients.iris.clone(),
        state: Checks::state(Arc::clone(db), &reads),
        runtime_failed: runtime_failure(inbox),
    };
    let readiness = Readiness::new(checks, settings.ready.cache_ttl, settings.ready.timeout);
    (readiness, reads)
}

fn runtime_failure(inbox: &Inbox) -> readiness::RuntimeFailure {
    let inbox = inbox.clone();
    Box::new(move || inbox.failure().is_some())
}

fn seal(mut registry: RegistryBuilder, inbox: &Inbox) -> Result<Registry, String> {
    let (executor, queue, totals) = (inbox.clone(), inbox.clone(), inbox.clone());
    registry
        .register(Registration {
            worker_id: inbox::WORKER_KIND.to_owned(),
            queue_backend: QueueBackend::Sqlite,
            queue_scope: QueueScope::Shared,
            per_job_deadline_validated: false,
            executor: Some(Box::new(move || Some(executor.executor_snapshot()))),
            queue: Some(Box::new(move || queue.queue_snapshot())),
            totals: Totals::Snapshot(Box::new(move || totals.totals())),
        })
        .map_err(|error| format!("register webhook inbox worker: {error}"))?;
    registry
        .seal()
        .map_err(|error| format!("seal stack worker registry: {error}"))
}

fn exposition(
    metrics: Arc<WebhookMetrics>,
    handler: &Arc<WebhookHandler>,
    inbox: &Inbox,
    registry: Arc<Registry>,
) -> Exposition {
    let (handler, inbox) = (Arc::clone(handler), inbox.clone());
    Exposition {
        webhook: metrics,
        signatures: Box::new(move || handler.signature_version_diagnostics()),
        inbox: Some(Box::new(move || inbox.diagnostics())),
        registry: Some(registry),
    }
}

fn start_loops(core: &Core, settings: &Settings, maintenance: Maintenance) -> Loops {
    let Maintenance {
        checker,
        analytics,
        audit,
    } = maintenance;
    let runtime = &core.runtime;
    let profile = BackgroundLoop::start(runtime, "worker_profile_checker", |cancel| async move {
        tokio::select! {
            () = cancel.cancelled() => {}
            () = checker.run() => {}
        }
    });
    let db = Arc::clone(&core.db);
    let domains = loops::expiry_domains(audit);
    let expiry = BackgroundLoop::start(runtime, "state_expiry", |cancel| {
        loops::run_expiry(db, domains, EXPIRY_INTERVAL, cancel)
    });
    let readiness = Arc::clone(&core.readiness);
    let interval = readiness::warm_interval(settings.ready.cache_ttl);
    let warmer = BackgroundLoop::start(runtime, "ready_cache_warmer", |cancel| async move {
        loops::run_warmer(interval, || readiness.warm(), cancel).await;
    });
    let prune = BackgroundLoop::start(runtime, "analytics_prune_loop", |cancel| async move {
        loops::run_prune(PRUNE_INTERVAL, || analytics.prune(), cancel).await;
    });
    Loops {
        profile: Arc::new(profile),
        maintenance: vec![Arc::new(expiry), Arc::new(warmer), Arc::new(prune)],
    }
}

fn plan(core: &Core, loops: Loops, servers: &Arc<Servers>, settings: &Settings) -> Plan {
    let resources = resource_steps(core, servers);
    Plan {
        ingress: vec![Servers::h3_step(servers)],
        admission: vec![step(
            "webhook admission",
            &core.handler,
            |handler, deadline| async move {
                let grace = deadline.saturating_duration_since(Instant::now());
                handler
                    .close_within(grace)
                    .await
                    .map_err(|error| error.to_string())
            },
        )],
        profile: vec![loops.profile],
        loops: loops.maintenance,
        workers: worker_steps(core),
        resources,
        budgets: Budgets {
            http: settings.http.shutdown,
            workers: settings.worker_shutdown,
        },
        runtime: core.runtime.clone(),
    }
}

fn resource_steps(core: &Core, servers: &Arc<Servers>) -> Vec<Step> {
    let mut resources = Vec::with_capacity(4);
    if let Some(iris) = &core.clients.iris {
        resources.push(client_step("iris client", iris));
    }
    let reads = core.reads.clone();
    resources.push(step("state database", &core.db, move |db, deadline| {
        let reads = reads.clone();
        async move {
            reads.drain(deadline).await?;
            db.close().await.map_err(|error| error.to_string())
        }
    }));
    resources.push(Servers::listener_step(servers));
    if let Some(valkey) = &core.clients.valkey {
        resources.push(client_step("valkey client", valkey));
    }
    resources
}

fn client_step(name: &'static str, client: &Arc<dyn Dependency>) -> Step {
    step(name, client, |client, _| async move {
        client.close().await;
        Ok(())
    })
}

fn worker_steps(core: &Core) -> Vec<Step> {
    let inbox = Arc::new(core.inbox.clone());
    vec![
        step("webhook inbox", &inbox, |inbox, deadline| async move {
            inbox
                .close(deadline)
                .await
                .map_err(|error| error.to_string())
        }),
        step(
            "analytics writer",
            &core.writer,
            |writer, deadline| async move {
                writer
                    .close(deadline)
                    .await
                    .map_err(|error| error.to_string())
            },
        ),
    ]
}

fn step<T, F, R>(name: &'static str, target: &Arc<T>, close: F) -> Step
where
    T: ?Sized + Send + Sync + 'static,
    F: Fn(Arc<T>, Instant) -> R + Send + Sync + 'static,
    R: Future<Output = Result<(), String>> + Send + 'static,
{
    let target = Arc::clone(target);
    Step::new(name, move |deadline| {
        Box::pin(close(Arc::clone(&target), deadline))
    })
}
