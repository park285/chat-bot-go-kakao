package i50;

import android.os.Build;
import iy0.s;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: renamed from: Qq.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Build.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Li50/b;", "", "a", "(Li50/b;)Ljava/lang/String;", "", "c", "(Li50/b;)Z", "b", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final String a(i50.b bVar) {
        Intrinsics.j(bVar, "<this>");
        String str = Build.MODEL;
        Intrinsics.i(str, "MODEL");
        String strL = new Regex("\\s").l(str, "-");
        Locale locale = Locale.US;
        Intrinsics.i(locale, "US");
        String upperCase = strL.toUpperCase(locale);
        Intrinsics.i(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static final boolean b(i50.b bVar) {
        Intrinsics.j(bVar, "<this>");
        return s.J("lge", Build.MANUFACTURER, true);
    }

    public static final boolean c(i50.b bVar) {
        Intrinsics.j(bVar, "<this>");
        return s.J("SAMSUNG", Build.MANUFACTURER, true);
    }
}
