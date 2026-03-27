package eu;

import kotlin.Metadata;

/* JADX INFO: renamed from: eu.b, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaAlarmItemUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001e"}, d2 = {"Leu/b;", "", "", "totalCount", "mediaCount", "fileCount", "", "mediaTotalSize", "fileTotalSize", "<init>", "(IIIJJ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "getMediaCount", "getFileCount", "d", "J", "()J", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Summary {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int totalCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int mediaCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int fileCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long mediaTotalSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long fileTotalSize;

    public Summary(int i, int i2, int i3, long j, long j2) {
        this.totalCount = i;
        this.mediaCount = i2;
        this.fileCount = i3;
        this.mediaTotalSize = j;
        this.fileTotalSize = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getFileTotalSize() {
        return this.fileTotalSize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMediaTotalSize() {
        return this.mediaTotalSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Summary)) {
            return false;
        }
        Summary summary = (Summary) other;
        return this.totalCount == summary.totalCount && this.mediaCount == summary.mediaCount && this.fileCount == summary.fileCount && this.mediaTotalSize == summary.mediaTotalSize && this.fileTotalSize == summary.fileTotalSize;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.totalCount) * 31) + Integer.hashCode(this.mediaCount)) * 31) + Integer.hashCode(this.fileCount)) * 31) + Long.hashCode(this.mediaTotalSize)) * 31) + Long.hashCode(this.fileTotalSize);
    }

    public String toString() {
        return "Summary(totalCount=" + this.totalCount + ", mediaCount=" + this.mediaCount + ", fileCount=" + this.fileCount + ", mediaTotalSize=" + this.mediaTotalSize + ", fileTotalSize=" + this.fileTotalSize + ")";
    }
}
