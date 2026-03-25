package ry0;

import Kp.b;
import Mz0.k;
import Op.c;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.kakao.talk.application.App;
import java.io.File;
import java.io.FileFilter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C0989d;
import ry0.C1421H;

/* JADX INFO: renamed from: Yr.F, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MasterDatabaseBackupWorkManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ'\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\t*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LYr/F;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "Ljava/io/File;", "m", "(Landroid/content/Context;)Ljava/io/File;", "", "f", "(Landroid/content/Context;)V", "", "days", "j", "(Landroid/content/Context;J)Ljava/io/File;", "e", "dir", "", "hashedCurrentUserId", "Ljava/time/LocalDate;", "today", "h", "(Ljava/io/File;Ljava/lang/String;Ljava/time/LocalDate;)V", "Landroid/database/sqlite/SQLiteDatabase;", "d", "(Landroid/database/sqlite/SQLiteDatabase;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1415F {
    public static final C1415F a = new C1415F();

    public static final boolean g(File file) {
        C1421H c1421h = C1421H.a;
        String name = file.getName();
        Intrinsics.i(name, "getName(...)");
        return c1421h.c(name);
    }

    public static final boolean i(File file) {
        C1421H c1421h = C1421H.a;
        String name = file.getName();
        Intrinsics.i(name, "getName(...)");
        return c1421h.c(name);
    }

    public static /* synthetic */ File k(C1415F c1415f, Context context, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            context = App.I.a();
        }
        if ((i & 2) != 0) {
            j = 3;
        }
        return c1415f.j(context, j);
    }

    public static final boolean l(File file) {
        C1421H c1421h = C1421H.a;
        String name = file.getName();
        Intrinsics.i(name, "getName(...)");
        return c1421h.e(name);
    }

    public static /* synthetic */ File n(C1415F c1415f, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = App.I.a();
        }
        return c1415f.m(context);
    }

    public final void d(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA wal_checkpoint(FULL)", null);
        try {
            Unit unit = Unit.a;
            CloseableKt.a(cursorRawQuery, (Throwable) null);
        } finally {
        }
    }

    public final File e(Context appContext) {
        File databasePath = appContext.getDatabasePath("KakaoTalk.db");
        Intrinsics.i(databasePath, "getDatabasePath(...)");
        return databasePath;
    }

    public final void f(Context appContext) {
        File[] fileArrListFiles;
        Intrinsics.j(appContext, "appContext");
        File parentFile = e(appContext).getParentFile();
        if (parentFile == null || (fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: Yr.C
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return C1415F.g(file);
            }
        })) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            k.n(file);
        }
    }

    public final void h(File dir, String hashedCurrentUserId, LocalDate today) {
        File[] fileArrListFiles = dir.listFiles(new FileFilter() { // from class: Yr.E
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return C1415F.i(file);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                C1421H c1421h = C1421H.a;
                String name = file.getName();
                Intrinsics.i(name, "getName(...)");
                if (c1421h.g(name, hashedCurrentUserId, today)) {
                    k.n(file);
                }
            }
        }
    }

    public final File j(Context appContext, long days) {
        Intrinsics.j(appContext, "appContext");
        File parentFile = e(appContext).getParentFile();
        Object next = null;
        if (parentFile == null) {
            return null;
        }
        LocalDate localDateNow = LocalDate.now();
        String strB = C1421H.a.a.b(C0989d.a(b.a).getUserId());
        File[] fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: Yr.D
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return C1415F.l(file);
            }
        });
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            File file = fileArrListFiles[i];
            C1421H c1421h = C1421H.a;
            Intrinsics.g(file);
            Intrinsics.g(localDateNow);
            long j = days;
            if (c1421h.k(file, strB, localDateNow, j)) {
                arrayList.add(file);
            }
            i++;
            days = j;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String name = ((File) next).getName();
                do {
                    Object next2 = it.next();
                    String name2 = ((File) next2).getName();
                    if (name.compareTo(name2) < 0) {
                        next = next2;
                        name = name2;
                    }
                } while (it.hasNext());
            }
        }
        return (File) next;
    }

    public final File m(Context appContext) {
        File fileE;
        File parentFile;
        Intrinsics.j(appContext, "appContext");
        C1421H c1421h = C1421H.a;
        if (c1421h.i() || (parentFile = (fileE = e(appContext)).getParentFile()) == null) {
            return null;
        }
        LocalDate localDateNow = LocalDate.now();
        String strB = C1421H.a.a.b(C0989d.a(b.a).getUserId());
        Intrinsics.g(localDateNow);
        h(parentFile, strB, localDateNow);
        if (!c1421h.d() || c1421h.f() || !c1421h.a(fileE)) {
            return null;
        }
        File file = new File(parentFile, c1421h.b(strB, localDateNow));
        if (file.exists()) {
            return file;
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(fileE.getAbsolutePath(), null, 0);
        try {
            C1415F c1415f = a;
            Intrinsics.g(sQLiteDatabaseOpenDatabase);
            c1415f.d(sQLiteDatabaseOpenDatabase);
            Unit unit = Unit.a;
            CloseableKt.a(sQLiteDatabaseOpenDatabase, (Throwable) null);
            f.u(fileE, file, false, c.OPENLINK_ILLEGAL_BLIND);
            return file;
        } finally {
        }
    }
}
