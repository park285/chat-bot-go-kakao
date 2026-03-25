package ry0;

import HU.f;
import HU.h;
import em.t;
import iy0.s;
import java.io.File;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.b;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import ry0.C1421H;

/* JADX INFO: renamed from: Yr.H, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MasterDatabaseBackupWorkManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J%\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010 2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010)¨\u0006+"}, d2 = {"LYr/H;", "", "<init>", "()V", "", "i", "()Z", "f", "d", "Ljava/io/File;", "dbFile", "a", "(Ljava/io/File;)Z", "", "fileName", "c", "(Ljava/lang/String;)Z", "e", "hashedCurrentUserId", "Ljava/time/LocalDate;", "today", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;)Z", "hashedUserId", "date", "b", "(Ljava/lang/String;Ljava/time/LocalDate;)Ljava/lang/String;", "candidate", "", "days", "k", "(Ljava/io/File;Ljava/lang/String;Ljava/time/LocalDate;J)Z", "Lkotlin/Pair;", "j", "(Ljava/lang/String;)Lkotlin/Pair;", "h", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "", "Ljava/util/List;", "BACKUP_SUFFIXES", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "FILE_NAME_REGEX", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1421H {
    public static final C1421H a = new C1421H();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final List<String> BACKUP_SUFFIXES = CollectionsKt.listOf(new String[]{".backup", ".backup-wal", ".backup-shm"});

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Regex FILE_NAME_REGEX = new Regex("^KakaoTalk.db_([A-Fa-f0-9]{64})_(\\d{4}-\\d{2}-\\d{2}).backup$");

    /* JADX INFO: renamed from: Yr.H$a */
    /* JADX INFO: compiled from: MasterDatabaseBackupWorkManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LYr/H$a;", "", "<init>", "()V", "", "userId", "", "b", "(J)Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static final a a = new a();

        public static final CharSequence c(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.i(str, "format(...)");
            return str;
        }

        public final String b(long userId) {
            try {
                Result.Companion companion = Result.D;
                Mac mac = Mac.getInstance("HmacSHA256");
                Charset charset = Charsets.b;
                byte[] bytes = "KakaoTalk.db".getBytes(charset);
                Intrinsics.i(bytes, "getBytes(...)");
                mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
                byte[] bytes2 = String.valueOf(userId).getBytes(charset);
                Intrinsics.i(bytes2, "getBytes(...)");
                byte[] bArrDoFinal = mac.doFinal(bytes2);
                Intrinsics.g(bArrDoFinal);
                return ArraysKt___ArraysKt.d1(bArrDoFinal, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: Yr.G
                    public final Object invoke(Object obj) {
                        return C1421H.a.c(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Object objB = Result.b(ResultKt.a(th));
                String strValueOf = String.valueOf(userId);
                if (Result.g(objB)) {
                    objB = strValueOf;
                }
                return (String) objB;
            }
        }
    }

    public final boolean a(File dbFile) {
        Intrinsics.j(dbFile, "dbFile");
        if (!dbFile.exists()) {
            return false;
        }
        long jI = b.i(dbFile.length(), 1048576L);
        return jI <= 2147483648L && com.kakao.talk.application.b.a.q() >= b.i(jI * ((long) 5), 104857600L);
    }

    public final String b(String hashedUserId, LocalDate date) {
        Intrinsics.j(hashedUserId, "hashedUserId");
        Intrinsics.j(date, "date");
        return "KakaoTalk.db_" + hashedUserId + "_" + date.format(DateTimeFormatter.ISO_LOCAL_DATE) + ".backup";
    }

    public final boolean c(String fileName) {
        Intrinsics.j(fileName, "fileName");
        if (s.Y(fileName, "KakaoTalk.db_", false, 2, (Object) null)) {
            List<String> list = BACKUP_SUFFIXES;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (s.I(fileName, (String) it.next(), false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean d() {
        return h.a.G();
    }

    public final boolean e(String fileName) {
        Intrinsics.j(fileName, "fileName");
        if (s.Y(fileName, "KakaoTalk.db_", false, 2, (Object) null)) {
            List<String> list = BACKUP_SUFFIXES;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (s.I(fileName, (String) it.next(), false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean f() {
        return t.a().i().getDrawerUserInfo().b();
    }

    public final boolean g(String fileName, String hashedCurrentUserId, LocalDate today) {
        Intrinsics.j(fileName, "fileName");
        Intrinsics.j(hashedCurrentUserId, "hashedCurrentUserId");
        Intrinsics.j(today, "today");
        Pair<String, LocalDate> pairJ = j(fileName);
        if (pairJ == null) {
            return true;
        }
        String str = (String) pairJ.c();
        LocalDate localDate = (LocalDate) pairJ.d();
        return localDate == null || h(localDate, today) || !Intrinsics.e(str, hashedCurrentUserId);
    }

    public final boolean h(LocalDate date, LocalDate today) {
        return !Intrinsics.e(date, today);
    }

    public final boolean i() {
        return f.a.L0();
    }

    public final Pair<String, LocalDate> j(String fileName) {
        Object objB;
        MatchResult matchResultI = FILE_NAME_REGEX.i(fileName);
        if (matchResultI == null) {
            return null;
        }
        MatchResult.Destructured destructuredA = matchResultI.a();
        String str = (String) destructuredA.a().c().get(1);
        String str2 = (String) destructuredA.a().c().get(2);
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(LocalDate.parse(str2, DateTimeFormatter.ISO_LOCAL_DATE));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        return TuplesKt.a(str, Result.g(objB) ? null : objB);
    }

    public final boolean k(File candidate, String hashedCurrentUserId, LocalDate today, long days) {
        Intrinsics.j(candidate, "candidate");
        Intrinsics.j(hashedCurrentUserId, "hashedCurrentUserId");
        Intrinsics.j(today, "today");
        String name = candidate.getName();
        Intrinsics.i(name, "getName(...)");
        Pair<String, LocalDate> pairJ = j(name);
        if (pairJ == null) {
            return false;
        }
        String str = (String) pairJ.c();
        LocalDate localDate = (LocalDate) pairJ.d();
        if (Intrinsics.e(str, hashedCurrentUserId) && localDate != null) {
            if (localDate.isAfter(today)) {
                return true;
            }
            long jBetween = ChronoUnit.DAYS.between(localDate, today);
            if (0 <= jBetween && jBetween <= days) {
                return true;
            }
        }
        return false;
    }
}
