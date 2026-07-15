#!/usr/bin/env python3
from __future__ import annotations

import pathlib
import subprocess

ROOT = pathlib.Path(__file__).resolve().parents[1]


def run(*args: str) -> None:
    print("+", " ".join(args), flush=True)
    subprocess.run(args, cwd=ROOT, check=True)


changed_go = subprocess.check_output(
    ["git", "diff", "--name-only", "59c37ff453bb199fda4714778c1892b9371b2929", "--", "*.go"],
    cwd=ROOT,
    text=True,
).splitlines()
if changed_go:
    run("gofmt", "-w", *changed_go)

run(
    "go", "test", "-run", "^$",
    "./internal/config",
    "./internal/bot/parse",
    "./internal/bot/sessioncmd",
    "./internal/bot",
    "./internal/bot/law",
    "./internal/app",
    "-count=1",
)
print("fixed Luna compile gate passed")
