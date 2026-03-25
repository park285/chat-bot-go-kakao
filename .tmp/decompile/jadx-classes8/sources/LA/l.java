package LA;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import es.C2483y3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatingMetricsCloseLayer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\bJ/\u0010$\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0016\u0010-\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010/R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010/R\u0016\u00104\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00103R$\u0010<\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u0010=¨\u0006?"}, d2 = {"LLA/l;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "m", "()V", "d", "", "x", "y", "LLA/q;", "metricsOwner", "b", "(IILLA/q;)V", "c", "g", "h", "l", "Landroid/view/WindowManager$LayoutParams;", "a", "()Landroid/view/WindowManager$LayoutParams;", "layoutParams", "j", "(Landroid/view/WindowManager$LayoutParams;)V", "", "selected", "k", "(Z)V", "n", "left", "top", "right", "bottom", "e", "(IIII)Z", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;", "windowManager", "Les/y3;", "Les/y3;", "binding", "Landroid/view/WindowManager$LayoutParams;", "closeLayerParams", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "intersectRect", "closeBoxArea", "f", "Z", "isInitialized", "isSelected", "LLA/m;", "LLA/m;", "getMetricsCloseListener", "()LLA/m;", "i", "(LLA/m;)V", "metricsCloseListener", "()Z", "isVisible", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class l {
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public WindowManager windowManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public C2483y3 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public WindowManager.LayoutParams closeLayerParams;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Rect intersectRect;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Rect closeBoxArea;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isInitialized;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isSelected;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public m metricsCloseListener;

    public l(Context context) {
        Intrinsics.j(context, "context");
        this.intersectRect = new Rect();
        this.closeBoxArea = new Rect();
        l(context);
    }

    public final WindowManager.LayoutParams a() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((int) (Resources.getSystem().getDisplayMetrics().density * 60.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 160.0f), 2038, 520, -3);
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public final void b(int x, int y, q metricsOwner) {
        Intrinsics.j(metricsOwner, "metricsOwner");
        if (this.isInitialized) {
            WindowManager.LayoutParams actual = metricsOwner.h().getCoordinate().getActual();
            k(e(x, y, actual.width + x, actual.height + y));
            if (f()) {
                return;
            }
            m();
        }
    }

    public final void c(int x, int y, q metricsOwner) {
        m mVar;
        Intrinsics.j(metricsOwner, "metricsOwner");
        if (this.isInitialized) {
            if (f()) {
                d();
            }
            WindowManager.LayoutParams actual = metricsOwner.h().getCoordinate().getActual();
            if (!e(x, y, actual.width + x, actual.height + y) || (mVar = this.metricsCloseListener) == null) {
                return;
            }
            mVar.a();
        }
    }

    public final void d() {
        this.isSelected = false;
        C2483y3 c2483y3 = this.binding;
        if (c2483y3 == null) {
            Intrinsics.B("binding");
            c2483y3 = null;
        }
        RelativeLayout root = c2483y3.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        root.setVisibility(8);
        n();
    }

    public final boolean e(int left, int top, int right, int bottom) {
        Rect rect = this.intersectRect;
        rect.left = left;
        rect.top = top;
        rect.right = right;
        rect.bottom = bottom;
        return rect.intersect(this.closeBoxArea);
    }

    public final boolean f() {
        C2483y3 c2483y3 = this.binding;
        if (c2483y3 == null) {
            Intrinsics.B("binding");
            c2483y3 = null;
        }
        RelativeLayout root = c2483y3.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        return root.getVisibility() == 0;
    }

    public final void g() {
        WindowManager.LayoutParams layoutParams = this.closeLayerParams;
        if (layoutParams == null) {
            Intrinsics.B("closeLayerParams");
            layoutParams = null;
        }
        j(layoutParams);
        n();
    }

    public final void h() {
        if (this.isInitialized) {
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                C2483y3 c2483y3 = this.binding;
                if (c2483y3 == null) {
                    Intrinsics.B("binding");
                    c2483y3 = null;
                }
                windowManager.removeViewImmediate(c2483y3.getRoot());
            }
            this.windowManager = null;
            this.isInitialized = false;
        }
    }

    public final void i(m mVar) {
        this.metricsCloseListener = mVar;
    }

    public final void j(WindowManager.LayoutParams layoutParams) {
        int i = (int) (Resources.getSystem().getDisplayMetrics().density * 60.0f);
        int i2 = (int) (Resources.getSystem().getDisplayMetrics().density * 160.0f);
        r50.i iVar = r50.i.a;
        C2483y3 c2483y3 = this.binding;
        C2483y3 c2483y32 = null;
        if (c2483y3 == null) {
            Intrinsics.B("binding");
            c2483y3 = null;
        }
        Context context = c2483y3.getRoot().getContext();
        Intrinsics.i(context, "getContext(...)");
        int iK = (iVar.k(context) - i) / 2;
        C2483y3 c2483y33 = this.binding;
        if (c2483y33 == null) {
            Intrinsics.B("binding");
        } else {
            c2483y32 = c2483y33;
        }
        Context context2 = c2483y32.getRoot().getContext();
        Intrinsics.i(context2, "getContext(...)");
        int iMax = Math.max(iVar.i(context2) - i2, 0);
        layoutParams.x = iK;
        layoutParams.y = iMax;
        this.closeBoxArea = new Rect(iK, iMax, iK + i, i + iMax);
    }

    public final void k(boolean selected) {
        if (this.isSelected == selected) {
            return;
        }
        C2483y3 c2483y3 = this.binding;
        if (c2483y3 == null) {
            Intrinsics.B("binding");
            c2483y3 = null;
        }
        c2483y3.c.setImageResource(selected ? 2131233822 : 2131233821);
        this.isSelected = selected;
    }

    public final void l(Context context) {
        Object systemService = context.getSystemService("window");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = null;
        C2483y3 c2483y3C = C2483y3.c(LayoutInflater.from(context), null, false);
        Intrinsics.i(c2483y3C, "inflate(...)");
        RelativeLayout root = c2483y3C.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        root.setVisibility(8);
        this.binding = c2483y3C;
        WindowManager.LayoutParams layoutParamsA = a();
        this.closeLayerParams = layoutParamsA;
        if (layoutParamsA == null) {
            Intrinsics.B("closeLayerParams");
            layoutParamsA = null;
        }
        j(layoutParamsA);
        WindowManager windowManager = this.windowManager;
        if (windowManager != null) {
            C2483y3 c2483y3 = this.binding;
            if (c2483y3 == null) {
                Intrinsics.B("binding");
                c2483y3 = null;
            }
            RelativeLayout root2 = c2483y3.getRoot();
            WindowManager.LayoutParams layoutParams2 = this.closeLayerParams;
            if (layoutParams2 == null) {
                Intrinsics.B("closeLayerParams");
            } else {
                layoutParams = layoutParams2;
            }
            windowManager.addView(root2, layoutParams);
            this.isInitialized = true;
        }
    }

    public final void m() {
        C2483y3 c2483y3 = this.binding;
        if (c2483y3 == null) {
            Intrinsics.B("binding");
            c2483y3 = null;
        }
        RelativeLayout root = c2483y3.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        root.setVisibility(0);
        n();
    }

    public final void n() {
        WindowManager windowManager = this.windowManager;
        if (windowManager != null) {
            C2483y3 c2483y3 = this.binding;
            WindowManager.LayoutParams layoutParams = null;
            if (c2483y3 == null) {
                Intrinsics.B("binding");
                c2483y3 = null;
            }
            RelativeLayout root = c2483y3.getRoot();
            WindowManager.LayoutParams layoutParams2 = this.closeLayerParams;
            if (layoutParams2 == null) {
                Intrinsics.B("closeLayerParams");
            } else {
                layoutParams = layoutParams2;
            }
            windowManager.updateViewLayout(root, layoutParams);
        }
    }
}
