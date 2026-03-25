package ry0;

import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import qP.d;
import rx0.a;
import ry0.C1155g;
import ry0.C3127g;
import ry0.EnumC1925a;
import ry0.InterfaceC1576a;
import ry0.O;
import uy0.C;
import uy0.Q;
import uy0.T;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: gu.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lgu/d;", "Landroidx/lifecycle/i0;", "LZt/a;", "repository", "LrA/g;", "configRepository", "<init>", "(LZt/a;LrA/g;)V", "", "e2", "()V", "d2", "C", "LZt/a;", "D", "LrA/g;", "Luy0/C;", "Lgu/c;", "E", "Luy0/C;", "_uiState", "Luy0/Q;", "F", "Luy0/Q;", "getUiState", "()Luy0/Q;", "uiState", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2566d extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final InterfaceC1576a repository;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final C3127g configRepository;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final C<ExpiringMediaMenuUiState> _uiState;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Q<ExpiringMediaMenuUiState> uiState;

    /* JADX INFO: renamed from: gu.d$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaMenuViewModel$1", f = "ExpiringMediaMenuViewModel.kt", l = {41, 42, 44}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;

        /* JADX INFO: renamed from: gu.d$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "LqP/d;", "<anonymous>", "(Lry0/M;)LqP/d;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaMenuViewModel$1$myMainProfile$1", f = "ExpiringMediaMenuViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0368a extends SuspendLambda implements Function2<ry0.M, Continuation<? super d>, Object> {
            public int C;

            public C0368a(Continuation<? super C0368a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0368a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return com.kakao.talk.myprofile.data.a.a.h();
            }

            public final Object invoke(ry0.M m, Continuation<? super d> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2566d.this.new M(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0097, code lost:
        
            if (r2.emit(r3, r13) != r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws kotlinx.serialization.SerializationException {
            /*
                r13 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r13.D
                r2 = 2
                r3 = 1
                r4 = 3
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L27
                if (r1 == r2) goto L1f
                if (r1 != r4) goto L17
                kotlin.ResultKt.b(r14)
                goto L9a
            L17:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1f:
                java.lang.Object r1 = r13.C
                qP.d r1 = (qP.d) r1
                kotlin.ResultKt.b(r14)
                goto L56
            L27:
                kotlin.ResultKt.b(r14)
                goto L40
            L2b:
                kotlin.ResultKt.b(r14)
                ry0.K r14 = ry0.d0.b()
                gu.d$a$a r1 = new gu.d$a$a
                r1.<init>(r5)
                r13.D = r3
                java.lang.Object r14 = ry0.i.g(r14, r1, r13)
                if (r14 != r0) goto L40
                goto L99
            L40:
                r1 = r14
                qP.d r1 = (qP.d) r1
                gu.d r14 = ry0.C2566d.this
                rA.g r14 = ry0.C2566d.a2(r14)
                rA.h$a r3 = ry0.AbstractC3128h.a.d
                r13.C = r1
                r13.D = r2
                java.lang.Object r14 = r14.l(r3, r13)
                if (r14 != r0) goto L56
                goto L99
            L56:
                com.kakao.talk.featureconfig.model.ExpiringMediaConfig r14 = (com.kakao.talk.featureconfig.model.ExpiringMediaConfig) r14
                gu.d r2 = ry0.C2566d.this
                uy0.C r2 = ry0.C2566d.c2(r2)
                gu.c r3 = new gu.c
                java.lang.String r14 = r14.e()
                java.lang.String r9 = r1.k()
                Kp.b r6 = Kp.b.a
                Rq.b r6 = ry0.C0989d.a(r6)
                long r7 = r6.getUserId()
                java.lang.String r10 = r1.f()
                Xf.e0$b r11 = new Xf.e0$b
                r1 = 0
                r11.<init>(r1, r5, r4, r5)
                Xf.P r6 = new Xf.P
                r12 = 0
                r6.<init>(r7, r9, r10, r11, r12)
                Vt.g r1 = ry0.C1155g.C
                uy0.g r1 = r1.i()
                uy0.g r1 = uy0.i.F(r1)
                r3.<init>(r14, r6, r1)
                r13.C = r5
                r13.D = r4
                java.lang.Object r13 = r2.emit(r3, r13)
                if (r13 != r0) goto L9a
            L99:
                return r0
            L9a:
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2566d.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.d$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaMenuViewModel$2", f = "ExpiringMediaMenuViewModel.kt", l = {61}, m = "invokeSuspend")
    public static final class C2567b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: gu.d$b$a */
        /* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaMenuViewModel$2$1", f = "ExpiringMediaMenuViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            public int C;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return create(bool, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                EnumC1925a.C075.action(1).h();
                return Unit.a;
            }
        }

        public C2567b(Continuation<? super C2567b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2567b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                EnumC1925a.C075.action(0).h();
                g<Boolean> gVarI = C1155g.C.i();
                a aVar = new a(null);
                this.C = 1;
                if (i.l(gVarI, aVar, this) == objF) {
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

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.d$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaMenuViewModel$deleteAllAlarmLogs$1", f = "ExpiringMediaMenuViewModel.kt", l = {73}, m = "invokeSuspend")
    public static final class C2568c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C2568c(Continuation<? super C2568c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2566d.this.new C2568c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                InterfaceC1576a interfaceC1576a = C2566d.this.repository;
                this.C = 1;
                if (interfaceC1576a.d(this) == objF) {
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

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.d$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaMenuViewModel$updateReadClear$1", f = "ExpiringMediaMenuViewModel.kt", l = {67}, m = "invokeSuspend")
    public static final class C2569d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C2569d(Continuation<? super C2569d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2566d.this.new C2569d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                InterfaceC1576a interfaceC1576a = C2566d.this.repository;
                this.C = 1;
                if (interfaceC1576a.b(false, this) == objF) {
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

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C2566d(InterfaceC1576a interfaceC1576a, C3127g c3127g) {
        Intrinsics.j(interfaceC1576a, "repository");
        Intrinsics.j(c3127g, "configRepository");
        this.repository = interfaceC1576a;
        this.configRepository = c3127g;
        C<ExpiringMediaMenuUiState> cA = T.a((Object) null);
        this._uiState = cA;
        this.uiState = i.d(cA);
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2567b(null), 3, (Object) null);
    }

    public final void d2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2568c(null), 3, (Object) null);
    }

    public final void e2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2569d(null), 3, (Object) null);
    }

    public final Q<ExpiringMediaMenuUiState> getUiState() {
        return this.uiState;
    }
}
