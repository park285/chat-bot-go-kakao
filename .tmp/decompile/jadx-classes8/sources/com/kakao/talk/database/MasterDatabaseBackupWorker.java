package com.kakao.talk.database;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1415F;

/* JADX INFO: compiled from: MasterDatabaseBackupWorkManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/database/MasterDatabaseBackupWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MasterDatabaseBackupWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MasterDatabaseBackupWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.j(context, "appContext");
        Intrinsics.j(workerParameters, "params");
    }

    public Object doWork(Continuation<? super c.a> continuation) {
        try {
            C1415F c1415f = C1415F.a;
            Context applicationContext = getApplicationContext();
            Intrinsics.i(applicationContext, "getApplicationContext(...)");
            c1415f.m(applicationContext);
            c.a aVarE = c.a.e();
            Intrinsics.g(aVarE);
            return aVarE;
        } catch (IOException unused) {
            c.a aVarD = c.a.d();
            Intrinsics.g(aVarD);
            return aVarD;
        } catch (Throwable unused2) {
            c.a aVarA = c.a.a();
            Intrinsics.g(aVarA);
            return aVarA;
        }
    }
}
