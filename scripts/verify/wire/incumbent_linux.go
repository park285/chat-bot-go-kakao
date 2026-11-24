package main

import (
	"bytes"
	"errors"
	"fmt"
	"io"
	"os"
	"strconv"
	"strings"
	"syscall"
)

func readFixtureFile(root, name string) ([]byte, error) {
	file, err := os.OpenInRoot(root, name)
	if err != nil {
		return nil, errors.New("fixture identity file unavailable")
	}

	data, readErr := io.ReadAll(file)
	closeErr := file.Close()

	if readErr != nil || closeErr != nil {
		return nil, errors.New("fixture identity file read failed")
	}

	return data, nil
}

func fixtureIdentityPair(name string) (uint64, uint64, error) {
	data, err := readFixtureFile("/work", name)
	if err != nil {
		return 0, 0, errors.New("fixture identity receipt unavailable")
	}

	var a, b uint64

	if _, err := fmt.Sscanf(string(data), "%d %d", &a, &b); err != nil || a == 0 || b == 0 {
		return 0, 0, errors.New("fixture identity receipt invalid")
	}

	return a, b, nil
}

func verifyWriterProcess(writer string, pid int, ticks uint64) error {
	proc := "/proc/" + strconv.Itoa(pid)

	stat, err := readFixtureFile(proc, "stat")
	if err != nil {
		return errors.New("fixture incumbent process stat unavailable")
	}

	_, rest, ok := strings.CutLast(string(stat), ") ")
	fields := strings.Fields(rest)

	if !ok || len(fields) < 20 || fields[19] != strconv.FormatUint(ticks, 10) {
		return errors.New("fixture incumbent generation changed")
	}

	device, inode, err := fixtureIdentityPair(writer + ".executable")
	if err != nil {
		return err
	}

	var executable syscall.Stat_t

	if statErr := syscall.Stat(proc+"/exe", &executable); statErr != nil || executable.Dev != device || executable.Ino != inode {
		return errors.New("fixture incumbent executable identity differs")
	}

	expected, err := readFixtureFile("/work", writer+".argv")
	if err != nil {
		return errors.New("fixture incumbent argument receipt unavailable")
	}

	actual, err := readFixtureFile(proc, "cmdline")
	if err != nil || !bytes.Equal(actual, expected) {
		return errors.New("fixture incumbent argument vector differs")
	}

	return nil
}

func guardWriter(writer string, stop bool) error {
	if _, err := os.Stat("/run/.containerenv"); err != nil {
		return errors.New("fixture incumbent guard requires the Podman guest")
	}

	pid, ticks, err := fixtureIdentityPair(writer + ".process")
	if err != nil {
		return err
	}

	if pid <= 1 || pid > 1<<22 {
		return errors.New("fixture incumbent PID outside the guest range")
	}

	process, err := os.FindProcess(int(pid))
	if err != nil {
		return errors.New("fixture incumbent process unavailable")
	}

	var actionErr error

	handleErr := process.WithHandle(func(_ uintptr) {
		actionErr = verifyWriterProcess(writer, process.Pid, ticks)
		if actionErr == nil && stop {
			actionErr = process.Signal(syscall.SIGTERM)
		}
	})
	releaseErr := process.Release()

	if handleErr != nil {
		return errors.New("fixture incumbent pidfd unavailable")
	}

	if actionErr != nil {
		return fmt.Errorf("check fixture incumbent and requested action: %w", actionErr)
	}

	if releaseErr != nil {
		return fmt.Errorf("release fixture incumbent pidfd: %w", releaseErr)
	}

	fmt.Printf("fixture %s verified: pid=%d start_ticks=%d term_sent=%t\n", writer, pid, ticks, stop)

	return nil
}
