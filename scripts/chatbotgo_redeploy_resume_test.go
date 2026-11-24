package scripts

import (
	"errors"
	"fmt"
	"io/fs"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

const (
	resumeIncrement1 = "0056_resume_fixture.sql"
	resumeIncrement2 = "0057_resume_fixture.sql"
	resumeFlag       = "--resume-activation"
	resumeInvocation = "0123456789abcdef0123456789abcdef"
	resumeManager    = "BOOT=current _PID=1 UNIT=chatbotgo-db-migrate.service INVOCATION_ID=" + resumeInvocation
	resumeStarting   = resumeManager + " MESSAGE_ID=7d4958e842da4a758f6c1cdc7b36dcc5\n"
	resumeDone       = resumeManager + " MESSAGE_ID=39f53479d3a045ac8e11786248231fbf JOB_RESULT=done\n"
	resumePodman     = "BOOT=current _UID=0 _COMM=podman _SYSTEMD_UNIT=chatbotgo-db-migrate.service _SYSTEMD_INVOCATION_ID=" + resumeInvocation +
		" PODMAN_EVENT=start PODMAN_NAME=chatbotgo-db-migrate PODMAN_IMAGE=sha256:" + chatbotgoFlowOldImage + "\n"
	resumeReceipt = resumeStarting + resumePodman + resumeDone
)

func newChatbotgoResumeFixture(t *testing.T) *chatbotgoFlowFixture {
	t.Helper()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+strings.Repeat("a", 64))

	rollback := readTempTextFile(t, f.stateFile)
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage, "FAKE_FAIL_UNIT="+chatbotgoFlowBotService)

	if err == nil || !f.exists("bot-masked") || f.exists("bot-active") || readTempTextFile(t, f.stateFile+".rollback") != rollback {
		t.Fatalf("failed to prepare masked writer with previous rollback: %v\n%s", err, output)
	}

	if got := countChatbotgoFlowEvents(f.events(t), chatbotgoFlowMigrateStart); got != 1 {
		t.Fatalf("fixture migration starts = %d, want 1", got)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "journal"), resumeReceipt, 0o600)

	writeChatbotgoFlowFile(t, filepath.Join(f.root, "scripts", "migrations", "manifest.txt"),
		"0055 0055_chatbotgo_baseline.sql\n0056 "+resumeIncrement1+"\n0057 "+resumeIncrement2+"\n", 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "ledger"), "legacy\n"+resumeIncrement1+"\n"+resumeIncrement2+"\n", 0o600)

	f.env = append(f.env, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_MIGRATED_ID="+chatbotgoFlowOldImage)

	return f
}

func (f *chatbotgoFlowFixture) resumeFiles(t *testing.T, allowBinding bool) map[string]fs.FileInfo {
	t.Helper()

	files := make(map[string]fs.FileInfo)
	stateDir := filepath.Dir(f.stateFile)

	for _, root := range []string{filepath.Join(f.root, "etc"), filepath.Dir(f.commonEnv), stateDir} {
		err := filepath.WalkDir(root, func(path string, d fs.DirEntry, err error) error {
			if err != nil {
				return err
			}

			if allowBinding && (path == stateDir || path == f.stateFile || path == filepath.Join(stateDir, "bot-interpolated.env.candidate") ||
				path == filepath.Join(stateDir, ".activation.pending")) {
				return nil
			}

			info, err := d.Info()
			if err != nil {
				return fmt.Errorf("stat %s: %w", path, err)
			}

			files[path] = info

			return nil
		})
		if err != nil {
			t.Fatal(err)
		}
	}

	return files
}

func assertChatbotgoResumeFiles(t *testing.T, before, after map[string]fs.FileInfo) {
	t.Helper()

	for path, old := range before {
		current, ok := after[path]
		if !ok || !os.SameFile(old, current) || current.Mode() != old.Mode() || current.Size() != old.Size() || !current.ModTime().Equal(old.ModTime()) {
			t.Errorf("resume changed protected installation path %s", path)
		}
	}

	for path := range after {
		if _, ok := before[path]; !ok {
			t.Errorf("resume created protected installation path %s", path)
		}
	}
}

func assertChatbotgoResumeInfraUntouched(t *testing.T, events []string) {
	t.Helper()

	for _, prefix := range []string{
		"systemctl stop", "systemctl restart", "systemctl daemon-reload", "systemctl start chatbotgo-postgres.service",
		chatbotgoFlowMigrateStart, "podman secret", "quadlet -dryrun",
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
	} {
		if countChatbotgoFlowEvents(events, prefix) != 0 {
			t.Errorf("resume reached prohibited action %q", prefix)
		}
	}
}

