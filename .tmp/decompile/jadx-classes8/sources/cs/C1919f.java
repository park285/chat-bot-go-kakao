package cs;

import kotlin.Metadata;

/* JADX INFO: renamed from: cs.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogSearchEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0016\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcs/f;", "", "", "chatLogId", "", "type", "chatId", "userId", "createdAt", "deletedAt", "", "searchableText", "mentionIds", "<init>", "(JLjava/lang/Integer;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "a", "J", "b", "()J", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "c", "d", "Ljava/lang/Long;", "h", "()Ljava/lang/Long;", "e", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1919f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Integer type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Long userId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Long createdAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Long deletedAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String searchableText;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String mentionIds;

    public C1919f(long j, Integer num, long j2, Long l, Long l2, Long l3, String str, String str2) {
        this.chatLogId = j;
        this.type = num;
        this.chatId = j2;
        this.userId = l;
        this.createdAt = l2;
        this.deletedAt = l3;
        this.searchableText = str;
        this.mentionIds = str2;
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
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getDeletedAt() {
        return this.deletedAt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMentionIds() {
        return this.mentionIds;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSearchableText() {
        return this.searchableText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }
}
