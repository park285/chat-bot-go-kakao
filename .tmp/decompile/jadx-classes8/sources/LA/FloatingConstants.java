package LA;

import kotlin.Metadata;

/* JADX INFO: renamed from: LA.f, reason: from toString */
/* JADX INFO: compiled from: FloatingMetrics.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"LLA/f;", "", "", "floatingSize", "intersectionSize", "intersectionGapSize", "edgeMarginSize", "shadowMarginSize", "<init>", "(IIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "d", "c", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FloatingConstants {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int floatingSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int intersectionSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int intersectionGapSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int edgeMarginSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int shadowMarginSize;

    public FloatingConstants(int i, int i2, int i3, int i4, int i5) {
        this.floatingSize = i;
        this.intersectionSize = i2;
        this.intersectionGapSize = i3;
        this.edgeMarginSize = i4;
        this.shadowMarginSize = i5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getEdgeMarginSize() {
        return this.edgeMarginSize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getFloatingSize() {
        return this.floatingSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIntersectionGapSize() {
        return this.intersectionGapSize;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getIntersectionSize() {
        return this.intersectionSize;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getShadowMarginSize() {
        return this.shadowMarginSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatingConstants)) {
            return false;
        }
        FloatingConstants floatingConstants = (FloatingConstants) other;
        return this.floatingSize == floatingConstants.floatingSize && this.intersectionSize == floatingConstants.intersectionSize && this.intersectionGapSize == floatingConstants.intersectionGapSize && this.edgeMarginSize == floatingConstants.edgeMarginSize && this.shadowMarginSize == floatingConstants.shadowMarginSize;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.floatingSize) * 31) + Integer.hashCode(this.intersectionSize)) * 31) + Integer.hashCode(this.intersectionGapSize)) * 31) + Integer.hashCode(this.edgeMarginSize)) * 31) + Integer.hashCode(this.shadowMarginSize);
    }

    public String toString() {
        return "FloatingConstants(floatingSize=" + this.floatingSize + ", intersectionSize=" + this.intersectionSize + ", intersectionGapSize=" + this.intersectionGapSize + ", edgeMarginSize=" + this.edgeMarginSize + ", shadowMarginSize=" + this.shadowMarginSize + ")";
    }
}
