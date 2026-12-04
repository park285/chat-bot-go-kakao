use workercontract::{LoadedProfile, Registration, RegistryBuilder};

const POOLED: [&str; 3] = ["command", "draw", "summary"];
const COMPACTION: &str = "compaction";

pub(super) fn register(
    builder: &mut RegistryBuilder,
    profile: &LoadedProfile,
    workers: Vec<Registration>,
) -> Result<(), String> {
    let present = |id: &str| workers.iter().any(|worker| worker.worker_id == id);
    for id in POOLED {
        let enabled = profile
            .profile()
            .workers
            .get(id)
            .is_some_and(|worker| worker.executor.enabled);
        match (enabled, present(id)) {
            (true, false) => return Err(format!("worker {id} has no managed pool")),
            (false, true) => return Err(format!("disabled worker {id} has a managed pool")),
            _ => {}
        }
    }
    if !present(COMPACTION) {
        return Err(format!("worker {COMPACTION} has no managed pool"));
    }
    for worker in workers {
        let id = worker.worker_id.clone();
        builder
            .register(worker)
            .map_err(|error| format!("register {id} worker: {error}"))?;
    }
    Ok(())
}
