use std::io::{stderr, stdout};
use std::process::ExitCode;

fn main() -> ExitCode {
    let args: Vec<String> = std::env::args().collect();
    ExitCode::from(healthprobe::run_main(&args, &mut stdout(), &mut stderr()))
}
