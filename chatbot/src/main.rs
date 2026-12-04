use std::io::{self, Write};
use std::process::ExitCode;
use std::time::Duration;

use chatbot::runtime::{Environment, Invocation, Logging, Production, execute};
use tokio::signal::unix::{SignalKind, signal};
use tokio_util::sync::CancellationToken;

const RUNTIME_TEARDOWN: Duration = Duration::from_secs(5);

fn main() -> ExitCode {
    let runtime = match tokio::runtime::Builder::new_multi_thread()
        .enable_all()
        .build()
    {
        Ok(runtime) => runtime,
        Err(error) => {
            let _ = writeln!(io::stderr(), "build async runtime: {error}");
            return ExitCode::FAILURE;
        }
    };
    let code = runtime.block_on(run());
    runtime.shutdown_timeout(RUNTIME_TEARDOWN);
    ExitCode::from(code)
}

async fn run() -> u8 {
    let shutdown = CancellationToken::new();
    if let Err(error) = watch_signals(shutdown.clone()) {
        let _ = writeln!(io::stderr(), "install signal handlers: {error}");
        return 1;
    }
    let (mut stdout, mut stderr) = (io::stdout(), io::stderr());
    let invocation = Invocation {
        args: std::env::args_os()
            .map(|arg| arg.to_string_lossy().into_owned())
            .collect(),
        environment: Environment::Process,
        stdout: &mut stdout,
        stderr: &mut stderr,
        shutdown,
        logging: Logging::Install,
    };
    execute(invocation, Production).await
}

fn watch_signals(shutdown: CancellationToken) -> io::Result<()> {
    let mut terminate = signal(SignalKind::terminate())?;
    let mut interrupt = signal(SignalKind::interrupt())?;
    tokio::spawn(async move {
        tokio::select! {
            _ = terminate.recv() => {}
            _ = interrupt.recv() => {}
        }
        shutdown.cancel();
    });
    Ok(())
}
