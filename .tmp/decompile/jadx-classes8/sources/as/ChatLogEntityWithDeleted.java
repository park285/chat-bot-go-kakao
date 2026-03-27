package as;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: as.n, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u001d\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u001e\u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u000f¨\u0006%"}, d2 = {"Las/n;", "", "", "chatLogId", "", "type", "chatId", "userId", "deletedAt", "prevId", "", "v", "<init>", "(JLjava/lang/Integer;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "c", "d", "Ljava/lang/Long;", "getUserId", "()Ljava/lang/Long;", "f", "g", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatLogEntityWithDeleted {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Long userId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Long deletedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Long prevId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String v;

    public ChatLogEntityWithDeleted(long j, Integer num, long j2, Long l, Long l2, Long l3, String str) {
        this.chatLogId = j;
        this.type = num;
        this.chatId = j2;
        this.userId = l;
        this.deletedAt = l2;
        this.prevId = l3;
        this.v = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getDeletedAt() {
        return this.deletedAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getPrevId() {
        return this.prevId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLogEntityWithDeleted)) {
            return false;
        }
        ChatLogEntityWithDeleted chatLogEntityWithDeleted = (ChatLogEntityWithDeleted) other;
        return this.chatLogId == chatLogEntityWithDeleted.chatLogId && Intrinsics.e(this.type, chatLogEntityWithDeleted.type) && this.chatId == chatLogEntityWithDeleted.chatId && Intrinsics.e(this.userId, chatLogEntityWithDeleted.userId) && Intrinsics.e(this.deletedAt, chatLogEntityWithDeleted.deletedAt) && Intrinsics.e(this.prevId, chatLogEntityWithDeleted.prevId) && Intrinsics.e(this.v, chatLogEntityWithDeleted.v);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getV() {
        return this.v;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.chatLogId) * 31;
        Integer num = this.type;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Long.hashCode(this.chatId)) * 31;
        Long l = this.userId;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.deletedAt;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.prevId;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.v;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ChatLogEntityWithDeleted(chatLogId=" + this.chatLogId + ", type=" + this.type + ", chatId=" + this.chatId + ", userId=" + this.userId + ", deletedAt=" + this.deletedAt + ", prevId=" + this.prevId + ", v=" + this.v + ")";
    }
}
