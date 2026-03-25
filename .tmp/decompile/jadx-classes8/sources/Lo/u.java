package Lo;

import kotlin.Metadata;

/* JADX INFO: compiled from: BotCommandLogEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\f\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"LLo/u;", "", "", "id", "", "message", "attachment", "bookmarkAt", "", "encType", "<init>", "(JLjava/lang/String;Ljava/lang/String;JI)V", "a", "J", "d", "()J", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", "I", "()I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String attachment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long bookmarkAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int encType;

    public u(long j, String str, String str2, long j2, int i) {
        this.id = j;
        this.message = str;
        this.attachment = str2;
        this.bookmarkAt = j2;
        this.encType = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBookmarkAt() {
        return this.bookmarkAt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getEncType() {
        return this.encType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMessage() {
        return this.message;
    }
}