func TestChatbotgoRedeployFlowResumesOnlyActivation(t *testing.T) {
	t.Parallel()

	f := newChatbotgoResumeFixture(t)
	before := f.resumeFiles(t, true)
	events := f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, resumeFlag, resumeInvocation})
	oldImage, newImage := "sha256:"+chatbotgoFlowOldImage, "sha256:"+chatbotgoFlowNewImage
	preflight := " candidate=" + newImage + " deployed=" + oldImage
	assertChatbotgoFlowOrder(t, events,
		"systemctl start chatbotgo-db-transport-preflight.service"+preflight,
		"systemctl start chatbotgo-db-migrate-preflight.service"+preflight,
		"systemctl start chatbotgo-bot-preflight.service"+preflight,
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+newImage,
		"podman inspect --format {{.Image}} chatbotgo-bot",
	)

	if !f.exists("bot-active") || f.exists("bot-masked") || f.stateValue(t, "CHATBOTGO_IMAGE") != newImage ||
		countChatbotgoFlowEvents(events, "systemctl unmask ") != 1 || countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService) != 1 {
		t.Fatalf("resume did not exclusively activate the healthy replacement: %s", strings.Join(events, "\n"))
	}

	assertChatbotgoResumeInfraUntouched(t, events)
	assertChatbotgoResumeFiles(t, before, f.resumeFiles(t, true))

	if _, err := os.Lstat(filepath.Join(filepath.Dir(f.stateFile), ".activation.pending")); !errors.Is(err, fs.ErrNotExist) {
		t.Fatalf("completed activation kept the pending-activation marker: %v", err)
	}
}

func TestChatbotgoRedeployFlowResumeClearsInitialInstallProof(t *testing.T) {
	t.Parallel()

	f := newChatbotgoResumeFixture(t)
	proof := filepath.Join(filepath.Dir(f.stateFile), ".fresh-install.pending")
	writeChatbotgoFlowFile(t, proof, "sha256:"+chatbotgoFlowNewImage+"\n", 0o600)

	f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, resumeFlag, resumeInvocation})

	if _, err := os.Lstat(proof); !errors.Is(err, fs.ErrNotExist) {
		t.Fatalf("activated host kept its initial installation proof: %v", err)
	}
}

func TestChatbotgoRedeployFlowResumeRejectsBeforeWriting(t *testing.T) {
	f := newChatbotgoResumeFixture(t)
	args := []string{chatbotgoFlowNoBuild, resumeFlag, resumeInvocation}

	checkResumeReceipts(t, f, args)
	checkResumeLedger(t, f, args)
	checkResumeInstall(t, f, args)
	checkResumeOptions(t, f)
}

func (f *chatbotgoFlowFixture) rejectResume(t *testing.T, cli []string, env ...string) {
	t.Helper()

	before := f.resumeFiles(t, false)
	output, err := f.deployWith(t, cli, env...)
	f.assertNoSecretExposure(t, output)

	events := f.events(t)
	if err == nil || !f.exists("bot-masked") || f.exists("bot-active") || countChatbotgoFlowEvents(events, "systemctl ") != 0 {
		t.Fatalf("resume reached a side effect or accepted invalid proof: %v\n%s\n%s", err, output, strings.Join(events, "\n"))
	}

	assertChatbotgoResumeInfraUntouched(t, events)
	assertChatbotgoResumeFiles(t, before, f.resumeFiles(t, false))
}

func checkResumeReceipts(t *testing.T, f *chatbotgoFlowFixture, args []string) {
	t.Helper()

	for _, tc := range []struct{ name, journal string }{
		{"empty_journal", ""},
		{"missing_completion", resumeStarting + resumePodman},
		{"failed_job", strings.Replace(resumeReceipt, "JOB_RESULT=done", "JOB_RESULT=failed", 1)},
		{"wrong_boot", strings.ReplaceAll(resumeReceipt, "BOOT=current", "BOOT=previous")},
		{"stale_success", resumeReceipt + strings.Replace(resumeStarting, resumeInvocation, strings.Repeat("f", 32), 1)},
		{"missing_container_start", resumeStarting + resumeDone},
		{"wrong_migration_image", strings.Replace(resumeReceipt, chatbotgoFlowOldImage, chatbotgoFlowNewImage, 1)},
		{"wrong_container_invocation", strings.Replace(resumeReceipt, "_SYSTEMD_INVOCATION_ID="+resumeInvocation, "_SYSTEMD_INVOCATION_ID="+strings.Repeat("f", 32), 1)},
		{"wrong_container_unit", strings.Replace(resumeReceipt, "_SYSTEMD_UNIT=chatbotgo-db-migrate.service", "_SYSTEMD_UNIT=chatbotgo-bot.service", 1)},
	} {
		t.Run(tc.name, func(t *testing.T) {
			path := filepath.Join(f.fakeState, "journal")
			writeChatbotgoFlowFile(t, path, tc.journal, 0o600)
			t.Cleanup(func() { writeChatbotgoFlowFile(t, path, resumeReceipt, 0o600) })
			f.rejectResume(t, args)
		})
	}
}

