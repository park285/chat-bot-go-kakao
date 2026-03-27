package Xr;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AESCTRKeySet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"LXr/b;", "", "", "aesKey", "nonce", "hmacKey", "<init>", "([B[B[B)V", "a", "[B", "b", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @JvmField
    public final byte[] aesKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    public final byte[] nonce;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @JvmField
    public final byte[] hmacKey;

    public b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        Intrinsics.j(bArr, "aesKey");
        Intrinsics.j(bArr2, "nonce");
        Intrinsics.j(bArr3, "hmacKey");
        this.aesKey = bArr;
        this.nonce = bArr2;
        this.hmacKey = bArr3;
    }
}
