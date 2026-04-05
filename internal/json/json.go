package json

import (
	stdjson "encoding/json"
	"fmt"
	"io"

	"github.com/bytedance/sonic"
	"github.com/bytedance/sonic/decoder"
)

type (
	RawMessage         = stdjson.RawMessage
	SyntaxError        = decoder.SyntaxError
	UnmarshalTypeError = decoder.MismatchTypeError
	Encoder            = sonic.Encoder
	Decoder            = sonic.Decoder
)

var api = sonic.ConfigDefault

func Marshal(v any) ([]byte, error) {
	out, err := api.Marshal(v)
	if err != nil {
		return nil, fmt.Errorf("marshal json: %w", err)
	}

	return out, nil
}

func Unmarshal(data []byte, v any) error {
	if err := api.Unmarshal(data, v); err != nil {
		return fmt.Errorf("unmarshal json: %w", err)
	}

	return nil
}

func NewEncoder(w io.Writer) Encoder {
	return api.NewEncoder(w)
}

func NewDecoder(r io.Reader) Decoder {
	return api.NewDecoder(r)
}
