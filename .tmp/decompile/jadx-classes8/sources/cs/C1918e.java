package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogMetaEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001c\u0010\u0011R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcs/e;", "", "", "chatId", "logId", "", "type", "linkId", "", "content", "extra", "revision", "extraRevision", "<init>", "(JJIJLjava/lang/String;Ljava/lang/String;JJ)V", "a", "J", "()J", "b", "f", "c", "I", "h", "()I", "d", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1918e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long logId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long linkId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String content;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String extra;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long revision;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final long extraRevision;

    public C1918e(long j, long j2, int i, long j3, String str, String str2, long j4, long j5) {
        Intrinsics.j(str, "content");
        this.chatId = j;
        this.logId = j2;
        this.type = i;
        this.linkId = j3;
        this.content = str;
        this.extra = str2;
        this.revision = j4;
        this.extraRevision = j5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getExtraRevision() {
        return this.extraRevision;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getLogId() {
        return this.logId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getType() {
        return this.type;
    }
}