func checkResumeLedger(t *testing.T, f *chatbotgoFlowFixture, args []string) {
	t.Helper()

	ledgerPath := filepath.Join(f.fakeState, "ledger")

	t.Run("pending_cutover_receipt", func(t *testing.T) {
		path := filepath.Join(f.fakeState, "cutover-receipt")
		receipt := readTempTextFile(t, path)
		writeChatbotgoFlowFile(t, path, "pending_legacy\n", 0o600)
		t.Cleanup(func() { writeChatbotgoFlowFile(t, path, receipt, 0o600) })
		f.rejectResume(t, args)
	})

	ledger := readTempTextFile(t, ledgerPath)
	_, remaining, _ := strings.Cut(ledger, "\n")

	for _, tc := range []struct{ name, rows string }{
		{"no_result", remaining},
		{"pending_suffix", "legacy\n" + resumeIncrement1 + "\n"},
		{"gapped_suffix", "baseline\n" + resumeIncrement2 + "\n"},
		{"unknown_suffix", ledger + "0058_unknown.sql\n"},
		{"empty_schema_error", ledger + "\n"},
		{"missing_schema", ledger + "missing index\n"},
		{"unrecognized_lineage", "unknown, mixed or gapped migration ledger\n"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			writeChatbotgoFlowFile(t, ledgerPath, tc.rows, 0o600)
			t.Cleanup(func() { writeChatbotgoFlowFile(t, ledgerPath, ledger, 0o600) })
			f.rejectResume(t, args)
		})
	}
}

func checkResumeInstall(t *testing.T, f *chatbotgoFlowFixture, args []string) {
	t.Helper()

	for _, path := range []string{
		filepath.Join(f.fakeState, "postgres-image"), filepath.Join(f.fakeState, "postgres-label"),
		filepath.Join(f.quadletDir, "chatbotgo-bot.container"),
	} {
		t.Run(filepath.Base(path), func(t *testing.T) {
			prior := readTempTextFile(t, path)
			writeChatbotgoFlowFile(t, path, prior+"drift\n", 0o600)
			t.Cleanup(func() { writeChatbotgoFlowFile(t, path, prior, 0o600) })
			f.rejectResume(t, args)
		})
	}

	for _, env := range []string{
		"FAKE_LEDGER_FAIL=1", "FAKE_BOT_EXISTS_STATUS=125", "FAKE_BOT_EXISTS_STATUS=0", "FAKE_ACTIVE_STATE=activating",
		"FAKE_UNIT_FILE_STATE=masked-runtime", "FAKE_SCHEMA_CHANGED=1", "FAKE_POSTGRES_HEALTH=unhealthy", "IMAGE_QUOTA_DAILY=25",
	} {
		t.Run(env, func(t *testing.T) { f.rejectResume(t, args, env) })
	}

	t.Run("missing_log", func(t *testing.T) {
		path := filepath.Join(f.root, "logs", "bot-chatbotgo.log")
		held := filepath.Join(t.TempDir(), "held.log")

		if err := os.Rename(path, held); err != nil {
			t.Fatal(err)
		}

		t.Cleanup(func() {
			if err := os.Rename(held, path); err != nil {
				t.Fatal(err)
			}
		})

		f.rejectResume(t, args)

		if _, err := os.Lstat(path); !errors.Is(err, fs.ErrNotExist) {
			t.Fatalf("refused resume recreated a missing log or could not verify absence: %v", err)
		}
	})
}

func checkResumeOptions(t *testing.T, f *chatbotgoFlowFixture) {
	t.Helper()

	for _, tc := range []struct {
		name string
		args []string
	}{
		{"wrong_invocation", []string{chatbotgoFlowNoBuild, resumeFlag, strings.Repeat("f", 32)}},
		{"malformed_invocation", []string{chatbotgoFlowNoBuild, resumeFlag, strings.ToUpper(resumeInvocation)}},
		{"missing_invocation", []string{chatbotgoFlowNoBuild, resumeFlag}},
		{"build", []string{resumeFlag, resumeInvocation}},
		{"app_only", []string{chatbotgoFlowNoBuild, "--app-only", resumeFlag, resumeInvocation}},
		{"infra_only", []string{chatbotgoFlowNoBuild, resumeFlag, resumeInvocation, chatbotgoFlowInfraOnly}},
	} {
		t.Run(tc.name, func(t *testing.T) { f.rejectResume(t, tc.args) })
	}
}

func TestChatbotgoRedeployFlowResumeReholdsAfterActivationFailure(t *testing.T) {
	t.Parallel()

	f := newChatbotgoResumeFixture(t)
	before := f.resumeFiles(t, true)
	output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, resumeFlag, resumeInvocation}, "FAKE_ACTIVE_STATE=inactive", "FAKE_BOT_HEALTH=unhealthy")
	f.assertNoSecretExposure(t, output)

	image := "sha256:" + chatbotgoFlowNewImage
	if err == nil || f.exists("bot-active") || !f.exists("bot-masked") || f.stateValue(t, "CHATBOTGO_IMAGE") != image {
		t.Fatalf("unhealthy replacement was not reheld: %v\n%s", err, output)
	}

	events := f.events(t)
	assertChatbotgoFlowOrder(t, events,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+image,
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed="+image,
	)
	assertChatbotgoResumeInfraUntouched(t, events)
	assertChatbotgoResumeFiles(t, before, f.resumeFiles(t, true))
}
