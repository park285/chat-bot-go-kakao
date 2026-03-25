package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.e, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0016\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b \u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\u001e\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"¨\u0006#"}, d2 = {"Lcq/e;", "", "", "type", "", "revision", "authorId", "", "content", "updatedAt", "", "neverShowAgain", "iconMode", "<init>", "(IJJLjava/lang/String;ILjava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "J", "e", "()J", "c", "d", "Ljava/lang/String;", "g", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatMeta {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long revision;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String content;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int updatedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Boolean neverShowAgain;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean iconMode;

    public ChatMeta(int i, long j, long j2, String str, int i2, Boolean bool, Boolean bool2) {
        Intrinsics.j(str, "content");
        this.type = i;
        this.revision = j;
        this.authorId = j2;
        this.content = str;
        this.updatedAt = i2;
        this.neverShowAgain = bool;
        this.iconMode = bool2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getIconMode() {
        return this.iconMode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getNeverShowAgain() {
        return this.neverShowAgain;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMeta)) {
            return false;
        }
        ChatMeta chatMeta = (ChatMeta) other;
        return this.type == chatMeta.type && this.revision == chatMeta.revision && this.authorId == chatMeta.authorId && Intrinsics.e(this.content, chatMeta.content) && this.updatedAt == chatMeta.updatedAt && Intrinsics.e(this.neverShowAgain, chatMeta.neverShowAgain) && Intrinsics.e(this.iconMode, chatMeta.iconMode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.type) * 31) + Long.hashCode(this.revision)) * 31) + Long.hashCode(this.authorId)) * 31) + this.content.hashCode()) * 31) + Integer.hashCode(this.updatedAt)) * 31;
        Boolean bool = this.neverShowAgain;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.iconMode;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "ChatMeta(type=" + this.type + ", revision=" + this.revision + ", authorId=" + this.authorId + ", content=" + this.content + ", updatedAt=" + this.updatedAt + ", neverShowAgain=" + this.neverShowAgain + ", iconMode=" + this.iconMode + ")";
    }
}
