package com.kakao.talk.database;

import V5.O;
import V5.y;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.kakao.talk.application.App;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.M;
import ry0.N;
import ry0.d0;
import ry0.i;
import uy0.g;
import uy0.h;

/* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/kakao/talk/database/MasterDatabaseCorruptionResetWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MasterDatabaseCorruptionResetWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/database/MasterDatabaseCorruptionResetWorker$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "replace", "", "d", "(Landroid/content/Context;Z)V", "c", "(Landroid/content/Context;)V", "a", "", "WORK_NAME", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$Companion$ensureResetScheduledIfCorrupted$1", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {143, 149}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C0297a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Context D;

            /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SafeCollector.common.kt */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0298a implements g<Boolean> {
                public final /* synthetic */ g C;

                /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @SourceDebugExtension
                public static final class C0299a<T> implements h {
                    public final /* synthetic */ h C;

                    /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$Companion$ensureResetScheduledIfCorrupted$1$invokeSuspend$$inlined$map$1$2", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {50}, m = "emit")
                    public static final class C0300a extends ContinuationImpl {
                        public /* synthetic */ Object C;
                        public int D;

                        public C0300a(Continuation continuation) {
                            super(continuation);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.C = obj;
                            this.D |= Integer.MIN_VALUE;
                            return C0299a.this.emit(null, this);
                        }
                    }

                    public C0299a(h hVar) {
                        this.C = hVar;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.Companion.C0297a.C0298a.C0299a.C0300a
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a$a$a r0 = (com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.Companion.C0297a.C0298a.C0299a.C0300a) r0
                            int r1 = r0.D
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.D = r1
                            goto L18
                        L13:
                            com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a$a$a r0 = new com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a$a$a
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.C
                            java.lang.Object r1 = rx0.a.f()
                            int r2 = r0.D
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.b(r6)
                            goto L71
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.b(r6)
                            uy0.h r4 = r4.C
                            java.util.List r5 = (java.util.List) r5
                            java.lang.Iterable r5 = (java.lang.Iterable) r5
                            boolean r6 = r5 instanceof java.util.Collection
                            r2 = 0
                            if (r6 == 0) goto L49
                            r6 = r5
                            java.util.Collection r6 = (java.util.Collection) r6
                            boolean r6 = r6.isEmpty()
                            if (r6 == 0) goto L49
                            goto L64
                        L49:
                            java.util.Iterator r5 = r5.iterator()
                        L4d:
                            boolean r6 = r5.hasNext()
                            if (r6 == 0) goto L64
                            java.lang.Object r6 = r5.next()
                            V5.N r6 = (V5.N) r6
                            V5.N$c r6 = r6.c()
                            boolean r6 = r6.isFinished()
                            if (r6 != 0) goto L4d
                            r2 = r3
                        L64:
                            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                            r0.D = r3
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L71
                            return r1
                        L71:
                            kotlin.Unit r4 = kotlin.Unit.a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.Companion.C0297a.C0298a.C0299a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                public C0298a(g gVar) {
                    this.C = gVar;
                }

                public Object collect(h hVar, Continuation continuation) {
                    Object objCollect = this.C.collect(new C0299a(hVar), continuation);
                    return objCollect == rx0.a.f() ? objCollect : Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0297a(Context context, Continuation<? super C0297a> continuation) {
                super(2, continuation);
                this.D = context;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0297a(this.D, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
            
                if (r5 == r0) goto L19;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r4.C
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.b(r5)
                    goto L5f
                L12:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1a:
                    kotlin.ResultKt.b(r5)
                    goto L38
                L1e:
                    kotlin.ResultKt.b(r5)
                    Xq.y2 r5 = Xq.y2.C
                    Xq.l1 r5 = r5.z()
                    Z40.a r5 = r5.y0()
                    uy0.g r5 = r5.invoke()
                    r4.C = r3
                    java.lang.Object r5 = uy0.i.G(r5, r4)
                    if (r5 != r0) goto L38
                    goto L5e
                L38:
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 != 0) goto L43
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                L43:
                    V5.O$a r5 = V5.O.a
                    android.content.Context r1 = r4.D
                    V5.O r5 = r5.a(r1)
                    java.lang.String r1 = "MasterDatabaseCorruptionResetWorker"
                    uy0.g r5 = r5.s(r1)
                    com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a r1 = new com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a$a$a
                    r1.<init>(r5)
                    r4.C = r2
                    java.lang.Object r5 = uy0.i.G(r1, r4)
                    if (r5 != r0) goto L5f
                L5e:
                    return r0
                L5f:
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 != 0) goto L6f
                    com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a r5 = com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.INSTANCE
                    android.content.Context r4 = r4.D
                    r0 = 0
                    r5.d(r4, r0)
                L6f:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.Companion.C0297a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, Context context, int i, Object obj) {
            if ((i & 1) != 0) {
                context = App.I.a();
            }
            companion.a(context);
        }

        public static /* synthetic */ void e(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            companion.d(context, z);
        }

        public final void a(Context context) {
            Intrinsics.j(context, "context");
            O.a.a(context).f("MasterDatabaseCorruptionResetWorker");
        }

        public final void c(Context context) {
            Intrinsics.j(context, "context");
            i.d(N.a(d0.b().plus(Y40.b.a())), (CoroutineContext) null, (ry0.O) null, new C0297a(context, null), 3, (Object) null);
        }

        public final void d(Context context, boolean replace) {
            Intrinsics.j(context, "context");
            O.a.a(context).k("MasterDatabaseCorruptionResetWorker", replace ? V5.i.REPLACE : V5.i.KEEP, new y.a(MasterDatabaseCorruptionResetWorker.class).m(5L, TimeUnit.DAYS).b());
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionResetWorker", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {118}, m = "doWork")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return MasterDatabaseCorruptionResetWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MasterDatabaseCorruptionResetWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.j(context, "appContext");
        Intrinsics.j(workerParameters, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.b
            if (r0 == 0) goto L13
            r0 = r5
            com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$b r0 = (com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$b r0 = new com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$b
            r0.<init>(r5)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r5 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            goto L4c
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            Xq.y2 r4 = Xq.y2.C     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            Xq.l1 r4 = r4.z()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            Z40.a r4 = r4.y0()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            r1 = 0
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r1)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            r0.E = r2     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            java.lang.Object r4 = r4.set(r1, r0)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            if (r4 != r5) goto L4c
            return r5
        L4c:
            androidx.work.c$a r4 = androidx.work.c.a.e()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            kotlin.jvm.internal.Intrinsics.g(r4)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5c
            return r4
        L54:
            androidx.work.c$a r4 = androidx.work.c.a.a()
            kotlin.jvm.internal.Intrinsics.g(r4)
            goto L63
        L5c:
            androidx.work.c$a r4 = androidx.work.c.a.d()
            kotlin.jvm.internal.Intrinsics.g(r4)
        L63:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
