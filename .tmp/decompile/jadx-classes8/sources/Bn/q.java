package Bn;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import p50.c;

/* JADX INFO: compiled from: CalendarModuleTimeUtil.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LBn/q;", "", "<init>", "()V", "", "fm", "timeZoneId", "Ljava/time/ZonedDateTime;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/time/ZonedDateTime;", "", "b", "(Ljava/lang/String;Ljava/lang/String;)J", "Ljava/time/ZoneId;", "c", "()Ljava/time/ZoneId;", "UTC", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q {
    public static final q a = new q();

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.time.ZonedDateTime] */
    public final ZonedDateTime a(String fm, String timeZoneId) {
        Intrinsics.j(fm, "fm");
        ?? WithZoneSameInstant = ZonedDateTime.from(DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'").withZone(c()).parse(fm)).withZoneSameInstant((timeZoneId == null || StringsKt__StringsKt.z0(timeZoneId)) ? c() : ZoneId.of(timeZoneId));
        Intrinsics.i((Object) WithZoneSameInstant, "withZoneSameInstant(...)");
        return WithZoneSameInstant;
    }

    public final long b(String fm, String timeZoneId) {
        Intrinsics.j(fm, "fm");
        if (timeZoneId == null || StringsKt__StringsKt.z0(timeZoneId)) {
            timeZoneId = c().getId();
        }
        return c.t(a(fm, timeZoneId));
    }

    public final ZoneId c() {
        ZoneId zoneIdOf = ZoneId.of("UTC");
        Intrinsics.i(zoneIdOf, "of(...)");
        return zoneIdOf;
    }
}
