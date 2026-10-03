#!/usr/bin/env python3
"""실제 fresh PostgreSQL bootstrap 중 Compose probe가 성공하지 않는지 검사한다."""

import json
import shutil
from pathlib import Path
import subprocess
import tempfile
import time
import uuid


ROOT = Path(__file__).resolve().parents[1]


def run(*args: str, check: bool = True) -> subprocess.CompletedProcess[str]:
    result = subprocess.run(args, capture_output=True, text=True, timeout=30)
    if check and result.returncode:
        raise RuntimeError(f"{args[0]} failed ({result.returncode}): {result.stderr}")
    return result


def main() -> None:
    service = json.loads(run("docker", "compose", "--env-file", "/dev/null", "-f",
                             str(ROOT / "deploy/compose/infra.yml"), "config",
                             "--no-interpolate", "--no-env-resolution", "--format", "json").stdout)["services"]["postgres"]
    image = service["image"]
    if image.startswith("${POSTGRES_IMAGE:-") and image.endswith("}"):
        image = image[len("${POSTGRES_IMAGE:-"):-1]
    probe = service["healthcheck"]["test"][1].replace("$$", "$")
    name = "chatbotgo-readiness-test-" + uuid.uuid4().hex[:12]
    with tempfile.TemporaryDirectory(prefix="chatbotgo-readiness-") as directory:
        fixture = Path(directory)
        init = fixture / "init"
        shutil.copytree(ROOT / "scripts/init-db", init)
        gate = init / "04-wait.sh"
        gate.write_text("#!/bin/sh\nset -eu\ntouch /tmp/init-waiting\nwhile [ ! -f /tmp/init-release ]; do sleep 0.1; done\n")
        gate.chmod(0o755)
        config = fixture / "fixture.env"
        config.write_text("POSTGRES_USER=postgres\nPOSTGRES_DB=chatbot\n"
                          "POSTGRES_PASSWORD=synthetic-test-only\nCHATBOT_DB_PASSWORD=synthetic-test-only\n"
                          "CHATBOT_DB_MIGRATOR_PASSWORD=synthetic-test-only\nPOSTGRES_EXPORTER_PASSWORD=synthetic-test-only\n"
                          "PGDATA=/var/lib/postgresql/pgdata\n"
                          "POSTGRES_INITDB_ARGS=--data-checksums --locale-provider=builtin --builtin-locale=C.UTF-8 --encoding=UTF8\n")
        config.chmod(0o600)
        try:
            run("docker", "run", "-d", "--name", name, "--network=none", "--pull=never",
                "--tmpfs", "/var/lib/postgresql", "--env-file", str(config),
                "--mount", f"type=bind,src={init},dst=/docker-entrypoint-initdb.d,readonly",
                "--health-cmd", probe, "--health-interval=1s", "--health-start-period=1s",
                "--health-timeout=3s", "--health-retries=3", image,
                "postgres", "-c", "shared_preload_libraries=pg_stat_statements", "-c", "compute_query_id=on",
                "-c", "track_io_timing=on", "-c", "track_wal_io_timing=on", "-c", "io_method=worker")
            deadline = time.monotonic() + 45
            while run("docker", "exec", name, "test", "-f", "/tmp/init-waiting", check=False).returncode:
                if time.monotonic() >= deadline:
                    raise AssertionError("fresh init did not reach the fixture pause")
                time.sleep(0.1)
            assert run("docker", "exec", name, "pg_isready", "-U", "postgres").returncode == 0
            assert run("docker", "exec", name, "sh", "-ec", probe, check=False).returncode != 0, "temporary init server passed readiness"
            run("docker", "exec", name, "touch", "/tmp/init-release")
            deadline = time.monotonic() + 45
            while run("docker", "exec", name, "sh", "-ec", probe, check=False).returncode:
                if time.monotonic() >= deadline:
                    raise AssertionError("completed init never became ready")
                time.sleep(0.1)
            run("docker", "exec", name, "psql", "-v", "ON_ERROR_STOP=1", "-U", "postgres", "-d", "chatbot",
                "-c", "DROP EXTENSION pg_stat_statements")
            assert run("docker", "exec", name, "sh", "-ec", probe, check=False).returncode != 0, "missing extension passed readiness"
            print(json.dumps({"temporary_server_rejected": True, "completed_init_accepted": True, "missing_extension_rejected": True}))
        finally:
            run("docker", "rm", "-f", "-v", name, check=False)


if __name__ == "__main__":
    main()
