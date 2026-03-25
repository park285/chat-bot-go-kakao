package ry0;

import S2.L0;
import S2.Z0;
import Wp.a;
import android.view.Window;
import i50.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ur.K, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Window.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\"(\u0010\u000f\u001a\u00020\t*\u00020\u00002\u0006\u0010\n\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroid/view/Window;", "", "color", "", "e", "(Landroid/view/Window;I)V", "d", "b", "(Landroid/view/Window;)V", "", "value", "a", "(Landroid/view/Window;)Z", "c", "(Landroid/view/Window;Z)V", "isFullScreen", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1074K {
    public static final boolean a(Window window) {
        Intrinsics.j(window, "<this>");
        return (window.getAttributes().flags & 1024) == 1024;
    }

    public static final void b(Window window) {
        Intrinsics.j(window, "<this>");
        if (b.a.b()) {
            new Z0(window, window.getDecorView()).a(L0.m.g());
        } else {
            window.addFlags(1024);
        }
    }

    public static final void c(Window window, boolean z) {
        Intrinsics.j(window, "<this>");
        window.getAttributes().flags = z ? window.getAttributes().flags | 1024 : window.getAttributes().flags & (-1025);
    }

    public static final void d(Window window, int i) {
        Intrinsics.j(window, "<this>");
        window.setNavigationBarColor(i);
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        nx0.b.b(new Exception("[MainTab][" + i + "]"));
        window.getDecorView().setSystemUiVisibility(a.a(i) ? systemUiVisibility | 16 : systemUiVisibility & (-17));
    }

    public static final void e(Window window, int i) {
        Intrinsics.j(window, "<this>");
        window.setStatusBarColor(i);
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        window.getDecorView().setSystemUiVisibility(a.a(i) ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }
}
