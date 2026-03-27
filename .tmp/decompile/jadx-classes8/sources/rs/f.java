package rs;

import Gs.a;
import com.kakao.talk.log.noncrash.DFMNonCrashException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: DrawerFeatureHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lrs/f;", "LGs/a;", "<init>", "()V", "", "initDrawerBackupDbSharedInstance", "stopDrawerBackupRestoreService", "initWarehouseInfoList", "", "isRunningChatBackupRestore", "()Z", "b", "Lkotlin/Lazy;", "()LGs/a;", "helper", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements a {
    public static final f a = new f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy helper = LazyKt__LazyJVMKt.b(new Function0() { // from class: rs.e
        public final Object invoke() {
            return f.c();
        }
    });
    public static final int c = 8;

    public static final a c() {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            Object objNewInstance = Class.forName("com.kakao.talk.drawer.util.DrawerAppHelper").newInstance();
            Intrinsics.h(objNewInstance, "null cannot be cast to non-null type com.kakao.talk.drawer.contract.util.IDrawerHelper");
            objB = Result.b((a) objNewInstance);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            InterfaceC1569i.a.a(C1560c.a.j(), new DFMNonCrashException("Couldn't load the DrawerAppHelper", thE), null, 2, null);
        }
        i iVar = new i();
        if (Result.g(objB)) {
            objB = iVar;
        }
        return (a) objB;
    }

    public final a b() {
        return (a) helper.getValue();
    }

    @Override // Gs.a
    public void initDrawerBackupDbSharedInstance() {
        b().initDrawerBackupDbSharedInstance();
    }

    @Override // Gs.a
    public void initWarehouseInfoList() {
        b().initWarehouseInfoList();
    }

    @Override // Gs.a
    public boolean isRunningChatBackupRestore() {
        return b().isRunningChatBackupRestore();
    }

    @Override // Gs.a
    public void stopDrawerBackupRestoreService() {
        b().stopDrawerBackupRestoreService();
    }
}
