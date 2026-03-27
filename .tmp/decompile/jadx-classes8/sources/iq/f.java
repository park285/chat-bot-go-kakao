package iq;

import Kz0.L;
import Kz0.O;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: V2SLSink.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R#\u00100\u001a\n +*\u0004\u0018\u00010*0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Liq/f;", "LKz0/L;", "LKz0/f;", "sink", "Ljava/security/Key;", "symmetricKey", "Liq/b;", "v2SLEncryption", "<init>", "(LKz0/f;Ljava/security/Key;Liq/b;)V", "LKz0/e;", "source", "", "byteCount", "", "A0", "(LKz0/e;J)V", "close", "()V", "flush", "LKz0/O;", "v", "()LKz0/O;", "", "f", "()[B", "d", "h", "C", "LKz0/f;", "D", "Ljava/security/Key;", "E", "Liq/b;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "F", "Ljava/util/concurrent/atomic/AtomicBoolean;", "handshake", "Ljava/security/SecureRandom;", "G", "Ljava/security/SecureRandom;", "generator", "Ljavax/crypto/Cipher;", "kotlin.jvm.PlatformType", "H", "Lkotlin/Lazy;", "g", "()Ljavax/crypto/Cipher;", "cipher", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements L {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Kz0.f sink;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Key symmetricKey;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final EnumC2825b v2SLEncryption;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final AtomicBoolean handshake;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final SecureRandom generator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Lazy cipher;

    public f(Kz0.f fVar, Key key, EnumC2825b enumC2825b) {
        Intrinsics.j(fVar, "sink");
        Intrinsics.j(key, "symmetricKey");
        Intrinsics.j(enumC2825b, "v2SLEncryption");
        this.sink = fVar;
        this.symmetricKey = key;
        this.v2SLEncryption = enumC2825b;
        this.handshake = new AtomicBoolean(false);
        this.generator = new SecureRandom();
        this.cipher = LazyKt__LazyJVMKt.b(new Function0() { // from class: iq.e
            public final Object invoke() {
                return f.e(this.C);
            }
        });
    }

    public static final Cipher e(f fVar) {
        return Cipher.getInstance(fVar.v2SLEncryption.getAlgorithm());
    }

    private final Cipher g() {
        return (Cipher) this.cipher.getValue();
    }

    public void A0(Kz0.e source, long byteCount) throws IOException {
        Intrinsics.j(source, "source");
        d();
        try {
            byte[] bArrF = f();
            Cipher cipherG = g();
            cipherG.init(1, this.symmetricKey, new GCMParameterSpec(EnumC2825b.GCM_TAG_BITS_LENGTH, bArrF));
            byte[] bArrDoFinal = cipherG.doFinal(source.d3(byteCount));
            this.sink.c1(bArrF.length + bArrDoFinal.length);
            this.sink.write(bArrF);
            Kz0.f fVar = this.sink;
            Intrinsics.g(bArrDoFinal);
            fVar.write(bArrDoFinal);
            this.sink.flush();
        } catch (GeneralSecurityException e) {
            throw new IOException(e);
        }
    }

    public void close() {
        this.sink.close();
    }

    public final void d() throws IOException {
        try {
            if (this.handshake.compareAndSet(false, true)) {
                h();
            }
        } catch (Throwable th) {
            this.handshake.set(false);
            throw new IOException(th);
        }
    }

    public final byte[] f() {
        byte[] bArr = new byte[this.v2SLEncryption.getIvSize()];
        this.generator.nextBytes(bArr);
        return bArr;
    }

    public void flush() {
        this.sink.flush();
    }

    public final void h() {
        C2827d c2827d = C2827d.a;
        byte[] encoded = this.symmetricKey.getEncoded();
        Intrinsics.i(encoded, "getEncoded(...)");
        this.sink.write(c2827d.c(encoded, this.v2SLEncryption));
        this.sink.flush();
    }

    public O v() {
        return this.sink.v();
    }
}
