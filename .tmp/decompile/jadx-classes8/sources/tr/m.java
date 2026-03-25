package tr;

import android.content.Context;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TdDateTimePickerUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ltr/m;", "", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: tr.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TdDateTimePickerUtils.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ltr/m$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/time/ZonedDateTime;", "date", "", "isLunar", "isAllDay", "isStart", "Ltr/b;", "listener", "", "minuteInterval", "Landroidx/fragment/app/l;", "b", "(Landroid/content/Context;Ljava/time/ZonedDateTime;ZZZLtr/b;I)Landroidx/fragment/app/l;", "dt", "lunar", "a", "(Ljava/time/ZonedDateTime;Z)Ljava/time/ZonedDateTime;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZonedDateTime a(ZonedDateTime dt, boolean lunar) {
            int year = dt.getYear();
            if (!lunar && year < 1900) {
                ZonedDateTime zonedDateTimeOf = ZonedDateTime.of(1900, 1, 1, 0, 0, 0, 0, ZoneId.systemDefault());
                Intrinsics.i(zonedDateTimeOf, "of(...)");
                return zonedDateTimeOf;
            }
            if (lunar || year <= 2050) {
                return dt;
            }
            ZonedDateTime zonedDateTimeOf2 = ZonedDateTime.of(2050, 12, 31, 0, 0, 0, 0, ZoneId.systemDefault());
            Intrinsics.i(zonedDateTimeOf2, "of(...)");
            return zonedDateTimeOf2;
        }

        public final androidx.fragment.app.l b(Context context, ZonedDateTime date, boolean isLunar, boolean isAllDay, boolean isStart, InterfaceC3278b listener, int minuteInterval) {
            Intrinsics.j(context, "context");
            Intrinsics.j(date, "date");
            ZonedDateTime zonedDateTimeA = a(date, isLunar);
            return (isAllDay || isLunar) ? new l(new R40.e(zonedDateTimeA, isLunar), isStart, listener) : s.INSTANCE.a(context) ? new s(new R40.e(zonedDateTimeA, isLunar), isStart, listener, minuteInterval) : new x(new R40.e(zonedDateTimeA, isLunar), isStart, listener, minuteInterval);
        }

        public Companion() {
        }
    }
}
