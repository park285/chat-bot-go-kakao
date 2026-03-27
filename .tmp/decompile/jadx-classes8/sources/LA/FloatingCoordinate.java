package LA;

import android.graphics.Point;
import android.graphics.PointF;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: LA.g, reason: from toString */
/* JADX INFO: compiled from: FloatingMetrics.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b\u0018\u0010)\"\u0004\b*\u0010+R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010,\u001a\u0004\b'\u0010\u0013\"\u0004\b-\u0010.R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0019\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010\u001d¨\u00061"}, d2 = {"LLA/g;", "", "Landroid/graphics/Point;", "initial", "latest", "Landroid/graphics/PointF;", "scaled", "margin", "Landroid/view/WindowManager$LayoutParams;", "actual", "", "orientation", "screen", "<init>", "(Landroid/graphics/Point;Landroid/graphics/Point;Landroid/graphics/PointF;Landroid/graphics/Point;Landroid/view/WindowManager$LayoutParams;ILandroid/graphics/Point;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/Point;", "b", "()Landroid/graphics/Point;", "setInitial", "(Landroid/graphics/Point;)V", "c", "setLatest", "Landroid/graphics/PointF;", "f", "()Landroid/graphics/PointF;", "setScaled", "(Landroid/graphics/PointF;)V", "d", "setMargin", "e", "Landroid/view/WindowManager$LayoutParams;", "()Landroid/view/WindowManager$LayoutParams;", "h", "(Landroid/view/WindowManager$LayoutParams;)V", "I", "i", "(I)V", "g", "setScreen", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FloatingCoordinate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public Point initial;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Point latest;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public PointF scaled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Point margin;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public WindowManager.LayoutParams actual;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int orientation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public Point screen;

    public FloatingCoordinate(Point point, Point point2, PointF pointF, Point point3, WindowManager.LayoutParams layoutParams, int i, Point point4) {
        Intrinsics.j(point, "initial");
        Intrinsics.j(point2, "latest");
        Intrinsics.j(pointF, "scaled");
        Intrinsics.j(point3, "margin");
        Intrinsics.j(layoutParams, "actual");
        Intrinsics.j(point4, "screen");
        this.initial = point;
        this.latest = point2;
        this.scaled = pointF;
        this.margin = point3;
        this.actual = layoutParams;
        this.orientation = i;
        this.screen = point4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final WindowManager.LayoutParams getActual() {
        return this.actual;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Point getInitial() {
        return this.initial;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Point getLatest() {
        return this.latest;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Point getMargin() {
        return this.margin;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getOrientation() {
        return this.orientation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatingCoordinate)) {
            return false;
        }
        FloatingCoordinate floatingCoordinate = (FloatingCoordinate) other;
        return Intrinsics.e(this.initial, floatingCoordinate.initial) && Intrinsics.e(this.latest, floatingCoordinate.latest) && Intrinsics.e(this.scaled, floatingCoordinate.scaled) && Intrinsics.e(this.margin, floatingCoordinate.margin) && Intrinsics.e(this.actual, floatingCoordinate.actual) && this.orientation == floatingCoordinate.orientation && Intrinsics.e(this.screen, floatingCoordinate.screen);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PointF getScaled() {
        return this.scaled;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Point getScreen() {
        return this.screen;
    }

    public final void h(WindowManager.LayoutParams layoutParams) {
        Intrinsics.j(layoutParams, "<set-?>");
        this.actual = layoutParams;
    }

    public int hashCode() {
        return (((((((((((this.initial.hashCode() * 31) + this.latest.hashCode()) * 31) + this.scaled.hashCode()) * 31) + this.margin.hashCode()) * 31) + this.actual.hashCode()) * 31) + Integer.hashCode(this.orientation)) * 31) + this.screen.hashCode();
    }

    public final void i(int i) {
        this.orientation = i;
    }

    public String toString() {
        return "FloatingCoordinate(initial=" + this.initial + ", latest=" + this.latest + ", scaled=" + this.scaled + ", margin=" + this.margin + ", actual=" + this.actual + ", orientation=" + this.orientation + ", screen=" + this.screen + ")";
    }
}
