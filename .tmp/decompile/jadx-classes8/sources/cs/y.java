package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenChatBotCommandEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcs/y;", "", "", "id", "", "botId", "chatId", "linkId", "name", "description", "revision", "updatedAt", "<init>", "(Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;JJ)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "J", "()J", "c", "e", "f", "g", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long botId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long linkId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long revision;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final long updatedAt;

    public y(String str, long j, long j2, long j3, String str2, String str3, long j4, long j5) {
        Intrinsics.j(str, "id");
        Intrinsics.j(str2, "name");
        this.id = str;
        this.botId = j;
        this.chatId = j2;
        this.linkId = j3;
        this.name = str2;
        this.description = str3;
        this.revision = j4;
        this.updatedAt = j5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBotId() {
        return this.botId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }
}
