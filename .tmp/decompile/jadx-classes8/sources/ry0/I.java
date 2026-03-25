package ry0;

import S2.K;
import S2.i0;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommerceWebViewNestedScrollingHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u00012B2\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010 \u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u001aJ\u001f\u0010-\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\"2\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\t2\u0006\u00104\u001a\u00020\rH\u0016¢\u0006\u0004\b7\u0010(J\u0015\u00108\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R2\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\u0011\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010H¨\u0006W"}, d2 = {"LAp/I;", "LS2/I;", "Landroid/webkit/WebView;", "webView", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "Lkotlin/ParameterName;", "name", "event", "", "touchEvent", "<init>", "(Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;)V", "", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "", "offsetInWindow", "type", "dispatchNestedScroll", "(IIII[II)Z", "d", "(IIII[I)Z", "h", "()Z", "dx", "dy", "consumed", "dispatchNestedPreScroll", "(II[I[II)Z", "c", "(II[I[I)Z", "", "stopNestedScroll", "(I)V", "l", "()V", "g", "(I)Z", "f", "", "velocityX", "velocityY", "b", "(FF)Z", "enabled", "j", "(Z)V", "a", "(FFZ)Z", "axes", "startNestedScroll", "(II)Z", "k", "i", "(Landroid/view/MotionEvent;)Z", "e", "C", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "D", "Lkotlin/jvm/functions/Function1;", "getTouchEvent", "()Lkotlin/jvm/functions/Function1;", "LS2/K;", "E", "LS2/K;", "childHelper", "F", "I", "touchSlop", "G", "[I", "scrollConsumed", "H", "scrollOffset", "Landroid/graphics/PointF;", "Landroid/graphics/PointF;", "lastTouch", "LAp/I$a;", "J", "LAp/I$a;", "touchStatus", "K", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I implements S2.I {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final WebView webView;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Function1<MotionEvent, Boolean> touchEvent;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final K childHelper;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final int touchSlop;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final int[] scrollConsumed;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final int[] scrollOffset;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public PointF lastTouch;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public a touchStatus;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public int dyUnconsumed;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CommerceWebViewNestedScrollingHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LAp/I$a;", "", "<init>", "(Ljava/lang/String;I)V", "CHECKING", "VERTICAL_DRAGGING", "HORIZONTAL_DRAGGING", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a CHECKING = new a("CHECKING", 0);
        public static final a VERTICAL_DRAGGING = new a("VERTICAL_DRAGGING", 1);
        public static final a HORIZONTAL_DRAGGING = new a("HORIZONTAL_DRAGGING", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{CHECKING, VERTICAL_DRAGGING, HORIZONTAL_DRAGGING};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: CommerceWebViewNestedScrollingHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.CHECKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.HORIZONTAL_DRAGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.VERTICAL_DRAGGING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public I(WebView webView, Function1<? super MotionEvent, Boolean> function1) {
        Intrinsics.j(webView, "webView");
        Intrinsics.j(function1, "touchEvent");
        this.webView = webView;
        this.touchEvent = function1;
        this.childHelper = new K(webView);
        this.touchSlop = ViewConfiguration.get(webView.getContext()).getScaledTouchSlop();
        this.scrollConsumed = new int[2];
        this.scrollOffset = new int[2];
        this.lastTouch = new PointF();
        this.touchStatus = a.CHECKING;
    }

    public boolean a(float velocityX, float velocityY, boolean consumed) {
        return this.childHelper.a(velocityX, velocityY, consumed);
    }

    public boolean b(float velocityX, float velocityY) {
        return this.childHelper.b(velocityX, velocityY);
    }

    public boolean c(int dx, int dy, int[] consumed, int[] offsetInWindow) {
        return this.childHelper.c(dx, dy, consumed, offsetInWindow);
    }

    public boolean d(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow) {
        return this.childHelper.f(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow);
    }

    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offsetInWindow, int type) {
        return this.childHelper.d(dx, dy, consumed, offsetInWindow, type);
    }

    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow, int type) {
        return this.childHelper.g(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow, type);
    }

    public final void e() {
        i0.V0(this.webView, 0);
        this.touchStatus = a.CHECKING;
    }

    public boolean f() {
        return this.childHelper.k();
    }

    public boolean g(int type) {
        return this.childHelper.l(type);
    }

    public boolean h() {
        return this.childHelper.m();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean i(MotionEvent event) throws NoWhenBranchMatchedException {
        Intrinsics.j(event, "event");
        MotionEvent motionEventObtain = MotionEvent.obtain(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.lastTouch.x = event.getX();
            this.lastTouch.y = event.getY();
            this.touchStatus = a.CHECKING;
        } else if (actionMasked == 1) {
            e();
        } else if (actionMasked == 2) {
            float x = motionEventObtain.getX();
            float y = motionEventObtain.getY();
            PointF pointF = this.lastTouch;
            float f = pointF.x - x;
            float f2 = pointF.y - y;
            int i = b.a[this.touchStatus.ordinal()];
            if (i == 1) {
                if (Math.abs(f) > this.touchSlop || Math.abs(f2) > this.touchSlop) {
                    double dAbs = Math.abs(Math.toDegrees(Math.atan2(-f2, -f)));
                    this.touchStatus = (45.0d > dAbs || dAbs > 135.0d) ? a.HORIZONTAL_DRAGGING : a.VERTICAL_DRAGGING;
                }
                a aVar = this.touchStatus;
                if (aVar != a.CHECKING) {
                    PointF pointF2 = this.lastTouch;
                    pointF2.x = x;
                    pointF2.y = y;
                    if (aVar == a.VERTICAL_DRAGGING) {
                        i0.S0(this.webView, 2, 0);
                        ViewParent parent = this.webView.getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            } else if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int iRound = Math.round(f2);
                this.dyUnconsumed = iRound;
                PointF pointF3 = this.lastTouch;
                pointF3.x = x;
                pointF3.y = y;
                if (i0.i(this.webView, 0, iRound, this.scrollConsumed, this.scrollOffset, 0)) {
                    this.dyUnconsumed -= this.scrollConsumed[1];
                    PointF pointF4 = this.lastTouch;
                    float f3 = pointF4.y;
                    int i2 = this.scrollOffset[1];
                    pointF4.y = f3 - i2;
                    motionEventObtain.offsetLocation(0.0f, -i2);
                }
                if (this.dyUnconsumed + this.webView.getScrollY() > 0) {
                    this.dyUnconsumed = 0;
                }
                if (i0.k(this.webView, 0, 0, 0, this.dyUnconsumed, this.scrollOffset, 0)) {
                    int[] iArr = this.scrollOffset;
                    if (iArr[0] != 0 || iArr[1] != 0) {
                        int i3 = iArr[1];
                        this.lastTouch.y -= i3;
                        motionEventObtain.offsetLocation(0.0f, -i3);
                    }
                }
            } else if (Math.abs(f) > this.touchSlop || Math.abs(f2) > this.touchSlop) {
                double dAbs2 = Math.abs(Math.toDegrees(Math.atan2(-f2, -f)));
                PointF pointF5 = this.lastTouch;
                pointF5.x = x;
                pointF5.y = y;
                if (45.0d <= dAbs2 && dAbs2 <= 135.0d) {
                    this.touchStatus = a.VERTICAL_DRAGGING;
                    i0.S0(this.webView, 2, 0);
                    ViewParent parent2 = this.webView.getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        } else if (actionMasked == 3) {
            e();
        } else if (actionMasked == 6 && motionEventObtain.getPointerCount() > 1 && motionEventObtain.getActionIndex() == 0) {
            this.lastTouch.x = motionEventObtain.getX(1);
            this.lastTouch.y = motionEventObtain.getY(1);
        }
        Function1<MotionEvent, Boolean> function1 = this.touchEvent;
        Intrinsics.g(motionEventObtain);
        boolean zBooleanValue = ((Boolean) function1.invoke(motionEventObtain)).booleanValue();
        motionEventObtain.recycle();
        return zBooleanValue;
    }

    public void j(boolean enabled) {
        this.childHelper.n(enabled);
    }

    public boolean k(int axes) {
        return this.childHelper.p(axes);
    }

    public void l() {
        this.childHelper.r();
    }

    public boolean startNestedScroll(int axes, int type) {
        return this.childHelper.q(axes, type);
    }

    public void stopNestedScroll(int type) {
        this.childHelper.s(type);
    }
}
