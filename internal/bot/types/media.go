package types

// ImageDownloadResult는 다운로드한 이미지 바이트와 MIME 타입을 담는 공용 결과다.
type ImageDownloadResult struct {
	Data     []byte
	MIMEType string
}
