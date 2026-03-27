package ry0;

import bA0.f;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: Ur.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\fJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0007¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\tJ\u0017\u0010'\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\fJ\u0017\u0010(\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010\fJ\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010\u0017J\u001d\u0010*\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b*\u0010\u001fJ\u001d\u0010+\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b+\u0010\u001fJ%\u0010.\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u000f¢\u0006\u0004\b:\u0010;R\u0017\u0010A\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010C\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b&\u0010>\u001a\u0004\bB\u0010@R\u0017\u0010F\u001a\u00020<8\u0006¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010@R\u0017\u0010I\u001a\u00020<8\u0006¢\u0006\f\n\u0004\bG\u0010>\u001a\u0004\bH\u0010@R\u0017\u0010K\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b.\u0010>\u001a\u0004\bJ\u0010@R\u0017\u0010L\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b0\u0010>\u001a\u0004\bG\u0010@R\u0017\u0010M\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b\u0019\u0010>\u001a\u0004\bD\u0010@R\u0017\u0010R\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b\r\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010S¨\u0006U"}, d2 = {"LUr/d;", "", "<init>", "()V", "Ljava/util/Date;", "earlierDate", "laterDate", "", "x", "(Ljava/util/Date;Ljava/util/Date;)I", "date", "u", "(Ljava/util/Date;)I", "i", "q", "", "current", "", "forceDisplayHour", "", "a", "(JZ)Ljava/lang/String;", "s", "()Ljava/lang/String;", "diffDay", "h", "(I)Ljava/lang/String;", "millis", "Ljava/util/TimeZone;", "timeZone", "p", "(JLjava/util/TimeZone;)I", "startMillis", "endMillis", "w", "(JJLjava/util/TimeZone;)Z", "t", "()J", "c", "m", "o", "r", "l", "n", "Ljava/util/Locale;", "locale", "f", "(JLjava/util/TimeZone;Ljava/util/Locale;)Ljava/lang/String;", "g", "(JLjava/util/Locale;)Ljava/lang/String;", "earlier", "later", "j", "(JJLjava/util/TimeZone;)J", "timeZoneID", "k", "(Ljava/lang/String;)I", "timeMillis", "v", "(J)Z", "Ljava/text/Format;", "b", "Ljava/text/Format;", "getOUT_DATE_FORMAT", "()Ljava/text/Format;", "OUT_DATE_FORMAT", "getOUT_TIME_FORMAT", "OUT_TIME_FORMAT", "d", "getOUT_MILLI_TIME_FORMAT", "OUT_MILLI_TIME_FORMAT", "e", "getOUT_TIMESTAMP_FORMAT", "OUT_TIMESTAMP_FORMAT", "getOUT_DATETIME_FORMAT", "OUT_DATETIME_FORMAT", "DATE_TIME_FOR_LOG_FORMAT", "DATE_HOUR_MINUTE_UTC", "Ljava/util/Calendar;", "Ljava/util/Calendar;", "getCalendar", "()Ljava/util/Calendar;", "calendar", "J", "lastTimeMillis", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1079d {
    public static final C1079d a = new C1079d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Format OUT_DATE_FORMAT;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Format OUT_TIME_FORMAT;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Format OUT_MILLI_TIME_FORMAT;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Format OUT_TIMESTAMP_FORMAT;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Format OUT_DATETIME_FORMAT;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Format DATE_TIME_FOR_LOG_FORMAT;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Format DATE_HOUR_MINUTE_UTC;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Calendar calendar;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static long lastTimeMillis;
    public static final int k;

    static {
        f fVarE = f.e("dd/MM/yyyy");
        Intrinsics.i(fVarE, "getInstance(...)");
        OUT_DATE_FORMAT = fVarE;
        f fVarE2 = f.e("H:mm:ss");
        Intrinsics.i(fVarE2, "getInstance(...)");
        OUT_TIME_FORMAT = fVarE2;
        f fVarE3 = f.e("H:mm:ss.SSS");
        Intrinsics.i(fVarE3, "getInstance(...)");
        OUT_MILLI_TIME_FORMAT = fVarE3;
        f fVarE4 = f.e("d/M/yy H:mm:ss.SSS");
        Intrinsics.i(fVarE4, "getInstance(...)");
        OUT_TIMESTAMP_FORMAT = fVarE4;
        f fVarE5 = f.e("d/M/yyyy H:mm:ss");
        Intrinsics.i(fVarE5, "getInstance(...)");
        OUT_DATETIME_FORMAT = fVarE5;
        f fVarG = f.g("yyyy/MM/dd HH:mm:ss", TimeZone.getTimeZone("Asia/Seoul"));
        Intrinsics.i(fVarG, "getInstance(...)");
        DATE_TIME_FOR_LOG_FORMAT = fVarG;
        f fVarG2 = f.g("a h:mm", TimeZone.getTimeZone("UTC"));
        Intrinsics.i(fVarG2, "getInstance(...)");
        DATE_HOUR_MINUTE_UTC = fVarG2;
        calendar = new GregorianCalendar();
        k = 8;
    }

    @JvmStatic
    @JvmOverloads
    public static final String a(long current, boolean forceDisplayHour) {
        if (current < 0) {
            return "";
        }
        long j = current / ((long) 1000);
        int i = (int) (j / ((long) 3600));
        int i2 = i * 3600;
        int i3 = (int) ((j - ((long) i2)) / ((long) 60));
        int i4 = (int) (j - ((long) (i2 + (i3 * 60))));
        if (!forceDisplayHour && i <= 0) {
            StringBuilder sb = new StringBuilder(6);
            sb.append(i3);
            sb.append(":");
            sb.append(i4 < 10 ? "0" : "");
            sb.append(i4);
            String string = sb.toString();
            Intrinsics.g(string);
            return string;
        }
        StringBuilder sb2 = new StringBuilder(10);
        sb2.append(i);
        sb2.append(":");
        sb2.append(i3 < 10 ? "0" : "");
        sb2.append(i3);
        sb2.append(":");
        sb2.append(i4 < 10 ? "0" : "");
        sb2.append(i4);
        String string2 = sb2.toString();
        Intrinsics.g(string2);
        return string2;
    }

    public static /* synthetic */ String b(long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return a(j, z);
    }

    @JvmStatic
    public static final String h(int diffDay) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(System.currentTimeMillis()));
        calendar2.add(5, diffDay);
        String str = new SimpleDateFormat("MMdd", Locale.US).format(calendar2.getTime());
        Intrinsics.i(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final int i(Date date) {
        Intrinsics.j(date, "date");
        Calendar calendar2 = calendar;
        calendar2.setTime(date);
        return calendar2.get(5);
    }

    @JvmStatic
    public static final int q(Date date) {
        Intrinsics.j(date, "date");
        Calendar calendar2 = calendar;
        calendar2.setTime(date);
        return calendar2.get(2);
    }

    @JvmStatic
    public static final String s() {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(System.currentTimeMillis()));
        String str = new SimpleDateFormat("MMdd", Locale.US).format(calendar2.getTime());
        Intrinsics.i(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final synchronized long t() {
        try {
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            long j = lastTimeMillis;
            if (timeInMillis > j) {
                lastTimeMillis = timeInMillis;
            } else {
                lastTimeMillis = j + 1;
            }
        } catch (Throwable th) {
            throw th;
        }
        return lastTimeMillis;
    }

    @JvmStatic
    public static final int u(Date date) {
        Intrinsics.j(date, "date");
        Calendar calendar2 = calendar;
        calendar2.setTime(date);
        return calendar2.get(1);
    }

    @JvmStatic
    public static final boolean w(long startMillis, long endMillis, TimeZone timeZone) {
        Intrinsics.j(timeZone, "timeZone");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1079d c1079d = a;
        TimeZone timeZone2 = TimeZone.getDefault();
        Intrinsics.i(timeZone2, "getDefault(...)");
        int iP = c1079d.p(jCurrentTimeMillis, timeZone2);
        int iP2 = c1079d.p(startMillis, timeZone);
        int iP3 = c1079d.p(endMillis, timeZone);
        if (iP2 < iP3) {
            return iP2 <= iP && iP < iP3;
        }
        if (iP < iP2 || iP > 1440) {
            return iP >= 0 && iP < iP3;
        }
        return true;
    }

    @JvmStatic
    public static final int x(Date earlierDate, Date laterDate) {
        Intrinsics.j(earlierDate, "earlierDate");
        Intrinsics.j(laterDate, "laterDate");
        return (int) ((laterDate.getTime() / 60000) - (earlierDate.getTime() / 60000));
    }

    public final int c(Date earlierDate, Date laterDate) {
        Intrinsics.j(earlierDate, "earlierDate");
        Intrinsics.j(laterDate, "laterDate");
        return (int) ((laterDate.getTime() / 86400000) - (earlierDate.getTime() / 86400000));
    }

    public final Format d() {
        return DATE_HOUR_MINUTE_UTC;
    }

    public final Format e() {
        return DATE_TIME_FOR_LOG_FORMAT;
    }

    public final String f(long millis, TimeZone timeZone, Locale locale) {
        Intrinsics.j(timeZone, "timeZone");
        Intrinsics.j(locale, "locale");
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(millis);
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(locale, "%Tp %tI:%tM", Arrays.copyOf(new Object[]{calendar2, calendar2, calendar2}, 3));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public final String g(long millis, Locale locale) {
        Intrinsics.j(locale, "locale");
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Intrinsics.i(timeZone, "getTimeZone(...)");
        return f(millis, timeZone, locale);
    }

    public final long j(long earlier, long later, TimeZone timeZone) {
        Intrinsics.j(timeZone, "timeZone");
        Calendar calendar2 = Calendar.getInstance();
        int iL = l(later, timeZone);
        int iN = n(later, timeZone);
        calendar2.set(11, iL);
        calendar2.set(12, iN);
        calendar2.set(13, 0);
        long timeInMillis = calendar2.getTimeInMillis() - earlier;
        if (timeInMillis >= 0) {
            return timeInMillis;
        }
        calendar2.add(5, 1);
        return calendar2.getTimeInMillis() - earlier;
    }

    public final int k(String timeZoneID) {
        TimeZone timeZone = TimeZone.getTimeZone(timeZoneID);
        return timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis());
    }

    public final int l(long millis, TimeZone timeZone) {
        Intrinsics.j(timeZone, "timeZone");
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(millis);
        return calendar2.get(11);
    }

    public final int m(Date date) {
        Calendar calendar2 = calendar;
        calendar2.setTime(date);
        return calendar2.get(11);
    }

    public final int n(long millis, TimeZone timeZone) {
        Intrinsics.j(timeZone, "timeZone");
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(millis);
        return calendar2.get(12);
    }

    public final int o(Date date) {
        Calendar calendar2 = calendar;
        calendar2.setTime(date);
        return calendar2.get(12);
    }

    public final int p(long millis, TimeZone timeZone) {
        return (l(millis, timeZone) * 60) + n(millis, timeZone);
    }

    public final String r() {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(System.currentTimeMillis()));
        String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(calendar2.getTime());
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public final boolean v(long timeMillis) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return Intrinsics.e(Instant.ofEpochMilli(timeMillis).atZone(zoneIdSystemDefault).toLocalDate(), LocalDate.now(zoneIdSystemDefault));
    }
}
