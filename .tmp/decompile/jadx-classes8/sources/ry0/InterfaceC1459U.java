package ry0;

import android.database.Cursor;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import com.kakao.talk.application.migration.ChatLogMigrationNonCrashException;
import iq.EnumC2825b;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import ry0.C1560c;
import ry0.InterfaceC1459U;
import ry0.InterfaceC1569i;
import wx0.b;
import z5.g;

/* JADX INFO: renamed from: Yr.U, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MasterDbRestorable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J¬\u0001\u0010\u0014\u001a\u00020\b*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\u001d\u0010\u000e\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\t2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\u00020\b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LYr/U;", "", "Lz5/g;", "Ljava/io/File;", "backupFile", "", "tableName", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "recreateTable", "Lkotlin/Function2;", "Landroid/database/Cursor;", "", "insert", "createIndexes", "totalCount", "onProgress", "Lkotlin/Function0;", "checkCancel", "a", "(Lz5/g;Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "update", "checkCancelAndUpdate", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1459U {

    /* JADX INFO: renamed from: Yr.U$a */
    /* JADX INFO: compiled from: MasterDbRestorable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void f(InterfaceC1459U interfaceC1459U, Function0<Unit> function0, Function0<Unit> function02) {
            if (function0 != null) {
                function0.invoke();
            }
            function02.invoke();
        }

        public static void g(InterfaceC1459U interfaceC1459U, g gVar, File file, String str, Function1<? super g, Unit> function1, Function2<? super g, ? super Cursor, Integer> function2, Function1<? super g, Unit> function12, Integer num, final Function1<? super Integer, Unit> function13, Function0<Unit> function0) throws FileNotFoundException {
            Intrinsics.j(gVar, "$receiver");
            Intrinsics.j(str, "tableName");
            Intrinsics.j(function1, "recreateTable");
            Intrinsics.j(function2, "insert");
            Intrinsics.j(function12, "createIndexes");
            if (function0 != null) {
                function0.invoke();
            }
            if (file == null || !file.exists()) {
                InterfaceC1569i.a.a(C1560c.a, new ChatLogMigrationNonCrashException("Backup DB not exists."), null, 2, null);
                throw new FileNotFoundException("Backup file does not exist: " + (file != null ? file.getAbsolutePath() : null));
            }
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
            sQLiteDatabaseOpenDatabase.disableWriteAheadLogging();
            f(interfaceC1459U, function0, new Function0() { // from class: Yr.O
                public final Object invoke() {
                    return InterfaceC1459U.a.i(function13);
                }
            });
            function1.invoke(gVar);
            f(interfaceC1459U, function0, new Function0() { // from class: Yr.P
                public final Object invoke() {
                    return InterfaceC1459U.a.j(function13);
                }
            });
            final Ref.IntRef intRef = new Ref.IntRef();
            boolean z = false;
            while (!z) {
                if (function0 != null) {
                    function0.invoke();
                }
                final int iIntValue = num != null ? num.intValue() : intRef.C;
                int iMax = 10000;
                boolean z2 = z;
                while (true) {
                    if (z2) {
                        break;
                    }
                    try {
                        final Cursor cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("SELECT * FROM " + str + " LIMIT " + iMax + " OFFSET " + intRef.C, null);
                        try {
                            if (cursorRawQuery.getCount() <= 0) {
                                z2 = true;
                            } else {
                                Intrinsics.g(cursorRawQuery);
                                function2.invoke(gVar, cursorRawQuery);
                                f(interfaceC1459U, function0, new Function0() { // from class: Yr.Q
                                    public final Object invoke() {
                                        return InterfaceC1459U.a.k(intRef, cursorRawQuery, iIntValue, function13);
                                    }
                                });
                            }
                            Unit unit = Unit.a;
                            CloseableKt.a(cursorRawQuery, (Throwable) null);
                            intRef.C += iMax;
                            z = z2;
                        } finally {
                        }
                    } catch (SQLiteBlobTooBigException unused) {
                        if (iMax > 1) {
                            iMax = Math.max(iMax / 2, 1);
                        } else {
                            intRef.C++;
                            z = z2;
                        }
                    }
                }
            }
            f(interfaceC1459U, function0, new Function0() { // from class: Yr.S
                public final Object invoke() {
                    return InterfaceC1459U.a.l(function13);
                }
            });
            function12.invoke(gVar);
            f(interfaceC1459U, function0, new Function0() { // from class: Yr.T
                public final Object invoke() {
                    return InterfaceC1459U.a.m(function13);
                }
            });
            if (sQLiteDatabaseOpenDatabase.isOpen()) {
                Intrinsics.g(sQLiteDatabaseOpenDatabase);
                d50.a.a(sQLiteDatabaseOpenDatabase);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void h(InterfaceC1459U interfaceC1459U, g gVar, File file, String str, Function1 function1, Function2 function2, Function1 function12, Integer num, Function1 function13, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recreateTableFromBackup");
            }
            if ((i & 32) != 0) {
                num = null;
            }
            if ((i & 64) != 0) {
                function13 = null;
            }
            if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0) {
                function0 = null;
            }
            interfaceC1459U.a(gVar, file, str, function1, function2, function12, num, function13, function0);
        }

        public static Unit i(Function1 function1) {
            if (function1 != null) {
                function1.invoke(1);
            }
            return Unit.a;
        }

        public static Unit j(Function1 function1) {
            if (function1 != null) {
                function1.invoke(5);
            }
            return Unit.a;
        }

        public static Unit k(Ref.IntRef intRef, Cursor cursor, int i, Function1 function1) {
            int iMin = Math.min(95, b.d(((double) (Math.max(intRef.C, cursor.getCount()) * 95)) / ((double) i)) + 5);
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iMin));
            }
            return Unit.a;
        }

        public static Unit l(Function1 function1) {
            if (function1 != null) {
                function1.invoke(96);
            }
            return Unit.a;
        }

        public static Unit m(Function1 function1) {
            if (function1 != null) {
                function1.invoke(100);
            }
            return Unit.a;
        }
    }

    void a(g gVar, File file, String str, Function1<? super g, Unit> function1, Function2<? super g, ? super Cursor, Integer> function2, Function1<? super g, Unit> function12, Integer num, Function1<? super Integer, Unit> function13, Function0<Unit> function0);
}
