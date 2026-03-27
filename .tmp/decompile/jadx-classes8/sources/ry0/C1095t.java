package ry0;

import S2.L0;
import S2.Z0;
import S2.i0;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Ur.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SoftInputUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\u0001*\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\u00020\u0001*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0001*\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0001*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0012\u001a\u0011\u0010\u0016\u001a\u00020\t*\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001a\u001a\u00020\u0005*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroid/app/Activity;", "", "j", "(Landroid/app/Activity;)V", "i", "", "adjustFlag", "g", "(Landroid/app/Activity;I)V", "", "e", "(Landroid/app/Activity;)Z", "Landroid/view/Window;", "h", "(Landroid/view/Window;I)V", "Landroid/view/View;", "flags", "b", "(Landroid/view/View;I)V", "d", "(Landroid/view/View;)V", "k", "f", "(Landroid/view/View;)Z", "a", "(Landroid/view/Window;)I", "softInputModeAdjustType", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class C1095t {
    public static final int a(Window window) {
        Intrinsics.j(window, "<this>");
        return window.getAttributes().softInputMode & 240;
    }

    public static final void b(View view, int i) {
        Intrinsics.j(view, "<this>");
        Context context = view.getContext();
        Intrinsics.i(context, "getContext(...)");
        Object systemService = context.getSystemService("input_method");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), i);
    }

    public static /* synthetic */ void c(View view, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        b(view, i);
    }

    public static final void d(View view) {
        Intrinsics.j(view, "<this>");
        Z0 z0N = i0.N(view);
        if (z0N != null) {
            z0N.a(L0.m.c());
        }
    }

    public static final boolean e(Activity activity) {
        Intrinsics.j(activity, "<this>");
        Window window = activity.getWindow();
        return window != null && a(window) == 16;
    }

    public static final boolean f(View view) {
        Intrinsics.j(view, "<this>");
        L0 l0J = i0.J(view);
        return l0J != null && l0J.r(L0.m.c());
    }

    public static final void g(Activity activity, int i) {
        Intrinsics.j(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            h(window, i);
        }
    }

    public static final void h(Window window, int i) {
        Intrinsics.j(window, "<this>");
        window.setSoftInputMode(i | (window.getAttributes().softInputMode & (-241)));
    }

    public static final void i(Activity activity) {
        Intrinsics.j(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            h(window, 48);
        }
    }

    public static final void j(Activity activity) {
        Intrinsics.j(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            h(window, 16);
        }
    }

    public static final void k(View view, int i) {
        Intrinsics.j(view, "<this>");
        Context context = view.getContext();
        Intrinsics.i(context, "getContext(...)");
        Object systemService = context.getSystemService("input_method");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(view, i);
    }

    public static /* synthetic */ void l(View view, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        k(view, i);
    }
}
