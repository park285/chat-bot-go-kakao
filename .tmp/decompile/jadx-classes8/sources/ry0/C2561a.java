package ry0;

import IZ.W1;
import Yt.ExpiringMediaAlarmLog;
import Yt.ExpiringMediaFileItem;
import Yt.i;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import du.a;
import em.t;
import eu.ExpiringMediaAlarmItemUiState;
import eu.Info;
import eu.Preview;
import eu.Profile;
import eu.e;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1155g;
import ry0.C3127g;
import ry0.EnumC1925a;
import ry0.InterfaceC1576a;
import ry0.O;
import ry0.d0;
import uy0.B;
import uy0.C;
import uy0.I;
import uy0.M;
import uy0.Q;
import uy0.T;

/* JADX INFO: renamed from: gu.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR(\u0010!\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0#0\"8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R#\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0#0\"8\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b3\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010 R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u0002060\u001c8\u0006¢\u0006\f\n\u0004\b9\u0010 \u001a\u0004\b:\u0010;R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020>0\"8\u0006¢\u0006\f\n\u0004\bB\u0010%\u001a\u0004\bC\u0010'¨\u0006E"}, d2 = {"Lgu/a;", "Landroidx/lifecycle/i0;", "LZt/a;", "repository", "LrA/g;", "configRepository", "<init>", "(LZt/a;LrA/g;)V", "", "j2", "()V", "Leu/a;", "item", "d2", "(Leu/a;)V", "", "alarmLogId", "", "d", "e", "c2", "(JII)V", "k2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "LZt/a;", "D", "LrA/g;", "Luy0/C;", "Lkotlin/Function1;", "LYt/d;", "E", "Luy0/C;", "_recentAlarmLogFlowMapperForDebug", "Luy0/Q;", "", "F", "Luy0/Q;", "h2", "()Luy0/Q;", "recentAlarmLogsFlow", "Leu/d;", "G", "e2", "expiringMediaAlarmItemsUiState", "Luy0/B;", "Ldu/a;", "H", "Luy0/B;", "_uiEvent", "I", "i2", "()Luy0/B;", "uiEvent", "Leu/g;", "J", "_profileUiState", "K", "g2", "()Luy0/C;", "profileUiState", "Luy0/g;", "Leu/f;", "L", "Luy0/g;", "_infoUiState", "M", "f2", "infoUiState", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2561a extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final InterfaceC1576a repository;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final C3127g configRepository;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final C<Function1<ExpiringMediaAlarmLog, ExpiringMediaAlarmLog>> _recentAlarmLogFlowMapperForDebug;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Q<List<ExpiringMediaAlarmLog>> recentAlarmLogsFlow;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Q<List<ExpiringMediaAlarmItemUiState>> expiringMediaAlarmItemsUiState;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final B<a> _uiEvent;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final B<a> uiEvent;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final C<Profile> _profileUiState;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final C<Profile> profileUiState;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final uy0.g<Info> _infoUiState;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Q<Info> infoUiState;

    /* JADX INFO: renamed from: gu.a$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$1", f = "ExpiringMediaAlarmLogViewModel.kt", l = {92, 93, 94}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2561a.this.new M(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        
            if (r7.k2(r6) != r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.b(r7)
                goto L59
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                kotlin.ResultKt.b(r7)
                goto L4e
            L21:
                kotlin.ResultKt.b(r7)
                goto L37
            L25:
                kotlin.ResultKt.b(r7)
                gu.a r7 = ry0.C2561a.this
                Zt.a r7 = ry0.C2561a.a2(r7)
                r6.C = r4
                java.lang.Object r7 = r7.b(r4, r6)
                if (r7 != r0) goto L37
                goto L58
            L37:
                hp.L0$a r7 = ry0.AbstractC2608L0.INSTANCE
                uy0.C r7 = r7.c()
                long r4 = java.lang.System.currentTimeMillis()
                java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
                r6.C = r3
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L4e
                goto L58
            L4e:
                gu.a r7 = ry0.C2561a.this
                r6.C = r2
                java.lang.Object r6 = ry0.C2561a.b2(r7, r6)
                if (r6 != r0) goto L59
            L58:
                return r0
            L59:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2561a.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.a$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$2", f = "ExpiringMediaAlarmLogViewModel.kt", l = {100}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2562b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: gu.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "LYt/d;", "it", "", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$2$2", f = "ExpiringMediaAlarmLogViewModel.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C0361a extends SuspendLambda implements Function2<List<? extends ExpiringMediaAlarmLog>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;

            public C0361a(Continuation<? super C0361a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(List<ExpiringMediaAlarmLog> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0361a c0361a = new C0361a(continuation);
                c0361a.D = obj;
                return c0361a;
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                ExpiringMediaAlarmLog expiringMediaAlarmLog = (ExpiringMediaAlarmLog) CollectionsKt.last((List) this.D);
                List<Yt.f> listH = expiringMediaAlarmLog.h();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listH) {
                    if (obj2 instanceof i) {
                        arrayList.add(obj2);
                    }
                }
                List<Yt.f> listH2 = expiringMediaAlarmLog.h();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listH2) {
                    if (obj3 instanceof ExpiringMediaFileItem) {
                        arrayList2.add(obj3);
                    }
                }
                EnumC1925a.C072.action(0).f(w.n(new Pair[]{TuplesKt.a("dt", W1.a.a() ? "s" : "m"), TuplesKt.a("u", t.a().i().getDrawerUserInfo().b() ? "p" : "f"), TuplesKt.a("p", String.valueOf(arrayList.size())), TuplesKt.a("f", String.valueOf(arrayList2.size())), TuplesKt.a("N", String.valueOf(expiringMediaAlarmLog.getControlPolicy_n())), TuplesKt.a("H", String.valueOf(expiringMediaAlarmLog.getControlPolicy_h())), TuplesKt.a("D", String.valueOf(expiringMediaAlarmLog.getControlPolicy_d())), TuplesKt.a("E", String.valueOf(expiringMediaAlarmLog.getControlPolicy_e())), TuplesKt.a("M", String.valueOf(expiringMediaAlarmLog.getControlPolicy_m()))})).h();
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: gu.a$b$b */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements uy0.g<List<? extends ExpiringMediaAlarmLog>> {
            public final /* synthetic */ uy0.g C;

            /* JADX INFO: renamed from: gu.a$b$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0362a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: gu.a$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$2$invokeSuspend$$inlined$filter$1$2", f = "ExpiringMediaAlarmLogViewModel.kt", l = {50}, m = "emit")
                public static final class C0363a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0363a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0362a.this.emit(null, this);
                    }
                }

                public C0362a(uy0.h hVar) {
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
                        boolean r0 = r6 instanceof ry0.C2561a.C2562b.b.C0362a.C0363a
                        if (r0 == 0) goto L13
                        r0 = r6
                        gu.a$b$b$a$a r0 = (ry0.C2561a.C2562b.b.C0362a.C0363a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        gu.a$b$b$a$a r0 = new gu.a$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        r6 = r5
                        java.util.List r6 = (java.util.List) r6
                        java.util.Collection r6 = (java.util.Collection) r6
                        boolean r6 = r6.isEmpty()
                        if (r6 != 0) goto L4a
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C2561a.C2562b.b.C0362a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(uy0.g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0362a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public C2562b(Continuation<? super C2562b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2561a.this.new C2562b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = new b(C2561a.this.h2());
                C0361a c0361a = new C0361a(null);
                this.C = 1;
                if (uy0.i.l(bVar, c0361a, this) == objF) {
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

    /* JADX INFO: renamed from: gu.a$c */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LYt/d;", "it", "Leu/d;", "<anonymous>", "(LYt/d;)Leu/d;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$expiringMediaAlarmItemsUiState$1$1", f = "ExpiringMediaAlarmLogViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<ExpiringMediaAlarmLog, Continuation<? super ExpiringMediaAlarmItemUiState>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ExpiringMediaAlarmLog expiringMediaAlarmLog, Continuation<? super ExpiringMediaAlarmItemUiState> continuation) {
            return create(expiringMediaAlarmLog, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.D = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return e.d((ExpiringMediaAlarmLog) this.D);
        }
    }

    /* JADX INFO: renamed from: gu.a$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Long.valueOf(((ExpiringMediaAlarmItemUiState) t).getAlarmLogCreatedAt()), Long.valueOf(((ExpiringMediaAlarmItemUiState) t2).getAlarmLogCreatedAt()));
        }
    }

    /* JADX INFO: renamed from: gu.a$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$hideInfoVisibility$1", f = "ExpiringMediaAlarmLogViewModel.kt", l = {123}, m = "invokeSuspend")
    public static final class C2563e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C2563e(Continuation<? super C2563e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2563e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1155g c1155g = C1155g.C;
                this.C = 1;
                if (c1155g.G(false, this) == objF) {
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

    /* JADX INFO: renamed from: gu.a$f */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel", f = "ExpiringMediaAlarmLogViewModel.kt", l = {EnumC2825b.GCM_TAG_BITS_LENGTH, 130}, m = "loadConfig")
    public static final class f extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2561a.this.k2(this);
        }
    }

    /* JADX INFO: renamed from: gu.a$g */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g implements uy0.g<List<? extends ExpiringMediaAlarmItemUiState>> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: gu.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0364a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: gu.a$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$special$$inlined$map$1$2", f = "ExpiringMediaAlarmLogViewModel.kt", l = {52, 50}, m = "emit")
            public static final class C0365a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;
                public Object E;

                public C0365a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0364a.this.emit(null, this);
                }
            }

            public C0364a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
            
                if (r6.emit(r7, r0) == r1) goto L21;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof ry0.C2561a.g.C0364a.C0365a
                    if (r0 == 0) goto L13
                    r0 = r8
                    gu.a$g$a$a r0 = (ry0.C2561a.g.C0364a.C0365a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    gu.a$g$a$a r0 = new gu.a$g$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L3d
                    if (r2 == r5) goto L35
                    if (r2 != r4) goto L2d
                    kotlin.ResultKt.b(r8)
                    goto L6c
                L2d:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L35:
                    java.lang.Object r6 = r0.E
                    uy0.h r6 = (uy0.h) r6
                    kotlin.ResultKt.b(r8)
                    goto L56
                L3d:
                    kotlin.ResultKt.b(r8)
                    uy0.h r6 = r6.C
                    java.util.List r7 = (java.util.List) r7
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    gu.a$c r8 = new gu.a$c
                    r8.<init>(r3)
                    r0.E = r6
                    r0.D = r5
                    java.lang.Object r8 = Y40.a.a(r7, r8, r0)
                    if (r8 != r1) goto L56
                    goto L6b
                L56:
                    java.lang.Iterable r8 = (java.lang.Iterable) r8
                    gu.a$d r7 = new gu.a$d
                    r7.<init>()
                    java.util.List r7 = kotlin.collections.CollectionsKt.sortedWith(r8, r7)
                    r0.E = r3
                    r0.D = r4
                    java.lang.Object r6 = r6.emit(r7, r0)
                    if (r6 != r1) goto L6c
                L6b:
                    return r1
                L6c:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2561a.g.C0364a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0364a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: gu.a$h */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class h implements uy0.g<Info> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: gu.a$h$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0366a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: gu.a$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaAlarmLogViewModel$special$$inlined$map$2$2", f = "ExpiringMediaAlarmLogViewModel.kt", l = {50}, m = "emit")
            public static final class C0367a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0367a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0366a.this.emit(null, this);
                }
            }

            public C0366a(uy0.h hVar) {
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
                    boolean r0 = r6 instanceof ry0.C2561a.h.C0366a.C0367a
                    if (r0 == 0) goto L13
                    r0 = r6
                    gu.a$h$a$a r0 = (ry0.C2561a.h.C0366a.C0367a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    gu.a$h$a$a r0 = new gu.a$h$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4e
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    eu.f r6 = new eu.f
                    if (r5 == 0) goto L41
                    boolean r5 = r5.booleanValue()
                    goto L42
                L41:
                    r5 = r3
                L42:
                    r6.<init>(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L4e
                    return r1
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2561a.h.C0366a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public h(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0366a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public C2561a(InterfaceC1576a interfaceC1576a, C3127g c3127g) {
        Intrinsics.j(interfaceC1576a, "repository");
        Intrinsics.j(c3127g, "configRepository");
        this.repository = interfaceC1576a;
        this.configRepository = c3127g;
        this._recentAlarmLogFlowMapperForDebug = T.a((Object) null);
        uy0.g<List<ExpiringMediaAlarmLog>> gVarC = interfaceC1576a.c();
        ry0.M mA = j0.a(this);
        M.a aVar = uy0.M.a;
        Q<List<ExpiringMediaAlarmLog>> qR0 = uy0.i.r0(gVarC, mA, M.a.b(aVar, 5000L, 0L, 2, (Object) null), CollectionsKt.emptyList());
        this.recentAlarmLogsFlow = qR0;
        this.expiringMediaAlarmItemsUiState = uy0.i.r0(uy0.i.V(new g(qR0), d0.b()), j0.a(this), M.a.b(aVar, 5000L, 0L, 2, (Object) null), CollectionsKt.emptyList());
        B<a> b = I.b(0, 1, ty0.a.DROP_OLDEST, 1, (Object) null);
        this._uiEvent = b;
        this.uiEvent = b;
        C<Profile> cA = T.a(Profile.INSTANCE.a());
        this._profileUiState = cA;
        this.profileUiState = cA;
        h hVar = new h(C1155g.C.l());
        this._infoUiState = hVar;
        this.infoUiState = uy0.i.r0(hVar, j0.a(this), M.a.b(aVar, 5000L, 0L, 2, (Object) null), new Info(true));
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2562b(null), 3, (Object) null);
    }

    public final void d2(Preview item) {
        Intrinsics.j(item, "item");
    }

    public final Q<List<ExpiringMediaAlarmItemUiState>> e2() {
        return this.expiringMediaAlarmItemsUiState;
    }

    public final Q<Info> f2() {
        return this.infoUiState;
    }

    public final C<Profile> g2() {
        return this.profileUiState;
    }

    public final Q<List<ExpiringMediaAlarmLog>> h2() {
        return this.recentAlarmLogsFlow;
    }

    public final B<a> i2() {
        return this.uiEvent;
    }

    public final void j2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2563e(null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r5.emit(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k2(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) throws kotlinx.serialization.SerializationException {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ry0.C2561a.f
            if (r0 == 0) goto L13
            r0 = r6
            gu.a$f r0 = (ry0.C2561a.f) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            gu.a$f r0 = new gu.a$f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r6)
            goto L67
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.C
            gu.a r5 = (ry0.C2561a) r5
            kotlin.ResultKt.b(r6)
            goto L4e
        L3c:
            kotlin.ResultKt.b(r6)
            rA.g r6 = r5.configRepository
            rA.h$a r2 = ry0.AbstractC3128h.a.d
            r0.C = r5
            r0.F = r4
            java.lang.Object r6 = r6.l(r2, r0)
            if (r6 != r1) goto L4e
            goto L66
        L4e:
            com.kakao.talk.featureconfig.model.ExpiringMediaConfig r6 = (com.kakao.talk.featureconfig.model.ExpiringMediaConfig) r6
            eu.g r2 = new eu.g
            java.lang.String r6 = r6.e()
            r2.<init>(r6)
            uy0.C<eu.g> r5 = r5._profileUiState
            r6 = 0
            r0.C = r6
            r0.F = r3
            java.lang.Object r5 = r5.emit(r2, r0)
            if (r5 != r1) goto L67
        L66:
            return r1
        L67:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2561a.k2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c2(long alarmLogId, int d2, int e) {
    }
}
