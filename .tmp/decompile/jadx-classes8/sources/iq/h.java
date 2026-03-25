package iq;

import Kz0.N;
import Kz0.O;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: V2SLSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR#\u0010\"\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Liq/h;", "LKz0/N;", "LKz0/g;", "source", "Ljava/security/Key;", "symmetricKey", "Liq/b;", "v2SLEncryption", "<init>", "(LKz0/g;Ljava/security/Key;Liq/b;)V", "LKz0/e;", "sink", "", "byteCount", "n2", "(LKz0/e;J)J", "", "close", "()V", "LKz0/O;", "v", "()LKz0/O;", "C", "LKz0/g;", "D", "Ljava/security/Key;", "E", "Liq/b;", "Ljavax/crypto/Cipher;", "kotlin.jvm.PlatformType", "F", "Lkotlin/Lazy;", "e", "()Ljavax/crypto/Cipher;", "cipher", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h implements N {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Kz0.g source;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Key symmetricKey;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final EnumC2825b v2SLEncryption;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Lazy cipher;

    public h(Kz0.g gVar, Key key, EnumC2825b enumC2825b) {
        Intrinsics.j(gVar, "source");
        Intrinsics.j(key, "symmetricKey");
        Intrinsics.j(enumC2825b, "v2SLEncryption");
        this.source = gVar;
        this.symmetricKey = key;
        this.v2SLEncryption = enumC2825b;
        this.cipher = LazyKt__LazyJVMKt.b(new Function0() { // from class: iq.g
            public final Object invoke() {
                return h.d(this.C);
            }
        });
    }

    public static final Cipher d(h hVar) {
        return Cipher.getInstance(hVar.v2SLEncryption.getAlgorithm());
    }

    public void close() {
        this.source.close();
    }

    public final Cipher e() {
        return (Cipher) this.cipher.getValue();
    }

    public long n2(Kz0.e sink, long byteCount) throws IOException {
        Intrinsics.j(sink, "sink");
        int iD4 = this.source.d4();
        if (iD4 > 131068) {
            throw new IOException("too large block size : " + iD4);
        }
        try {
            byte[] bArrD3 = this.source.d3(this.v2SLEncryption.getIvSize());
            byte[] bArrD32 = this.source.d3(iD4 - this.v2SLEncryption.getIvSize());
            Cipher cipherE = e();
            cipherE.init(2, this.symmetricKey, new GCMParameterSpec(EnumC2825b.GCM_TAG_BITS_LENGTH, bArrD3));
            byte[] bArrDoFinal = cipherE.doFinal(bArrD32);
            Intrinsics.g(bArrDoFinal);
            sink.R(bArrDoFinal);
            return bArrDoFinal.length;
        } catch (GeneralSecurityException e) {
            throw new IOException(e);
        }
    }

    public O v() {
        return this.source.v();
    }
}
