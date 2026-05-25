package gemini

import (
	"errors"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
	"google.golang.org/genai"
)

type generateImageTestCase struct {
	name              string
	client            *Client
	prompt            string
	systemInstruction string
	want              *ImageGenerationResult
	wantErr           string
	assertCall        func(t *testing.T, fake *fakeModelAPI)
}

func TestGenerateImage(t *testing.T) {
	t.Parallel()

	for _, tt := range generateImageTestCases(t) {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assertGenerateImageResult(t, &tt)
		})
	}
}

func generateImageTestCases(t *testing.T) []generateImageTestCase {
	t.Helper()

	return []generateImageTestCase{
		newGenerateImageTextAndImageCase(t),
		newGenerateImageImageOnlyCase(t),
		newGenerateImageNoImageCase(t),
		newGenerateImageNilResponseCase(t),
		newGenerateImageEmptyCandidatesCase(t),
		newGenerateImageInvalidMIMECase(t),
		newGenerateImageMultipleImagesCase(t),
		newGenerateImageEmptyImageDataCase(t),
		newGenerateImageAPIErrorCase(t),
		newGenerateImageEmptyModelCase(),
	}
}

func assertGenerateImageResult(t *testing.T, tt *generateImageTestCase) {
	t.Helper()

	got, err := tt.client.GenerateImage(t.Context(), tt.prompt, tt.systemInstruction)
	if tt.wantErr != "" {
		require.EqualError(t, err, tt.wantErr)
		assert.Nil(t, got)

		return
	}

	require.NoError(t, err)
	require.NotNil(t, got)
	assert.Equal(t, tt.want, got)

	fake, ok := tt.client.models.(*fakeModelAPI)
	require.True(t, ok)

	if tt.assertCall != nil {
		tt.assertCall(t, fake)
	}
}

func newGenerateImageTextAndImageCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name: "text and image response",
		client: testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
			Candidates: []*genai.Candidate{{
				Content: &genai.Content{Parts: []*genai.Part{
					{Text: "  first line  "},
					{InlineData: &genai.Blob{Data: []byte("png-data"), MIMEType: mimeImagePNG}},
					{Text: "second line"},
				}},
			}},
		}}),
		prompt:            "draw a factory",
		systemInstruction: "  keep it bright  ",
		want: &ImageGenerationResult{
			Text:      "first line\nsecond line",
			ImageData: []byte("png-data"),
			MIMEType:  mimeImagePNG,
		},
		assertCall: assertImageGenerateCallWithSystemInstruction,
	}
}

func newGenerateImageImageOnlyCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name: "image only response",
		client: testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
			Candidates: []*genai.Candidate{{
				Content: &genai.Content{Parts: []*genai.Part{{
					InlineData: &genai.Blob{Data: []byte("jpeg-data"), MIMEType: mimeImageJPEG},
				}}},
			}},
		}}),
		prompt:            "draw a belt",
		systemInstruction: "",
		want: &ImageGenerationResult{
			Text:      "",
			ImageData: []byte("jpeg-data"),
			MIMEType:  mimeImageJPEG,
		},
		assertCall: assertImageGenerateCallWithoutSystemInstruction,
	}
}

func newGenerateImageNoImageCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name: "no image part",
		client: testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
			Candidates: []*genai.Candidate{{Content: &genai.Content{Parts: []*genai.Part{{Text: "text only"}}}}},
		}}),
		prompt:  testDrawPrompt,
		wantErr: "parse image generation response: gemini image generate returned no image part",
	}
}

func newGenerateImageNilResponseCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name:    "nil response",
		client:  testClient(t, &fakeModelAPI{}),
		prompt:  testDrawPrompt,
		wantErr: "parse image generation response: extract image generation parts: gemini image generate returned empty response",
	}
}

func newGenerateImageEmptyCandidatesCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name: "empty candidates",
		client: testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
			Candidates: []*genai.Candidate{},
		}}),
		prompt:  testDrawPrompt,
		wantErr: "parse image generation response: extract image generation parts: gemini image generate returned empty response",
	}
}

func newGenerateImageInvalidMIMECase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name: "invalid mime type",
		client: testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
			Candidates: []*genai.Candidate{{
				Content: &genai.Content{Parts: []*genai.Part{{
					InlineData: &genai.Blob{Data: []byte("gif-data"), MIMEType: "image/gif"},
				}}},
			}},
		}}),
		prompt:  testDrawPrompt,
		wantErr: "parse image generation response: collect image generation parts: assign image generation inline data: unsupported image MIME type: image/gif",
	}
}

func newGenerateImageMultipleImagesCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name: "multiple image parts uses first",
		client: testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
			Candidates: []*genai.Candidate{{
				Content: &genai.Content{Parts: []*genai.Part{
					{InlineData: &genai.Blob{Data: []byte("first"), MIMEType: mimeImagePNG}},
					{InlineData: &genai.Blob{Data: []byte("second"), MIMEType: mimeImageJPEG}},
				}},
			}},
		}}),
		prompt: testDrawPrompt,
		want: &ImageGenerationResult{
			Text:      "",
			ImageData: []byte("first"),
			MIMEType:  mimeImagePNG,
		},
	}
}

func newGenerateImageEmptyImageDataCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name: "empty image data",
		client: testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
			Candidates: []*genai.Candidate{{
				Content: &genai.Content{Parts: []*genai.Part{{
					InlineData: &genai.Blob{Data: nil, MIMEType: mimeImagePNG},
				}}},
			}},
		}}),
		prompt:  testDrawPrompt,
		wantErr: "parse image generation response: collect image generation parts: assign image generation inline data: gemini image generate returned empty image data",
	}
}

func newGenerateImageAPIErrorCase(t *testing.T) generateImageTestCase {
	t.Helper()

	return generateImageTestCase{
		name:    "api error",
		client:  testClient(t, &fakeModelAPI{generateErr: errors.New("backend failed")}),
		prompt:  testDrawPrompt,
		wantErr: "gemini image generate: generate fake model content: fake generate content: backend failed",
	}
}

func newGenerateImageEmptyModelCase() generateImageTestCase {
	return generateImageTestCase{
		name:    "empty model",
		client:  &Client{models: &fakeModelAPI{}},
		prompt:  testDrawPrompt,
		wantErr: "image generation model not configured",
	}
}

func assertImageGenerateCallWithSystemInstruction(t *testing.T, fake *fakeModelAPI) {
	t.Helper()

	require.Equal(t, "image-gen-model", fake.generateModel)
	require.Len(t, fake.generateContent, 1)
	require.NotNil(t, fake.generateContent[0])
	require.Equal(t, messageRoleUser, fake.generateContent[0].Role)
	require.Len(t, fake.generateContent[0].Parts, 1)
	assert.Equal(t, "draw a factory", fake.generateContent[0].Parts[0].Text)

	require.NotNil(t, fake.generateConfig)
	assert.Equal(t, []string{"TEXT", "IMAGE"}, fake.generateConfig.ResponseModalities)
	require.NotNil(t, fake.generateConfig.ImageConfig)
	assert.Equal(t, "1K", fake.generateConfig.ImageConfig.ImageSize)
	require.NotNil(t, fake.generateConfig.SystemInstruction)
	require.Len(t, fake.generateConfig.SystemInstruction.Parts, 1)
	assert.Equal(t, "keep it bright", fake.generateConfig.SystemInstruction.Parts[0].Text)
}

func assertImageGenerateCallWithoutSystemInstruction(t *testing.T, fake *fakeModelAPI) {
	t.Helper()

	require.NotNil(t, fake.generateConfig)
	assert.Nil(t, fake.generateConfig.SystemInstruction)
}

func TestBuildImageGenConfig(t *testing.T) {
	t.Parallel()

	cfg := buildImageGenConfig("  obey the palette  ")
	require.NotNil(t, cfg)
	assert.Equal(t, []string{"TEXT", "IMAGE"}, cfg.ResponseModalities)

	require.NotNil(t, cfg.ImageConfig)
	assert.Equal(t, "1K", cfg.ImageConfig.ImageSize)

	require.NotNil(t, cfg.SystemInstruction)
	require.Len(t, cfg.SystemInstruction.Parts, 1)
	assert.Equal(t, "obey the palette", cfg.SystemInstruction.Parts[0].Text)
}

func TestBuildImageGenConfigWithoutSystemInstruction(t *testing.T) {
	t.Parallel()

	cfg := buildImageGenConfig("   ")
	require.NotNil(t, cfg)
	assert.Nil(t, cfg.SystemInstruction)
}

func TestGenerateImageUsesImageAPI(t *testing.T) {
	t.Parallel()

	defaultFake := &fakeModelAPI{generateErr: errors.New("should not be called")}
	imageFake := &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{Parts: []*genai.Part{
				{InlineData: &genai.Blob{Data: []byte("png"), MIMEType: mimeImagePNG}},
			}},
		}},
	}}

	client := &Client{
		models:        defaultFake,
		imageModels:   imageFake,
		imageGenModel: "image-model",
		timeout:       1,
	}

	got, err := client.GenerateImage(t.Context(), "draw", "")
	require.NoError(t, err)
	assert.Equal(t, []byte("png"), got.ImageData)
	assert.Equal(t, "image-model", imageFake.generateModel)
}

func TestParseImageGenResponseEmptyCandidateContent(t *testing.T) {
	t.Parallel()

	_, err := parseImageGenResponse(&genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{Content: nil}},
	})
	require.EqualError(t, err, "extract image generation parts: gemini image generate returned empty response")
}
