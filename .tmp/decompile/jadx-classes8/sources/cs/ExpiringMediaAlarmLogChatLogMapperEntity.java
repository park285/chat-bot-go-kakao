package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.k, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogChatLogMapperEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u0018\u0010\u0010¨\u0006 "}, d2 = {"Lcs/k;", "", "", "alarmLogId", "chatLogId", "", "kageToken", "LYt/j;", "type", "", "chatLogCreatedAt", "<init>", "(JJLjava/lang/String;LYt/j;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "c", "Ljava/lang/String;", "d", "LYt/j;", "e", "()LYt/j;", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaAlarmLogChatLogMapperEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long alarmLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long chatLogId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String kageToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Yt.j type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int chatLogCreatedAt;

    public ExpiringMediaAlarmLogChatLogMapperEntity(long j, long j2, String str, Yt.j jVar, int i) {
        Intrinsics.j(str, "kageToken");
        Intrinsics.j(jVar, "type");
        this.alarmLogId = j;
        this.chatLogId = j2;
        this.kageToken = str;
        this.type = jVar;
        this.chatLogCreatedAt = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAlarmLogId() {
        return this.alarmLogId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getChatLogCreatedAt() {
        return this.chatLogCreatedAt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getKageToken() {
        return this.kageToken;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Yt.j getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaAlarmLogChatLogMapperEntity)) {
            return false;
        }
        ExpiringMediaAlarmLogChatLogMapperEntity expiringMediaAlarmLogChatLogMapperEntity = (ExpiringMediaAlarmLogChatLogMapperEntity) other;
        return this.alarmLogId == expiringMediaAlarmLogChatLogMapperEntity.alarmLogId && this.chatLogId == expiringMediaAlarmLogChatLogMapperEntity.chatLogId && Intrinsics.e(this.kageToken, expiringMediaAlarmLogChatLogMapperEntity.kageToken) && this.type == expiringMediaAlarmLogChatLogMapperEntity.type && this.chatLogCreatedAt == expiringMediaAlarmLogChatLogMapperEntity.chatLogCreatedAt;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.alarmLogId) * 31) + Long.hashCode(this.chatLogId)) * 31) + this.kageToken.hashCode()) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.chatLogCreatedAt);
    }

    public String toString() {
        return "ExpiringMediaAlarmLogChatLogMapperEntity(alarmLogId=" + this.alarmLogId + ", chatLogId=" + this.chatLogId + ", kageToken=" + this.kageToken + ", type=" + this.type + ", chatLogCreatedAt=" + this.chatLogCreatedAt + ")";
    }
}
