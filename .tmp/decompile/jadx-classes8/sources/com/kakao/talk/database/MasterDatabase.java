package com.kakao.talk.database;

import Y40.b;
import android.content.Context;
import as.AbstractC1628c;
import as.AbstractC1644k;
import as.C0;
import as.InterfaceC1690p0;
import as.InterfaceC1691q;
import as.InterfaceC1694s;
import as.InterfaceC1696u;
import as.Q0;
import com.kakao.talk.application.App;
import com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1479a1;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import s5.r;
import s5.s;
import z5.g;

/* JADX INFO: compiled from: MasterDatabase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/database/MasterDatabase;", "Ls5/s;", "<init>", "()V", "Las/c;", "O", "()Las/c;", "Las/k;", "P", "()Las/k;", "Las/u;", "S", "()Las/u;", "Las/q;", "Q", "()Las/q;", "Las/Q0;", "V", "()Las/Q0;", "Las/p0;", "T", "()Las/p0;", "Las/C0;", "U", "()Las/C0;", "Las/s;", "R", "()Las/s;", "o", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MasterDatabase extends s {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static volatile MasterDatabase p;

    /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabase$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MasterDatabase.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/talk/database/MasterDatabase$a;", "", "<init>", "()V", "Lcom/kakao/talk/database/MasterDatabase;", "c", "()Lcom/kakao/talk/database/MasterDatabase;", "", "d", "b", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)Lcom/kakao/talk/database/MasterDatabase;", "", "DATABASE_NAME", "Ljava/lang/String;", "", "DATABASE_VERSION", "I", "instance", "Lcom/kakao/talk/database/MasterDatabase;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabase$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MasterDatabase.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/database/MasterDatabase$a$a", "Ls5/s$b;", "Lz5/g;", "db", "", "c", "(Lz5/g;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0294a extends s.b {
            public final /* synthetic */ Context a;

            /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabase$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MasterDatabase.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.database.MasterDatabase$Companion$buildDatabase$1$onOpen$1", f = "MasterDatabase.kt", l = {86}, m = "invokeSuspend")
            public static final class C0295a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ Context D;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0295a(Context context, Continuation<? super C0295a> continuation) {
                    super(2, continuation);
                    this.D = context;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0295a(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        MasterDatabaseCorruptionDetectorWorker.Companion aVar = MasterDatabaseCorruptionDetectorWorker.INSTANCE;
                        Context applicationContext = this.D.getApplicationContext();
                        Intrinsics.i(applicationContext, "getApplicationContext(...)");
                        this.C = 1;
                        if (aVar.e(applicationContext, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    return Unit.a;
                }

                public final Object invoke(M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            public C0294a(Context context) {
                this.a = context;
            }

            public void c(g db) {
                Intrinsics.j(db, "db");
                db.X3("PRAGMA secure_delete=true").close();
                i.d(N.a(d0.b().plus(b.a())), (CoroutineContext) null, (O) null, new C0295a(this.a, null), 3, (Object) null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MasterDatabase a(Context context) {
            a aVar = a.a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "getApplicationContext(...)");
            s.a aVarA = r.a(applicationContext, MasterDatabase.class, "KakaoTalk.db").a(new C0294a(context));
            t5.b[] bVarArrK1 = C1479a1.a.k1();
            return (MasterDatabase) aVar.e(aVarA.b((t5.b[]) Arrays.copyOf(bVarArrK1, bVarArrK1.length)).c().g(s.d.WRITE_AHEAD_LOGGING)).d();
        }

        public final void b() {
            MasterDatabase masterDatabase;
            synchronized (this) {
                try {
                    MasterDatabase masterDatabase2 = MasterDatabase.p;
                    if (masterDatabase2 != null && masterDatabase2.D() && (masterDatabase = MasterDatabase.p) != null) {
                        masterDatabase.i();
                    }
                    MasterDatabase.p = null;
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @JvmStatic
        public final MasterDatabase c() {
            MasterDatabase masterDatabaseA;
            MasterDatabase masterDatabase = MasterDatabase.p;
            if (masterDatabase != null) {
                return masterDatabase;
            }
            synchronized (this) {
                masterDatabaseA = MasterDatabase.p;
                if (masterDatabaseA == null) {
                    masterDatabaseA = MasterDatabase.INSTANCE.a(App.I.a());
                    MasterDatabase.p = masterDatabaseA;
                }
            }
            return masterDatabaseA;
        }

        public final void d() {
            c().r().getWritableDatabase().j2("ANALYZE");
        }

        public Companion() {
        }
    }

    public abstract AbstractC1628c O();

    public abstract AbstractC1644k P();

    public abstract InterfaceC1691q Q();

    public abstract InterfaceC1694s R();

    public abstract InterfaceC1696u S();

    public abstract InterfaceC1690p0 T();

    public abstract C0 U();

    public abstract Q0 V();
}
