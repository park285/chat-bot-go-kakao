package Yt;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Yt.a, reason: from toString */
/* JADX INFO: compiled from: CreateExpiringMediaItemParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u001e"}, d2 = {"LYt/a;", "", "", "chatLogId", "", "kageToken", "LYt/j;", "type", "", "chatLogCreatedAt", "<init>", "(JLjava/lang/String;LYt/j;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Ljava/lang/String;", "c", "LYt/j;", "d", "()LYt/j;", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateExpiringMediaItemParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String kageToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final j type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int chatLogCreatedAt;

    public CreateExpiringMediaItemParams(long j, String str, j jVar, int i) {
        Intrinsics.j(str, "kageToken");
        Intrinsics.j(jVar, "type");
        this.chatLogId = j;
        this.kageToken = str;
        this.type = jVar;
        this.chatLogCreatedAt = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getChatLogCreatedAt() {
        return this.chatLogCreatedAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKageToken() {
        return this.kageToken;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final j getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateExpiringMediaItemParams)) {
            return false;
        }
        CreateExpiringMediaItemParams createExpiringMediaItemParams = (CreateExpiringMediaItemParams) other;
        return this.chatLogId == createExpiringMediaItemParams.chatLogId && Intrinsics.e(this.kageToken, createExpiringMediaItemParams.kageToken) && this.type == createExpiringMediaItemParams.type && this.chatLogCreatedAt == createExpiringMediaItemParams.chatLogCreatedAt;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.chatLogId) * 31) + this.kageToken.hashCode()) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.chatLogCreatedAt);
    }

    public String toString() {
        return "CreateExpiringMediaItemParams(chatLogId=" + this.chatLogId + ", kageToken=" + this.kageToken + ", type=" + this.type + ", chatLogCreatedAt=" + this.chatLogCreatedAt + ")";
    }
}
