package Cy0;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2999h;

/* JADX INFO: compiled from: PayOAuthLogger.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lc90/v;", "", "<init>", "()V", "", "kickoutReason", "", "kickoutClientApp", "kickoutMomentHot", "kickoutRequestUrl", "kickoutSceneType", "kickoutForeground", "", "d", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Z)V", "b", "e", "Ln90/h;", "Lkotlin/Lazy;", "c", "()Ln90/h;", "tracker", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v {
    public static final v a = new v();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy tracker = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.u
        public final Object invoke() {
            return v.f();
        }
    });
    public static final int c = 8;

    public static final C2999h f() {
        return new C2999h();
    }

    public final void b(String kickoutReason, boolean kickoutClientApp, boolean kickoutMomentHot, String kickoutRequestUrl, String kickoutSceneType, boolean kickoutForeground) {
        Intrinsics.j(kickoutReason, "kickoutReason");
        Intrinsics.j(kickoutRequestUrl, "kickoutRequestUrl");
        Intrinsics.j(kickoutSceneType, "kickoutSceneType");
        c().a(kickoutReason, kickoutClientApp, kickoutMomentHot, kickoutRequestUrl, kickoutSceneType, kickoutForeground);
    }

    public final C2999h c() {
        return (C2999h) tracker.getValue();
    }

    public final void d(String kickoutReason, boolean kickoutClientApp, boolean kickoutMomentHot, String kickoutRequestUrl, String kickoutSceneType, boolean kickoutForeground) {
        Intrinsics.j(kickoutReason, "kickoutReason");
        Intrinsics.j(kickoutRequestUrl, "kickoutRequestUrl");
        Intrinsics.j(kickoutSceneType, "kickoutSceneType");
        c().c(kickoutReason, kickoutClientApp, kickoutMomentHot, kickoutRequestUrl, kickoutSceneType, kickoutForeground);
    }

    public final void e() {
        c().d();
    }
}
