package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.k, reason: from toString */
/* JADX INFO: compiled from: MoimMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\f¨\u0006\u001b"}, d2 = {"Lcq/k;", "", "", "type", "", "updateRevision", "badgeRevision", "", "content", "<init>", "(IJJLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "J", "d", "()J", "Ljava/lang/String;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MoimMeta {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long updateRevision;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long badgeRevision;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String content;

    public MoimMeta(int i, long j, long j2, String str) {
        Intrinsics.j(str, "content");
        this.type = i;
        this.updateRevision = j;
        this.badgeRevision = j2;
        this.content = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBadgeRevision() {
        return this.badgeRevision;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getUpdateRevision() {
        return this.updateRevision;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoimMeta)) {
            return false;
        }
        MoimMeta moimMeta = (MoimMeta) other;
        return this.type == moimMeta.type && this.updateRevision == moimMeta.updateRevision && this.badgeRevision == moimMeta.badgeRevision && Intrinsics.e(this.content, moimMeta.content);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.type) * 31) + Long.hashCode(this.updateRevision)) * 31) + Long.hashCode(this.badgeRevision)) * 31) + this.content.hashCode();
    }

    public String toString() {
        return "MoimMeta(type=" + this.type + ", updateRevision=" + this.updateRevision + ", badgeRevision=" + this.badgeRevision + ", content=" + this.content + ")";
    }
}
