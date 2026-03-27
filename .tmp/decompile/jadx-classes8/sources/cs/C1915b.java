package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogBookmarkEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcs/b;", "", "", "bookmarkId", "chatId", "chatLogId", "LOp/c;", "chatMessageType", "", "bookmarkMemo", "<init>", "(JJJLOp/c;Ljava/lang/String;)V", "a", "J", "()J", "b", "c", "d", "LOp/c;", "e", "()LOp/c;", "Ljava/lang/String;", "()Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1915b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long bookmarkId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Op.c chatMessageType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String bookmarkMemo;

    public C1915b(long j, long j2, long j3, Op.c cVar, String str) {
        Intrinsics.j(cVar, "chatMessageType");
        this.bookmarkId = j;
        this.chatId = j2;
        this.chatLogId = j3;
        this.chatMessageType = cVar;
        this.bookmarkMemo = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBookmarkId() {
        return this.bookmarkId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBookmarkMemo() {
        return this.bookmarkMemo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Op.c getChatMessageType() {
        return this.chatMessageType;
    }

    public /* synthetic */ C1915b(long j, long j2, long j3, Op.c cVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, j2, j3, cVar, (i & 16) != 0 ? null : str);
    }
}
