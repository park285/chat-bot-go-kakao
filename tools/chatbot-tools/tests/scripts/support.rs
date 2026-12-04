use std::fs::{self, DirBuilder, File, OpenOptions};
use std::io::Read;
use std::os::unix::fs::{DirBuilderExt, OpenOptionsExt, PermissionsExt};
use std::path::{Path, PathBuf};
use std::process::{Command, ExitStatus, Stdio};

use tempfile::TempDir;

pub fn repo_root() -> PathBuf {
    Path::new(env!("CARGO_MANIFEST_DIR"))
        .join("../..")
        .canonicalize()
        .expect("repository root")
}

pub fn script(rel: &str) -> PathBuf {
    repo_root().join(rel)
}

pub fn shell_quote(value: &str) -> String {
    format!("'{}'", value.replace('\'', "'\\''"))
}

pub fn quote_path(path: &Path) -> String {
    shell_quote(path.to_str().expect("UTF-8 path"))
}

pub fn temp_dir() -> TempDir {
    tempfile::tempdir().expect("temporary directory")
}

pub struct Outcome {
    pub output: String,
    pub status: ExitStatus,
}

impl Outcome {
    pub fn ok(&self) -> bool {
        self.status.success()
    }

    pub fn code(&self) -> Option<i32> {
        self.status.code()
    }

    pub fn contains(&self, text: &str) -> bool {
        self.output.contains(text)
    }
}

pub fn combined(mut command: Command) -> Outcome {
    let capture = tempfile::tempfile().expect("capture file");
    let writer = capture.try_clone().expect("capture writer");
    command
        .stdin(Stdio::null())
        .stdout(Stdio::from(writer.try_clone().expect("stdout capture")))
        .stderr(Stdio::from(writer));
    let status = command.status().expect("run command");
    let mut reader = capture;
    std::io::Seek::rewind(&mut reader).expect("rewind capture");
    let mut output = String::new();
    reader.read_to_string(&mut output).expect("read capture");
    Outcome { output, status }
}

pub fn bash(script: &str) -> Command {
    let mut command = Command::new("bash");
    command.arg("-c").arg(script);
    command
}

pub fn write_file(path: &Path, content: &str, mode: u32) {
    private_dir(path.parent().expect("parent"));
    let _ = fs::remove_file(path);
    let mut file = OpenOptions::new()
        .write(true)
        .create_new(true)
        .mode(mode)
        .open(path)
        .expect("create file");
    std::io::Write::write_all(&mut file, content.as_bytes()).expect("write file");
    fs::set_permissions(path, fs::Permissions::from_mode(mode)).expect("chmod file");
}

pub fn read_text(path: &Path) -> String {
    let mut text = String::new();
    File::open(path)
        .and_then(|mut file| file.read_to_string(&mut text))
        .unwrap_or_else(|error| panic!("read {}: {error}", path.display()));
    text
}

pub fn exists(path: &Path) -> bool {
    fs::symlink_metadata(path).is_ok()
}

pub fn mode(path: &Path) -> u32 {
    fs::metadata(path).expect("metadata").permissions().mode() & 0o777
}

pub fn private_dir(path: &Path) {
    DirBuilder::new()
        .recursive(true)
        .mode(0o700)
        .create(path)
        .expect("create directory");
}

pub fn look_path(name: &str) -> PathBuf {
    std::env::var_os("PATH")
        .iter()
        .flat_map(std::env::split_paths)
        .map(|dir| dir.join(name))
        .find(|candidate| candidate.is_file())
        .unwrap_or_else(|| panic!("{name} is not on PATH"))
}
