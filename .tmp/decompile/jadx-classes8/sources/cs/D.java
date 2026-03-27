package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RecentSentFileEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b*\b\u0007\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b%\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b!\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b,\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b\u001d\u0010/R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b*\u0010$R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\"\u001a\u0004\b+\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b&\u0010$R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\"\u001a\u0004\b0\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b1\u0010)R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b2\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b3\u0010/¨\u00064"}, d2 = {"Lcs/D;", "", "", "messageId", "id", "chatLogId", "", "type", "chatId", "userId", "", "message", "attachment", "createdAt", "deletedAt", "clientMessageId", "prevId", "referer", "supplement", "v", "<init>", "(JLjava/lang/Long;JLjava/lang/Integer;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "value", "q", "(Ljava/lang/Long;)J", "r", "(Ljava/lang/Long;)I", "p", "(Ljava/lang/Integer;)I", "a", "J", "i", "()J", "b", "Ljava/lang/Long;", "g", "()Ljava/lang/Long;", "c", "d", "Ljava/lang/Integer;", "m", "()Ljava/lang/Integer;", "e", "f", "n", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "j", "k", "l", "o", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long messageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Long id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Integer type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Long userId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String attachment;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Long createdAt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Long deletedAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Long clientMessageId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Long prevId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Integer referer;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final String supplement;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String v;

    public D(long j, Long l, long j2, Integer num, long j3, Long l2, String str, String str2, Long l3, Long l4, Long l5, Long l6, Integer num2, String str3, String str4) {
        this.messageId = j;
        this.id = l;
        this.chatLogId = j2;
        this.type = num;
        this.chatId = j3;
        this.userId = l2;
        this.message = str;
        this.attachment = str2;
        this.createdAt = l3;
        this.deletedAt = l4;
        this.clientMessageId = l5;
        this.prevId = l6;
        this.referer = num2;
        this.supplement = str3;
        this.v = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getClientMessageId() {
        return this.clientMessageId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getDeletedAt() {
        return this.deletedAt;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getPrevId() {
        return this.prevId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getReferer() {
        return this.referer;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSupplement() {
        return this.supplement;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getV() {
        return this.v;
    }

    public final int p(Integer value) {
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    public final long q(Long value) {
        if (value != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final int r(Long value) {
        if (value != null) {
            return (int) value.longValue();
        }
        return 0;
    }

    public /* synthetic */ D(long j, Long l, long j2, Integer num, long j3, Long l2, String str, String str2, Long l3, Long l4, Long l5, Long l6, Integer num2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : l, j2, num, j3, (i & 32) != 0 ? 0L : l2, str, str2, l3, (i & 512) != 0 ? 0L : l4, l5, (i & 2048) != 0 ? 0L : l6, num2, str3, str4);
    }
}
