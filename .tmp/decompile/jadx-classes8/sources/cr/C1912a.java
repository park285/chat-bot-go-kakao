package cr;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p50.c;
import r50.h;

/* JADX INFO: renamed from: cr.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ZonedDateTime.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljava/time/ZonedDateTime;", "", "a", "(Ljava/time/ZonedDateTime;)Z", "", "c", "(Ljava/time/ZonedDateTime;)Ljava/lang/String;", "d", "b", "useLanguage", "e", "(Ljava/time/ZonedDateTime;Z)Ljava/lang/String;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1912a {
    public static final boolean a(ZonedDateTime zonedDateTime) {
        Intrinsics.j(zonedDateTime, "<this>");
        return zonedDateTime.getHour() == 0 && zonedDateTime.getMinute() == 0;
    }

    public static final String b(ZonedDateTime zonedDateTime) {
        Intrinsics.j(zonedDateTime, "<this>");
        return h.a.c() ? c.c(zonedDateTime, "M월 d일") : c.c(zonedDateTime, "M.d");
    }

    public static final String c(ZonedDateTime zonedDateTime) {
        Intrinsics.j(zonedDateTime, "<this>");
        return h.a.c() ? c.c(zonedDateTime, "yyyy년 M월 d일") : c.c(zonedDateTime, "yyyy.M.d");
    }

    public static final String d(ZonedDateTime zonedDateTime) {
        Intrinsics.j(zonedDateTime, "<this>");
        return h.a.c() ? c.c(zonedDateTime, "yyyy년 M월 d일 HH:mm") : c.c(zonedDateTime, "yyyy.M.d HH:mm");
    }

    public static final String e(ZonedDateTime zonedDateTime, boolean z) {
        Intrinsics.j(zonedDateTime, "<this>");
        if (z && h.a.c()) {
            return c.c(zonedDateTime, "yyyy년 M월 d일");
        }
        if (!z) {
            return c.c(zonedDateTime, "yyyy. M. d.");
        }
        String str = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String f(ZonedDateTime zonedDateTime, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return e(zonedDateTime, z);
    }
}
