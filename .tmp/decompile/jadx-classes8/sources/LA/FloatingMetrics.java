package LA;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: LA.h, reason: from toString */
/* JADX INFO: compiled from: FloatingMetrics.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001f¨\u0006$"}, d2 = {"LLA/h;", "", "LLA/g;", "coordinate", "", "isDraggable", "isMoved", "isVisible", "<init>", "(LLA/g;ZZZ)V", "a", "(LLA/g;ZZZ)LLA/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "LLA/g;", "c", "()LLA/g;", "setCoordinate", "(LLA/g;)V", "b", "Z", "d", "()Z", "setDraggable", "(Z)V", "e", "g", "f", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FloatingMetrics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public FloatingCoordinate coordinate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isDraggable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public boolean isMoved;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public boolean isVisible;

    public FloatingMetrics(FloatingCoordinate floatingCoordinate, boolean z, boolean z2, boolean z3) {
        Intrinsics.j(floatingCoordinate, "coordinate");
        this.coordinate = floatingCoordinate;
        this.isDraggable = z;
        this.isMoved = z2;
        this.isVisible = z3;
    }

    public static /* synthetic */ FloatingMetrics b(FloatingMetrics floatingMetrics, FloatingCoordinate floatingCoordinate, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            floatingCoordinate = floatingMetrics.coordinate;
        }
        if ((i & 2) != 0) {
            z = floatingMetrics.isDraggable;
        }
        if ((i & 4) != 0) {
            z2 = floatingMetrics.isMoved;
        }
        if ((i & 8) != 0) {
            z3 = floatingMetrics.isVisible;
        }
        return floatingMetrics.a(floatingCoordinate, z, z2, z3);
    }

    public final FloatingMetrics a(FloatingCoordinate coordinate, boolean isDraggable, boolean isMoved, boolean isVisible) {
        Intrinsics.j(coordinate, "coordinate");
        return new FloatingMetrics(coordinate, isDraggable, isMoved, isVisible);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FloatingCoordinate getCoordinate() {
        return this.coordinate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsDraggable() {
        return this.isDraggable;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsMoved() {
        return this.isMoved;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatingMetrics)) {
            return false;
        }
        FloatingMetrics floatingMetrics = (FloatingMetrics) other;
        return Intrinsics.e(this.coordinate, floatingMetrics.coordinate) && this.isDraggable == floatingMetrics.isDraggable && this.isMoved == floatingMetrics.isMoved && this.isVisible == floatingMetrics.isVisible;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public final void g(boolean z) {
        this.isMoved = z;
    }

    public final void h(boolean z) {
        this.isVisible = z;
    }

    public int hashCode() {
        return (((((this.coordinate.hashCode() * 31) + Boolean.hashCode(this.isDraggable)) * 31) + Boolean.hashCode(this.isMoved)) * 31) + Boolean.hashCode(this.isVisible);
    }

    public String toString() {
        return "FloatingMetrics(coordinate=" + this.coordinate + ", isDraggable=" + this.isDraggable + ", isMoved=" + this.isMoved + ", isVisible=" + this.isVisible + ")";
    }
}
