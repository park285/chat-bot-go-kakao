package ry0;

import C2.d;
import D2.b;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.s;
import com.kakao.talk.core.loco.LocoPingBroadcastReceiver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kq.Response;
import rx0.a;
import ry0.K;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: Xp.A, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoPing.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0011B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R#\u0010\u0019\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LXp/A;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "wakeUp", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/time/Duration;", "triggerAt", "j", "(J)V", "h", "()V", "a", "Landroid/content/Context;", "b", "Lkotlin/jvm/functions/Function0;", "Landroid/app/PendingIntent;", "kotlin.jvm.PlatformType", "c", "Lkotlin/Lazy;", "f", "()Landroid/app/PendingIntent;", "pendingIntent", "Lry0/M;", "d", "Lry0/M;", "scope", "Landroid/app/AlarmManager;", "e", "()Landroid/app/AlarmManager;", "alarmManager", "g", "()J", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1280A {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function0<Unit> wakeUp;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy pendingIntent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ry0.M scope;

    /* JADX INFO: renamed from: Xp.A$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: LocoPing.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoPing$1$1", f = "LocoPing.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1280A.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C1280A.k(C1280A.this, 0L, 1, null);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Xp.A$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: LocoPing.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoPing$invoke$1", f = "LocoPing.kt", l = {}, m = "invokeSuspend")
    public static final class C1281c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C1281c(Continuation<? super C1281c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1280A.this.new C1281c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (C1298d.b.h0() == null) {
                C1280A.this.wakeUp.invoke();
                Unit unit = Unit.a;
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C1280A(Context context, Function0<Unit> function0) {
        Intrinsics.j(context, "context");
        Intrinsics.j(function0, "wakeUp");
        this.context = context;
        this.wakeUp = function0;
        this.pendingIntent = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xp.y
            public final Object invoke() {
                return C1280A.i(this.C);
            }
        });
        this.scope = N.a(K.j0(d0.a(), 1, (String) null, 2, (Object) null));
        if (C1282B.a.getAndSet(this) != null) {
            throw new IllegalStateException("Check failed.");
        }
        C1298d.b.h(new InterfaceC1291K() { // from class: Xp.z
            @Override // ry0.InterfaceC1291K
            public final Response b(Response response) {
                return C1280A.c(this.a, response);
            }
        });
    }

    public static final Response c(C1280A c1280a, Response response) {
        Intrinsics.j(response, "it");
        i.d(c1280a.scope, (CoroutineContext) null, (O) null, c1280a.new M(null), 3, (Object) null);
        return response;
    }

    public static final PendingIntent i(C1280A c1280a) {
        Intent action = new Intent(c1280a.context, (Class<?>) LocoPingBroadcastReceiver.class).setAction("com.kakao.talk.core.loco.intent.action.ACTION_PING");
        Intrinsics.i(action, "setAction(...)");
        return PendingIntent.getBroadcast(c1280a.context, 1132982, action, 67108864);
    }

    public static /* synthetic */ void k(C1280A c1280a, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = c1280a.g();
        }
        c1280a.j(j);
    }

    public final AlarmManager e() {
        Object systemService = b.getSystemService(this.context, AlarmManager.class);
        if (systemService != null) {
            return (AlarmManager) systemService;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final PendingIntent f() {
        return (PendingIntent) this.pendingIntent.getValue();
    }

    public final long g() {
        boolean zI = h50.b.a.i();
        boolean zIsAtLeast = ProcessLifecycleOwner.K.a().getLifecycle().d().isAtLeast(s.b.RESUMED);
        Duration.Companion companion = Duration.D;
        return Duration.N(DurationKt.t(System.currentTimeMillis(), DurationUnit.MILLISECONDS), DurationKt.s((zI && zIsAtLeast) ? C1298d.b.B().getConnInfoForWifi().getFgPingItv() : (!zI || zIsAtLeast) ? (zI || !zIsAtLeast) ? C1298d.b.B().getConnInfoForCellular().getBgPingItv() : C1298d.b.B().getConnInfoForCellular().getFgPingItv() : C1298d.b.B().getConnInfoForWifi().getBgPingItv(), DurationUnit.SECONDS));
    }

    public final void h() {
        i.d(this.scope, Y40.b.a(), (O) null, new C1281c(null), 2, (Object) null);
    }

    public final void j(long triggerAt) {
        try {
            if (d.a(e())) {
                d.c(e(), 0, Duration.r(triggerAt), f());
            } else {
                d.b(e(), 0, Duration.r(triggerAt), f());
            }
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }
}
