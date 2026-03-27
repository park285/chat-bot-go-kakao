package Dr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppDataForUri.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR6\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0011\u0010\u0015¨\u0006\u0017"}, d2 = {"LDr/b;", "", "<init>", "()V", "Lkotlin/Function1;", "", "", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "d", "(Lkotlin/jvm/functions/Function1;)V", "inappExternalUrlCalculator", "Lkotlin/Function2;", "Landroid/content/Context;", "Landroid/net/Uri;", "Landroid/content/Intent;", "c", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "getInAppBrowserDefaultIntent", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static Function1<? super String, Boolean> inappExternalUrlCalculator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static Function2<? super Context, ? super Uri, ? extends Intent> getInAppBrowserDefaultIntent;
    public static final b a = new b();
    public static final int d = 8;

    public final Function2<Context, Uri, Intent> a() {
        Function2 function2 = getInAppBrowserDefaultIntent;
        if (function2 != null) {
            return function2;
        }
        Intrinsics.B("getInAppBrowserDefaultIntent");
        return null;
    }

    public final Function1<String, Boolean> b() {
        Function1 function1 = inappExternalUrlCalculator;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.B("inappExternalUrlCalculator");
        return null;
    }

    public final void c(Function2<? super Context, ? super Uri, ? extends Intent> function2) {
        Intrinsics.j(function2, "<set-?>");
        getInAppBrowserDefaultIntent = function2;
    }

    public final void d(Function1<? super String, Boolean> function1) {
        Intrinsics.j(function1, "<set-?>");
        inappExternalUrlCalculator = function1;
    }
}
