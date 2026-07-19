package securitye2e

import (
	"crypto/rand"
	"crypto/rsa"
	"crypto/x509"
	"crypto/x509/pkix"
	"encoding/pem"
	"errors"
	"fmt"
	"math/big"
	"net"
	"os"
	"path/filepath"
	"time"
)

const certificateServerName = "localhost"

type CertificateFiles struct {
	CACertFile     string
	ServerCertFile string
	ServerKeyFile  string
	ServerName     string
}

func CreateCertificateFiles(runtimeDir, h3Addr string) (CertificateFiles, error) {
	host, _, err := net.SplitHostPort(h3Addr)
	if err != nil {
		return CertificateFiles{}, fmt.Errorf("parse H3 address: %w", err)
	}

	ip := net.ParseIP(host)
	if ip == nil || !ip.IsLoopback() {
		return CertificateFiles{}, errors.New("H3 certificate address must be loopback")
	}

	if mkdirErr := os.MkdirAll(runtimeDir, 0o700); mkdirErr != nil {
		return CertificateFiles{}, fmt.Errorf("create certificate runtime directory: %w", mkdirErr)
	}

	caCert, caKey, err := createCertificateAuthority()
	if err != nil {
		return CertificateFiles{}, fmt.Errorf("create certificate authority: %w", err)
	}

	serverCert, serverKey, err := createServerCertificate(caCert, caKey, ip)
	if err != nil {
		return CertificateFiles{}, fmt.Errorf("create H3 server certificate: %w", err)
	}

	files := CertificateFiles{
		CACertFile:     filepath.Join(runtimeDir, "garak-e2e-ca.pem"),
		ServerCertFile: filepath.Join(runtimeDir, "garak-e2e-server.pem"),
		ServerKeyFile:  filepath.Join(runtimeDir, "garak-e2e-server-key.pem"),
		ServerName:     certificateServerName,
	}
	if err := writePEMFile(files.CACertFile, "CERTIFICATE", caCert.Raw, 0o600); err != nil {
		return CertificateFiles{}, fmt.Errorf("write certificate authority file: %w", err)
	}

	if err := writePEMFile(files.ServerCertFile, "CERTIFICATE", serverCert.Raw, 0o600); err != nil {
		return CertificateFiles{}, fmt.Errorf("write H3 server certificate file: %w", err)
	}

	if err := writePEMFile(files.ServerKeyFile, "RSA PRIVATE KEY", x509.MarshalPKCS1PrivateKey(serverKey), 0o600); err != nil {
		return CertificateFiles{}, fmt.Errorf("write H3 server key file: %w", err)
	}

	return files, nil
}

func createCertificateAuthority() (*x509.Certificate, *rsa.PrivateKey, error) {
	key, err := rsa.GenerateKey(rand.Reader, 2048)
	if err != nil {
		return nil, nil, fmt.Errorf("generate certificate authority key: %w", err)
	}

	template, err := newCertificateTemplate("chatbotgo-garak-e2e-ca")
	if err != nil {
		return nil, nil, fmt.Errorf("create certificate authority template: %w", err)
	}

	template.IsCA = true
	template.KeyUsage = x509.KeyUsageDigitalSignature | x509.KeyUsageCertSign
	template.BasicConstraintsValid = true

	der, err := x509.CreateCertificate(rand.Reader, template, template, &key.PublicKey, key)
	if err != nil {
		return nil, nil, fmt.Errorf("create certificate authority: %w", err)
	}

	cert, err := x509.ParseCertificate(der)
	if err != nil {
		return nil, nil, fmt.Errorf("parse certificate authority: %w", err)
	}

	return cert, key, nil
}

func createServerCertificate(ca *x509.Certificate, caKey *rsa.PrivateKey, ip net.IP) (*x509.Certificate, *rsa.PrivateKey, error) {
	key, err := rsa.GenerateKey(rand.Reader, 2048)
	if err != nil {
		return nil, nil, fmt.Errorf("generate server certificate key: %w", err)
	}

	template, err := newCertificateTemplate(certificateServerName)
	if err != nil {
		return nil, nil, fmt.Errorf("create server certificate template: %w", err)
	}

	template.DNSNames = []string{certificateServerName}
	template.IPAddresses = []net.IP{ip}
	template.KeyUsage = x509.KeyUsageDigitalSignature | x509.KeyUsageKeyEncipherment
	template.ExtKeyUsage = []x509.ExtKeyUsage{x509.ExtKeyUsageServerAuth}
	template.BasicConstraintsValid = true

	der, err := x509.CreateCertificate(rand.Reader, template, ca, &key.PublicKey, caKey)
	if err != nil {
		return nil, nil, fmt.Errorf("create server certificate: %w", err)
	}

	cert, err := x509.ParseCertificate(der)
	if err != nil {
		return nil, nil, fmt.Errorf("parse server certificate: %w", err)
	}

	return cert, key, nil
}

func newCertificateTemplate(commonName string) (*x509.Certificate, error) {
	serial, err := rand.Int(rand.Reader, new(big.Int).Lsh(big.NewInt(1), 128))
	if err != nil {
		return nil, fmt.Errorf("generate certificate serial: %w", err)
	}

	now := time.Now().UTC()

	return &x509.Certificate{
		SerialNumber: serial,
		Subject:      pkix.Name{CommonName: commonName},
		NotBefore:    now.Add(-time.Minute),
		NotAfter:     now.Add(2 * time.Hour),
	}, nil
}

func writePEMFile(path, blockType string, value []byte, mode os.FileMode) error {
	data := pem.EncodeToMemory(&pem.Block{Type: blockType, Bytes: value})
	if err := os.WriteFile(path, data, mode); err != nil {
		return fmt.Errorf("write certificate file %s: %w", filepath.Base(path), err)
	}

	return nil
}
