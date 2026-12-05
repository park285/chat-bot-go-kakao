use std::net::{Ipv4Addr, SocketAddr};
use std::sync::Arc;
use std::time::Duration;

use iris_client::webhook::SignatureVersionDiagnostics;
use socket2::{Domain, Socket, Type};
use tokio::net::TcpListener;
use tokio::time::Instant;

use super::super::auth::BearerToken;
use super::super::listener::{Diagnostics, Listening};
use super::super::metrics::Exposition;
use super::super::routes::Table;
use crate::platform::observability::Metrics;

fn diagnostics() -> Diagnostics {
    Diagnostics {
        table: Table::listener(),
        exposition: Arc::new(Exposition {
            webhook: Arc::new(Metrics::default()),
            signatures: Box::new(|| SignatureVersionDiagnostics {
                v3_validated: 0,
                unknown_rejected: 0,
                malformed_rejected: 0,
            }),
            inbox: None,
            registry: None,
        }),
        token: BearerToken::new("token"),
    }
}

fn refusing_accept() -> TcpListener {
    let socket = Socket::new(Domain::IPV4, Type::STREAM, None).expect("socket");
    socket
        .bind(&SocketAddr::from((Ipv4Addr::LOCALHOST, 0)).into())
        .expect("bind");
    socket.set_nonblocking(true).expect("nonblocking");
    TcpListener::from_std(socket.into()).expect("listener")
}

#[tokio::test(start_paused = true)]
async fn shutdown_does_not_wait_out_the_accept_failure_backoff() {
    let listening = Listening::spawn(refusing_accept(), Arc::new(diagnostics()), Duration::ZERO);
    tokio::time::sleep(Duration::from_millis(5500)).await;
    let started = Instant::now();
    listening
        .shutdown(started + Duration::from_secs(5))
        .await
        .expect("shutdown");
    assert_eq!(started.elapsed(), Duration::ZERO);
}
