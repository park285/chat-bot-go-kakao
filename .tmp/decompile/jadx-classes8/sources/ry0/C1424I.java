package ry0;

import V5.F;
import V5.O;
import V5.d;
import V5.h;
import android.content.Context;
import com.kakao.talk.database.MasterDatabaseBackupWorker;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Yr.I, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MasterDatabaseBackupWorkManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LYr/I;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1424I {
    public static final C1424I a = new C1424I();

    public final void a(Context context) {
        Intrinsics.j(context, "context");
        if (C1421H.a.f()) {
            return;
        }
        O.a.a(context).j("MasterDatabaseBackup", h.KEEP, new F.a(MasterDatabaseBackupWorker.class, 1L, TimeUnit.DAYS).k(new d.a().e(true).a()).b());
    }
}
