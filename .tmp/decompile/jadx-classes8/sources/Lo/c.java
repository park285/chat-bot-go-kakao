package Lo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AiChatBotCommandEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u000f\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001e"}, d2 = {"LLo/c;", "", "", "id", "text", "Lzg/b;", "type", "", "channelId", "", "order", "lastUsedAt", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzg/b;JIJLjava/lang/String;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "f", "Lzg/b;", "g", "()Lzg/b;", "d", "J", "()J", "e", "I", "()I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final zg.b type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long channelId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int order;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long lastUsedAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String description;

    public c(String str, String str2, zg.b bVar, long j, int i, long j2, String str3) {
        Intrinsics.j(str, "id");
        Intrinsics.j(str2, "text");
        Intrinsics.j(bVar, "type");
        Intrinsics.j(str3, "description");
        this.id = str;
        this.text = str2;
        this.type = bVar;
        this.channelId = j;
        this.order = i;
        this.lastUsedAt = j2;
        this.description = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLastUsedAt() {
        return this.lastUsedAt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final zg.b getType() {
        return this.type;
    }
}
