package ry0;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ur.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SoftInputHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"LUr/s;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "", "delay", "LUr/s$a;", "listener", "", "i", "(Landroid/content/Context;Landroid/view/View;ILUr/s$a;)V", "type", "", "h", "(Landroid/content/Context;Landroid/view/View;I)Z", "e", "(Landroid/content/Context;Landroid/view/View;I)V", "d", "(Landroid/content/Context;Landroid/view/View;)Z", "Landroid/app/Activity;", "activity", "c", "(Landroid/app/Activity;)V", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1094s {
    public static final C1094s a = new C1094s();

    /* JADX INFO: renamed from: Ur.s$a */
    /* JADX INFO: compiled from: SoftInputHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LUr/s$a;", "", "", "success", "", "a", "(Z)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a(boolean success);
    }

    @JvmStatic
    public static final void c(Activity activity) {
        Intrinsics.j(activity, "activity");
        activity.getWindow().setSoftInputMode(3);
    }

    @JvmStatic
    public static final boolean d(Context context, View view) {
        if (view == null || context == null) {
            return false;
        }
        Object systemService = context.getSystemService("input_method");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(final Context context, final View view, int delay) {
        Intrinsics.j(context, "context");
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: Ur.r
                @Override // java.lang.Runnable
                public final void run() {
                    C1094s.g(context, view);
                }
            }, delay);
        }
    }

    public static /* synthetic */ void f(Context context, View view, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 100;
        }
        e(context, view, i);
    }

    public static final void g(Context context, View view) {
        d(context, view);
    }

    @JvmStatic
    public static final boolean h(Context context, View view, int type) {
        if (view == null || context == null) {
            return false;
        }
        Object systemService = context.getSystemService("input_method");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return ((InputMethodManager) systemService).showSoftInput(view, type);
    }

    @JvmStatic
    @JvmOverloads
    public static final void i(final Context context, final View view, int delay, final a listener) {
        if (view == null || context == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: Ur.q
            @Override // java.lang.Runnable
            public final void run() {
                C1094s.k(context, view, listener);
            }
        }, delay);
    }

    public static /* synthetic */ void j(Context context, View view, int i, a aVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 200;
        }
        if ((i2 & 8) != 0) {
            aVar = null;
        }
        i(context, view, i, aVar);
    }

    public static final void k(Context context, View view, a aVar) {
        Object systemService = context.getSystemService("input_method");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        boolean zShowSoftInput = ((InputMethodManager) systemService).showSoftInput(view, 1);
        if (aVar != null) {
            aVar.a(zShowSoftInput);
        }
    }
}
