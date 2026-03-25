package Bq;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Bq.a, reason: from toString */
/* JADX INFO: compiled from: MediaBucket.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LBq/a;", "", "", "name", "", "id", "count", "<init>", "(Ljava/lang/String;JJ)V", "other", "", "a", "(LBq/a;)I", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "d", "D", "J", "c", "()J", "E", "b", "e", "(J)V", "F", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MediaBucket implements Comparable<MediaBucket> {
    public static final int G = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public long count;

    public MediaBucket(String str, long j, long j2) {
        Intrinsics.j(str, "name");
        this.name = str;
        this.id = j;
        this.count = j2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MediaBucket other) {
        Intrinsics.j(other, "other");
        if (!Intrinsics.e(this.name, other.name)) {
            return this.name.compareTo(other.name);
        }
        long j = this.id;
        long j2 = other.id;
        if (j > j2) {
            return -1;
        }
        return j < j2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final void e(long j) {
        this.count = j;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaBucket)) {
            return false;
        }
        MediaBucket mediaBucket = (MediaBucket) other;
        return Intrinsics.e(this.name, mediaBucket.name) && this.id == mediaBucket.id && this.count == mediaBucket.count;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Long.hashCode(this.id)) * 31) + Long.hashCode(this.count);
    }

    public String toString() {
        return "MediaBucket(name=" + this.name + ", id=" + this.id + ", count=" + this.count + ")";
    }

    public /* synthetic */ MediaBucket(String str, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? 0L : j2);
    }
}
