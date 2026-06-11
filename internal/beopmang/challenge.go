package beopmang

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"net/http"
	"strconv"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

// challengeBody는 PoW 챌린지 응답 본문이다.
type challengeBody struct {
	Error      string `json:"error"`
	Challenge  string `json:"challenge"`
	Difficulty int    `json:"difficulty"`
}

// solveAPIChallenge는 429 응답 본문에서 PoW 챌린지를 파싱하고 풀어 재요청용 헤더를 반환한다.
// Challenge_required가 아닌 429 응답이면 에러를 반환한다.
func solveAPIChallenge(ctx context.Context, body []byte) (http.Header, error) {
	var challenge challengeBody

	if err := json.Unmarshal(body, &challenge); err != nil {
		return nil, fmt.Errorf("parse challenge: %w", err)
	}

	if challenge.Error != "challenge_required" || challenge.Challenge == "" || challenge.Difficulty <= 0 {
		return nil, fmt.Errorf("not a challenge: %s", challenge.Error)
	}

	nonce, err := solvePoW(ctx, challenge.Challenge, challenge.Difficulty)
	if err != nil {
		return nil, fmt.Errorf("solve pow: %w", err)
	}

	headers := make(http.Header)
	headers.Set("X-Challenge-Id", challenge.Challenge)
	headers.Set("X-Challenge-Response", nonce)

	return headers, nil
}

const (
	// MaxPoWDifficulty는 외부 API가 요구할 수 있는 최대 난이도이다.
	maxPoWDifficulty = 6
	// MaxPoWIterations는 nonce 탐색의 최대 반복 횟수이다.
	maxPoWIterations = 20_000_000
)

var errPoWUnsolvable = errors.New("pow challenge unsolvable within limits")

var errPoWDifficultyTooHigh = errors.New("pow difficulty exceeds client limit")

// SolvePoW는 SHA256(challenge + nonce)의 앞 difficulty자리가 0이 되는 nonce를 찾는다.
// Context 취소 시 또는 반복 상한 초과 시 에러를 반환한다.
func solvePoW(ctx context.Context, challenge string, difficulty int) (string, error) {
	if difficulty > maxPoWDifficulty {
		return "", fmt.Errorf("%w: %d > %d", errPoWDifficultyTooHigh, difficulty, maxPoWDifficulty)
	}

	prefix := strings.Repeat("0", difficulty)

	for i := range maxPoWIterations {
		if i%10000 == 0 && ctx.Err() != nil {
			return "", fmt.Errorf("pow canceled: %w", ctx.Err())
		}

		nonce := strconv.Itoa(i)
		hash := sha256.Sum256([]byte(challenge + nonce))
		hexHash := hex.EncodeToString(hash[:])

		if strings.HasPrefix(hexHash, prefix) {
			return nonce, nil
		}
	}

	return "", errPoWUnsolvable
}
