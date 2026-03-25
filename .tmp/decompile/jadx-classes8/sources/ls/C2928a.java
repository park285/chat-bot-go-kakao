package ls;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ls.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChangeMetaPushDto.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Lls/a;", "", "", "chatId", "linkId", "Lls/v;", "chatSharedMeta", "<init>", "(JJLls/v;)V", "a", "J", "()J", "b", "c", "Lls/v;", "()Lls/v;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2928a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long linkId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final v chatSharedMeta;

    public C2928a(long j, long j2, v vVar) {
        Intrinsics.j(vVar, "chatSharedMeta");
        this.chatId = j;
        this.linkId = j2;
        this.chatSharedMeta = vVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final v getChatSharedMeta() {
        return this.chatSharedMeta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }
}
