package cs;

import kotlin.Metadata;

/* JADX INFO: compiled from: SecretKeyInfoEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcs/G;", "", "", "id", "chatId", "secretKeyToken", "", "secretKey", "createAt", "<init>", "(Ljava/lang/Long;JJLjava/lang/String;Ljava/lang/Long;)V", "a", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "b", "J", "()J", "e", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long secretKeyToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String secretKey;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Long createAt;

    public G(Long l, long j, long j2, String str, Long l2) {
        this.id = l;
        this.chatId = j;
        this.secretKeyToken = j2;
        this.secretKey = str;
        this.createAt = l2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getCreateAt() {
        return this.createAt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSecretKey() {
        return this.secretKey;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getSecretKeyToken() {
        return this.secretKeyToken;
    }
}
