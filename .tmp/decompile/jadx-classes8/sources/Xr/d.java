package Xr;

import com.kakao.talk.secret.LocoCipherHelper;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CipherSpec.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\nB+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"LXr/d;", "", "", "key", "nonce", "", "algorithm", "transformation", "<init>", "([B[BLjava/lang/String;Ljava/lang/String;)V", "a", "[B", "b", "()[B", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final byte[] key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final byte[] nonce;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String algorithm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String transformation;

    /* JADX INFO: renamed from: Xr.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CipherSpec.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\tJ7\u0010\u0011\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0013\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000fH\u0007¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\"\u0010!¨\u0006#"}, d2 = {"LXr/d$a;", "", "<init>", "()V", "", "data", "LXr/d;", "spec", "d", "([BLXr/d;)[B", "a", "Ljava/security/Key;", "key", "Ljava/security/SecureRandom;", "random", "", "transformation", "e", "([BLjava/security/Key;Ljava/security/SecureRandom;Ljava/lang/String;)[B", "b", "([BLjava/security/Key;Ljava/lang/String;)[B", "Ljavax/crypto/Cipher;", "cipher", "", "maxLen", "g", "(Ljavax/crypto/Cipher;I)I", "Ljava/io/InputStream;", "in", "Ljava/io/OutputStream;", "out", "digest", "f", "(Ljava/io/InputStream;Ljava/io/OutputStream;LXr/d;Ljava/lang/String;)[B", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.secret.LocoCipherHelper$LocoCipherException */
        @JvmStatic
        public final byte[] a(byte[] data, d spec) throws LocoCipherHelper.LocoCipherException {
            Intrinsics.j(spec, "spec");
            try {
                Cipher cipher = Cipher.getInstance(spec.getTransformation());
                cipher.init(2, new SecretKeySpec(spec.getKey(), spec.getAlgorithm()), new IvParameterSpec(spec.getNonce()));
                byte[] bArrDoFinal = cipher.doFinal(data);
                Intrinsics.g(bArrDoFinal);
                return bArrDoFinal;
            } catch (Exception e) {
                throw new LocoCipherHelper.LocoCipherException(e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.secret.LocoCipherHelper$LocoCipherException */
        @JvmStatic
        public final byte[] b(byte[] data, Key key, String transformation) throws LocoCipherHelper.LocoCipherException {
            try {
                Cipher cipher = Cipher.getInstance(transformation);
                cipher.init(2, key);
                byte[] bArrDoFinal = cipher.doFinal(data);
                Intrinsics.g(bArrDoFinal);
                return bArrDoFinal;
            } catch (Exception e) {
                throw new LocoCipherHelper.LocoCipherException(e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.secret.LocoCipherHelper$LocoCipherException */
        @JvmStatic
        public final byte[] c(InputStream in2, OutputStream out, d spec, String digest) throws IOException, LocoCipherHelper.LocoCipherException {
            Intrinsics.j(in2, "in");
            Intrinsics.j(out, "out");
            Intrinsics.j(spec, "spec");
            Intrinsics.j(digest, "digest");
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(spec.getKey(), spec.getAlgorithm());
                Cipher cipher = Cipher.getInstance(spec.getTransformation());
                cipher.init(2, secretKeySpec, new IvParameterSpec(spec.getNonce()));
                Intrinsics.g(cipher);
                int iG = g(cipher, 4096);
                byte[] bArr = new byte[iG];
                byte[] bArr2 = new byte[iG];
                MessageDigest messageDigest = MessageDigest.getInstance(digest);
                int iUpdate = 0;
                while (true) {
                    int i = in2.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    iUpdate = cipher.update(bArr, 0, i, bArr2);
                    messageDigest.update(bArr2, 0, iUpdate);
                    out.write(bArr2, 0, iUpdate);
                }
                int iDoFinal = cipher.doFinal(bArr2, iUpdate);
                if (iDoFinal > 0) {
                    messageDigest.update(bArr2, iUpdate, iDoFinal);
                    out.write(bArr2, iUpdate, iDoFinal);
                }
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics.g(bArrDigest);
                return bArrDigest;
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                throw new LocoCipherHelper.LocoCipherException(e2);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.secret.LocoCipherHelper$LocoCipherException */
        @JvmStatic
        public final byte[] d(byte[] data, d spec) throws LocoCipherHelper.LocoCipherException {
            Intrinsics.j(spec, "spec");
            try {
                Cipher cipher = Cipher.getInstance(spec.getTransformation());
                cipher.init(1, new SecretKeySpec(spec.getKey(), spec.getAlgorithm()), new IvParameterSpec(spec.getNonce()));
                byte[] bArrDoFinal = cipher.doFinal(data);
                Intrinsics.g(bArrDoFinal);
                return bArrDoFinal;
            } catch (Exception e) {
                throw new LocoCipherHelper.LocoCipherException(e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.secret.LocoCipherHelper$LocoCipherException */
        @JvmStatic
        public final byte[] e(byte[] data, Key key, SecureRandom random, String transformation) throws LocoCipherHelper.LocoCipherException {
            try {
                Cipher cipher = Cipher.getInstance(transformation);
                cipher.init(1, key, random);
                byte[] bArrDoFinal = cipher.doFinal(data);
                Intrinsics.g(bArrDoFinal);
                return bArrDoFinal;
            } catch (Exception e) {
                throw new LocoCipherHelper.LocoCipherException(e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.secret.LocoCipherHelper$LocoCipherException */
        @JvmStatic
        public final byte[] f(InputStream in2, OutputStream out, d spec, String digest) throws IOException, LocoCipherHelper.LocoCipherException {
            Intrinsics.j(in2, "in");
            Intrinsics.j(out, "out");
            Intrinsics.j(spec, "spec");
            Intrinsics.j(digest, "digest");
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(spec.getKey(), spec.getAlgorithm());
                Cipher cipher = Cipher.getInstance(spec.getTransformation());
                cipher.init(1, secretKeySpec, new IvParameterSpec(spec.getNonce()));
                Intrinsics.g(cipher);
                int iG = g(cipher, 4096);
                byte[] bArr = new byte[iG];
                byte[] bArr2 = new byte[iG];
                MessageDigest messageDigest = MessageDigest.getInstance(digest);
                int iUpdate = 0;
                while (true) {
                    int i = in2.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i);
                    iUpdate = cipher.update(bArr, 0, i, bArr2);
                    out.write(bArr2, 0, iUpdate);
                }
                int iDoFinal = cipher.doFinal(bArr2, iUpdate);
                if (iDoFinal > 0) {
                    out.write(bArr2, iUpdate, iDoFinal);
                }
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics.g(bArrDigest);
                return bArrDigest;
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                throw new LocoCipherHelper.LocoCipherException(e2);
            }
        }

        @JvmStatic
        public final int g(Cipher cipher, int maxLen) {
            Intrinsics.j(cipher, "cipher");
            int blockSize = cipher.getBlockSize();
            return kotlin.ranges.b.m(maxLen, (maxLen / blockSize) * blockSize);
        }

        public Companion() {
        }
    }

    public d(byte[] bArr, byte[] bArr2, String str, String str2) {
        Intrinsics.j(str, "algorithm");
        Intrinsics.j(str2, "transformation");
        this.key = bArr;
        this.nonce = bArr2;
        this.algorithm = str;
        this.transformation = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAlgorithm() {
        return this.algorithm;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTransformation() {
        return this.transformation;
    }
}
