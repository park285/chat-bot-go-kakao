package LA;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.GestureDetectorCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatingMetricsDragHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 D2\u00020\u0001:\u0003E\u000f\rB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u001eJ1\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J9\u0010'\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010=\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00106\u001a\u0004\b=\u0010>\"\u0004\b?\u0010\u0013R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006F"}, d2 = {"LLA/o;", "LLA/u;", "Landroid/content/Context;", "context", "LLA/q;", "floatingMetricsOwner", "LLA/o$c;", "floatingMetricsDragEventListener", "<init>", "(Landroid/content/Context;LLA/q;LLA/o$c;)V", "Landroid/view/MotionEvent;", "ev", "", "c", "(Landroid/view/MotionEvent;)Z", "b", "isUserAction", "", "g", "(Z)V", "", "x", "y", "Landroid/view/WindowManager$LayoutParams;", "actual", "m", "(IILandroid/view/WindowManager$LayoutParams;)V", "diffX", "diffY", "k", "(II)V", "movedX", "movedY", "l", "toX", "toY", "Landroid/graphics/Point;", "f", "(IILandroid/view/WindowManager$LayoutParams;Z)Landroid/graphics/Point;", "o", "(Landroid/view/WindowManager$LayoutParams;IIII)V", "curXPos", "curYPos", "layoutParams", "LLA/o$b;", "i", "(IILandroid/view/WindowManager$LayoutParams;)LLA/o$b;", "C", "Landroid/content/Context;", "D", "LLA/q;", "E", "LLA/o$c;", "F", "Z", "isInMultiTouchMode", "Landroidx/core/view/GestureDetectorCompat;", "G", "Landroidx/core/view/GestureDetectorCompat;", "gestureDetector", "H", "isIgnorableFloatingArea", "()Z", "n", "LLA/h;", "j", "()LLA/h;", "metrics", "I", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class o implements u {
    public static final int J = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final q floatingMetricsOwner;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final c floatingMetricsDragEventListener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean isInMultiTouchMode;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final GestureDetectorCompat gestureDetector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isIgnorableFloatingArea;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: FloatingMetricsDragHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"LLA/o$b;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "TOP", "RIGHT", "BOTTOM", "NONE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b LEFT = new b("LEFT", 0);
        public static final b TOP = new b("TOP", 1);
        public static final b RIGHT = new b("RIGHT", 2);
        public static final b BOTTOM = new b("BOTTOM", 3);
        public static final b NONE = new b("NONE", 4);

        private static final /* synthetic */ b[] $values() {
            return new b[]{LEFT, TOP, RIGHT, BOTTOM, NONE};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: FloatingMetricsDragHelper.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"LLA/o$c;", "", "Landroid/view/MotionEvent;", "ev", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)V", "LLA/o$b;", "duration", "", "i", "(LLA/o$b;)Z", "", "x", "y", "dragging", "d", "(IIZ)V", "e", "(II)V", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {
        void b(int x, int y);

        void d(int x, int y, boolean dragging);

        void e(int x, int y);

        boolean i(b duration);

        void onSingleTapUp(MotionEvent ev);
    }

    /* JADX INFO: compiled from: FloatingMetricsDragHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LA/o$d", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends GestureDetector.SimpleOnGestureListener {
        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            Intrinsics.j(e, "e");
            if (o.this.j().getIsMoved()) {
                return false;
            }
            o.this.floatingMetricsDragEventListener.onSingleTapUp(e);
            return true;
        }
    }

    public o(Context context, q qVar, c cVar) {
        Intrinsics.j(context, "context");
        Intrinsics.j(qVar, "floatingMetricsOwner");
        Intrinsics.j(cVar, "floatingMetricsDragEventListener");
        this.context = context;
        this.floatingMetricsOwner = qVar;
        this.floatingMetricsDragEventListener = cVar;
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, new d());
        gestureDetectorCompat.b(true);
        this.gestureDetector = gestureDetectorCompat;
    }

    public static /* synthetic */ void h(o oVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustFloatingArea");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        oVar.g(z);
    }

    public static final void p(WindowManager.LayoutParams layoutParams, int i, int i2, int i3, int i4, o oVar, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "animation");
        if (layoutParams == null) {
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (i + (i2 * ((Float) animatedValue).floatValue()));
        float f = i3;
        float f2 = i4;
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        oVar.m(iFloatValue, (int) (f + (f2 * ((Float) animatedValue2).floatValue())), layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    @Override // LA.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: LA.o.b(android.view.MotionEvent):boolean");
    }

    @Override // LA.u
    public boolean c(MotionEvent ev) {
        Intrinsics.j(ev, "ev");
        return false;
    }

    public final Point f(int toX, int toY, WindowManager.LayoutParams actual, boolean isUserAction) {
        b bVarI;
        if (this.isIgnorableFloatingArea) {
            return new Point(toX, toY);
        }
        if (isUserAction && (bVarI = i(toX, toY, actual)) != b.NONE && this.floatingMetricsDragEventListener.i(bVarI)) {
            return null;
        }
        Point latest = j().getCoordinate().getLatest();
        int i = actual.x;
        int i2 = actual.y;
        int i3 = toX - i;
        int i4 = toY - i2;
        if (!isUserAction) {
            return new Point(i, i2);
        }
        if (i3 == 0 && i4 == 0) {
            if (isUserAction) {
                latest.set(toX, toY);
            }
            return new Point(toX, toY);
        }
        o(actual, i, i2, i3, i4);
        if (isUserAction) {
            latest.set(actual.x + i3, actual.y + i4);
        }
        return new Point(actual.x + i3, actual.y + i4);
    }

    @JvmOverloads
    public final void g(boolean isUserAction) {
        FloatingCoordinate coordinate = j().getCoordinate();
        f(coordinate.getLatest().x, coordinate.getLatest().y, coordinate.getActual(), isUserAction);
    }

    public final b i(int curXPos, int curYPos, WindowManager.LayoutParams layoutParams) {
        if (curXPos < 0 && Math.abs(curXPos) > layoutParams.width / 2) {
            return b.LEFT;
        }
        int i = curXPos + (layoutParams.width / 2);
        r50.i iVar = r50.i.a;
        return i > iVar.k(this.context) ? b.RIGHT : (curYPos >= 0 || Math.abs(curYPos) <= layoutParams.height / 2) ? curYPos + (layoutParams.height / 2) > iVar.i(this.context) ? b.BOTTOM : b.NONE : b.TOP;
    }

    public final FloatingMetrics j() {
        return this.floatingMetricsOwner.h();
    }

    public final void k(int diffX, int diffY) {
        l(j().getCoordinate().getMargin().x + diffX, j().getCoordinate().getMargin().y + diffY);
    }

    public final void l(int movedX, int movedY) {
        Point pointF = f(movedX, movedY, j().getCoordinate().getActual(), true);
        if (pointF != null) {
            this.floatingMetricsDragEventListener.e(pointF.x, pointF.y);
            this.floatingMetricsDragEventListener.d(pointF.x, pointF.y, false);
        }
    }

    public final void m(int x, int y, WindowManager.LayoutParams actual) {
        if (x == actual.x && y == actual.y) {
            return;
        }
        actual.x = x;
        actual.y = y;
        this.floatingMetricsDragEventListener.b(x, y);
        this.floatingMetricsOwner.g();
    }

    public final void n(boolean z) {
        this.isIgnorableFloatingArea = z;
    }

    public final void o(final WindowManager.LayoutParams actual, final int x, final int y, final int diffX, final int diffY) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: LA.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                o.p(actual, x, diffX, y, diffY, this, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
