package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PublicKeyInfoEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u000e\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcs/C;", "", "", "id", "userId", "pubKeyToken", "", "encryptKey", "signKey", "chainSign", "createAt", "pkSetToken", "<init>", "(Ljava/lang/Long;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;J)V", "a", "Ljava/lang/Long;", "d", "()Ljava/lang/Long;", "b", "J", "h", "()J", "c", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long pubKeyToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String encryptKey;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String signKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String chainSign;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Long createAt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final long pkSetToken;

    public C(Long l, long j, long j2, String str, String str2, String str3, Long l2, long j3) {
        this.id = l;
        this.userId = j;
        this.pubKeyToken = j2;
        this.encryptKey = str;
        this.signKey = str2;
        this.chainSign = str3;
        this.createAt = l2;
        this.pkSetToken = j3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChainSign() {
        return this.chainSign;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getCreateAt() {
        return this.createAt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEncryptKey() {
        return this.encryptKey;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getPkSetToken() {
        return this.pkSetToken;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getPubKeyToken() {
        return this.pubKeyToken;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSignKey() {
        return this.signKey;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public /* synthetic */ C(Long l, long j, long j2, String str, String str2, String str3, Long l2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, j, j2, str, str2, str3, l2, j3);
    }
}
