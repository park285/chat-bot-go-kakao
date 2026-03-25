package cs;

import kotlin.Metadata;

/* JADX INFO: renamed from: cs.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatSendingLogEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u0014\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b%\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b&\u0010$R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)¨\u0006*"}, d2 = {"Lcs/h;", "", "", "id", "", "type", "chatId", "threadId", "scope", "", "message", "attachment", "createdAt", "clientMessageId", "supplement", "v", "", "isSilence", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;JLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)V", "a", "Ljava/lang/Long;", "e", "()Ljava/lang/Long;", "b", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "c", "J", "()J", "d", "i", "g", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "h", "k", "l", "Z", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1921h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Integer type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Long threadId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Integer scope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String attachment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Long createdAt;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Long clientMessageId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String supplement;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String v;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean isSilence;

    public C1921h(Long l, Integer num, long j, Long l2, Integer num2, String str, String str2, Long l3, Long l4, String str3, String str4, boolean z) {
        this.id = l;
        this.type = num;
        this.chatId = j;
        this.threadId = l2;
        this.scope = num2;
        this.message = str;
        this.attachment = str2;
        this.createdAt = l3;
        this.clientMessageId = l4;
        this.supplement = str3;
        this.v = str4;
        this.isSilence = z;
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
    public final Long getClientMessageId() {
        return this.clientMessageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSupplement() {
        return this.supplement;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getThreadId() {
        return this.threadId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getV() {
        return this.v;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsSilence() {
        return this.isSilence;
    }
}
