package ry0;

import android.database.Cursor;
import com.kakao.talk.application.migration.ChatLogMigrationNonCrashException;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import t5.b;
import z5.g;

/* JADX INFO: renamed from: Yr.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogMigrations.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u0005*\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LYr/b;", "", "<init>", "()V", "Lz5/g;", "", "d", "(Lz5/g;)V", "c", "Ljava/io/File;", "backupFile", "g", "(Lz5/g;Ljava/io/File;)V", "f", "Lt5/b;", "b", "Lt5/b;", "e", "()Lt5/b;", "MIGRATION_109_110_FOR_THREAD", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1481b {
    public static final C1481b a = new C1481b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final b MIGRATION_109_110_FOR_THREAD = C1400A.a(109, 110, new Function1() { // from class: Yr.a
        public final Object invoke(Object obj) {
            return C1481b.b((g) obj);
        }
    });
    public static final int c = 8;

    public static final Unit b(g gVar) {
        File file;
        Object objB;
        Object objB2;
        Intrinsics.j(gVar, "$this$migration");
        C1555z c1555z = C1555z.C;
        if (c1555z.f()) {
            c1555z.g(false);
            File fileK = C1415F.k(C1415F.a, null, 0L, 3, null);
            if (fileK != null && fileK.exists()) {
                C1481b c1481b = a;
                c1481b.g(gVar, fileK);
                c1481b.f(gVar);
                InterfaceC1569i.a.a(C1560c.a, new ChatLogMigrationNonCrashException("chat_logs recreateChatLogsTable & migrateSendingLogs success"), null, 2, null);
                return Unit.a;
            }
            file = fileK;
        } else {
            file = null;
        }
        try {
            Result.Companion companion = Result.D;
            C1415F c1415f = C1415F.a;
            File fileK2 = C1415F.k(c1415f, null, 0L, 3, null);
            if (fileK2 == null) {
                fileK2 = C1415F.n(c1415f, null, 1, null);
            }
            file = fileK2;
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            InterfaceC1569i.a.a(C1560c.a, new ChatLogMigrationNonCrashException("Backup Master DB failed.", thE), null, 2, null);
        }
        try {
            C1481b c1481b2 = a;
            c1481b2.c(gVar);
            c1481b2.d(gVar);
            objB2 = Result.b(Unit.a);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.D;
            objB2 = Result.b(ResultKt.a(th2));
        }
        Throwable thE2 = Result.e(objB2);
        if (thE2 != null) {
            InterfaceC1569i.a.a(C1560c.a, new ChatLogMigrationNonCrashException("chat_logs table add columns, create index failed", thE2), null, 2, null);
            C1555z.C.g(true);
            a.g(gVar, file);
        }
        a.f(gVar);
        return Unit.a;
    }

    public final void c(g gVar) {
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_logs ADD thread_id INTEGER");
                    break;
                } else if (Intrinsics.e(cursorX3.getString(columnIndex), "thread_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (cursorX3.moveToNext()) {
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "scope")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        return;
                    }
                }
                CloseableKt.a(cursorX3, (Throwable) null);
                gVar.j2("ALTER TABLE chat_logs ADD scope INTEGER");
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void d(g gVar) {
        Intrinsics.j(gVar, "<this>");
        try {
            gVar.j2("DROP INDEX IF EXISTS chat_logs_index6");
            gVar.j2("CREATE INDEX IF NOT EXISTS chat_logs_index6 on chat_logs(chat_id, thread_id, id) WHERE thread_id IS NOT NULL");
            gVar.j2("DROP INDEX IF EXISTS chat_logs_index7");
            gVar.j2("CREATE INDEX IF NOT EXISTS chat_logs_index7 on chat_logs(chat_id, thread_id, created_at) WHERE thread_id IS NOT NULL");
        } catch (Exception e) {
            InterfaceC1569i.a.a(C1560c.a, new ChatLogMigrationNonCrashException("chat_logs table create partial index failed", e), null, 2, null);
            gVar.j2("DROP INDEX IF EXISTS chat_logs_index6");
            gVar.j2("CREATE INDEX IF NOT EXISTS chat_logs_index6 on chat_logs(chat_id, thread_id, id)");
            gVar.j2("DROP INDEX IF EXISTS chat_logs_index7");
            gVar.j2("CREATE INDEX IF NOT EXISTS chat_logs_index7 on chat_logs(chat_id, thread_id, created_at)");
        }
    }

    public final b e() {
        return MIGRATION_109_110_FOR_THREAD;
    }

    public final void f(g gVar) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_sending_logs)");
            try {
                int columnIndex = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_sending_logs ADD thread_id INTEGER");
                        break;
                    } else if (Intrinsics.e(cursorX3.getString(columnIndex), "thread_id")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(chat_sending_logs)");
                try {
                    int columnIndex2 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE chat_sending_logs ADD scope INTEGER");
                            break;
                        } else if (Intrinsics.e(cursorX3.getString(columnIndex2), "scope")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    objB = Result.b(Unit.a);
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            InterfaceC1569i.a.a(C1560c.a, new ChatLogMigrationNonCrashException("chat_sending_logs table add columns failed", thE), null, 2, null);
            gVar.j2("DROP TABLE IF EXISTS chat_sending_logs");
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_sending_logs` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n    `type` INTEGER, `chat_id` INTEGER NOT NULL,\n    `thread_id` INTEGER,\n    `scope` INTEGER,\n    `message` TEXT,\n    `attachment` TEXT,\n    `created_at` INTEGER,\n    `client_message_id` INTEGER,\n    `supplement` TEXT,\n    `v` TEXT\n)");
            gVar.j2("DROP INDEX IF EXISTS chat_sending_logs_index1");
            gVar.j2("CREATE INDEX IF NOT EXISTS chat_sending_logs_index1 on chat_sending_logs(chat_id)");
        }
    }

    public final void g(g gVar, File file) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            C1509k.a.k(gVar, file);
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.h(objB)) {
            InterfaceC1569i.a.a(C1560c.a, new ChatLogMigrationNonCrashException("chat_logs recreateChatLogsTable success"), null, 2, null);
            C1555z.C.g(false);
        }
    }
}
