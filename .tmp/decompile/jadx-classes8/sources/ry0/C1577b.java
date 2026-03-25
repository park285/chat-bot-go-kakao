package ry0;

import Wt.a;
import Yt.CreateExpiringMediaItemParams;
import Yt.ExpiringMediaAlarmLog;
import as.AbstractC1644k;
import as.S;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.db.model.chatlog.c;
import cs.C1916c;
import cs.l;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C3122b;
import ry0.C3127g;
import ry0.d0;

/* JADX INFO: renamed from: Zt.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001*B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\u0006\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0017H\u0096@¢\u0006\u0004\b \u0010\u001cJ\u0010\u0010!\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b!\u0010\u001cJ\u0014\u0010#\u001a\u00020\n*\u00020\"H\u0082@¢\u0006\u0004\b#\u0010$J,\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010'0&2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH\u0082@¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.¨\u00060"}, d2 = {"LZt/b;", "LZt/a;", "LWt/a;", "dataSource", "LrA/g;", "configRepository", "<init>", "(LWt/a;LrA/g;)V", "Luy0/g;", "", "LYt/d;", "c", "()Luy0/g;", "", "o", "", "id", "g", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createdAt", "LYt/a;", "paramsList", "maxLimit", "", "e", "(JLjava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "b", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "m", "Las/S;", "n", "(Las/S;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatLogIds", "", "Lcom/kakao/talk/db/model/chatlog/c;", "k", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "LWt/a;", "LrA/g;", "Las/k;", "Las/k;", "dao", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1577b implements InterfaceC1576a {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a dataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C3127g configRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AbstractC1644k dao;

    /* JADX INFO: renamed from: Zt.b$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "LYt/d;", "<anonymous>", "(Lry0/M;)LYt/d;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl$getAlarmLog$2", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {61, 62}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super ExpiringMediaAlarmLog>, Object> {
        public int C;
        public final /* synthetic */ long E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(long j, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1577b.this.new M(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                a aVar = C1577b.this.dataSource;
                long j = this.E;
                this.C = 1;
                obj = aVar.c(j, this);
                if (obj != objF) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            C1577b c1577b = C1577b.this;
            this.C = 2;
            Object objN = c1577b.n((S) obj, this);
            return objN == objF ? objF : objN;
        }

        public final Object invoke(ry0.M m, Continuation<? super ExpiringMediaAlarmLog> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Zt.b$c */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {73, 73}, m = "getChatLogMap")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public int G;
        public /* synthetic */ Object H;
        public int J;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return C1577b.this.k(null, this);
        }
    }

    /* JADX INFO: renamed from: Zt.b$d */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends AdaptedFunctionReference implements Function2<C1916c, Continuation<? super com.kakao.talk.db.model.chatlog.c>, Object>, SuspendFunction {
        public d(Object obj) {
            super(2, obj, c.Companion.class, "newInstance", "newInstance(Lcom/kakao/talk/database/entity/ChatLogEntity;)Lcom/kakao/talk/db/model/chatlog/ChatLog;", 4);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C1916c c1916c, Continuation<? super com.kakao.talk.db.model.chatlog.c> continuation) {
            return C1577b.l((c.Companion) ((AdaptedFunctionReference) this).receiver, c1916c, continuation);
        }
    }

    /* JADX INFO: renamed from: Zt.b$e */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {95, 107}, m = "insertExpiringMedias")
    public static final class e extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public int F;
        public /* synthetic */ Object G;
        public int I;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C1577b.this.e(0L, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: Zt.b$f */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl$insertExpiringMedias$2", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {108, 113, 118}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public long C;
        public Object D;
        public Object E;
        public int F;
        public final /* synthetic */ l H;
        public final /* synthetic */ List<CreateExpiringMediaItemParams> I;
        public final /* synthetic */ int J;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(l lVar, List<CreateExpiringMediaItemParams> list, int i, Continuation<? super f> continuation) {
            super(1, continuation);
            this.H = lVar;
            this.I = list;
            this.J = i;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C1577b.this.new f(this.H, this.I, this.J, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            if (r9 == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0090, code lost:
        
            if (r9.b(r1, r8) == r0) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x007d A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r8.F
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L30
                if (r1 == r4) goto L2c
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.b(r9)
                goto L93
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1e:
                long r4 = r8.C
                java.lang.Object r1 = r8.E
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r6 = r8.D
                Zt.b r6 = (ry0.C1577b) r6
                kotlin.ResultKt.b(r9)
                goto L5e
            L2c:
                kotlin.ResultKt.b(r9)
                goto L44
            L30:
                kotlin.ResultKt.b(r9)
                Zt.b r9 = ry0.C1577b.this
                Wt.a r9 = ry0.C1577b.i(r9)
                cs.l r1 = r8.H
                r8.F = r4
                java.lang.Object r9 = r9.f(r1, r8)
                if (r9 != r0) goto L44
                goto L92
            L44:
                java.lang.Number r9 = (java.lang.Number) r9
                long r4 = r9.longValue()
                java.util.List<Yt.a> r9 = r8.I
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                r1 = 500(0x1f4, float:7.0E-43)
                java.util.List r9 = kotlin.collections.CollectionsKt.chunked(r9, r1)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                Zt.b r1 = ry0.C1577b.this
                java.util.Iterator r9 = r9.iterator()
                r6 = r1
                r1 = r9
            L5e:
                boolean r9 = r1.hasNext()
                if (r9 == 0) goto L7d
                java.lang.Object r9 = r1.next()
                java.util.List r9 = (java.util.List) r9
                Wt.a r7 = ry0.C1577b.i(r6)
                r8.D = r6
                r8.E = r1
                r8.C = r4
                r8.F = r3
                java.lang.Object r9 = r7.g(r4, r9, r8)
                if (r9 != r0) goto L5e
                goto L92
            L7d:
                Zt.b r9 = ry0.C1577b.this
                Wt.a r9 = ry0.C1577b.i(r9)
                int r1 = r8.J
                r3 = 0
                r8.D = r3
                r8.E = r3
                r8.F = r2
                java.lang.Object r8 = r9.b(r1, r8)
                if (r8 != r0) goto L93
            L92:
                return r0
            L93:
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C1577b.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Zt.b$g */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g implements uy0.g<List<? extends ExpiringMediaAlarmLog>> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ C1577b D;

        /* JADX INFO: renamed from: Zt.b$g$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ C1577b D;

            /* JADX INFO: renamed from: Zt.b$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl$recentAlarmLogsFlow$$inlined$map$1$2", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {51, 50}, m = "emit")
            public static final class C0201a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;
                public Object E;

                public C0201a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar, C1577b c1577b) {
                this.C = hVar;
                this.D = c1577b;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
            
                if (r7.emit(r9, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof ry0.C1577b.g.a.C0201a
                    if (r0 == 0) goto L13
                    r0 = r9
                    Zt.b$g$a$a r0 = (ry0.C1577b.g.a.C0201a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Zt.b$g$a$a r0 = new Zt.b$g$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L3d
                    if (r2 == r5) goto L35
                    if (r2 != r4) goto L2d
                    kotlin.ResultKt.b(r9)
                    goto L66
                L2d:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L35:
                    java.lang.Object r7 = r0.E
                    uy0.h r7 = (uy0.h) r7
                    kotlin.ResultKt.b(r9)
                    goto L5b
                L3d:
                    kotlin.ResultKt.b(r9)
                    uy0.h r9 = r7.C
                    java.util.List r8 = (java.util.List) r8
                    java.lang.Iterable r8 = (java.lang.Iterable) r8
                    Zt.b$h r2 = new Zt.b$h
                    Zt.b r7 = r7.D
                    r2.<init>(r3)
                    r0.E = r9
                    r0.D = r5
                    java.lang.Object r7 = Y40.a.a(r8, r2, r0)
                    if (r7 != r1) goto L58
                    goto L65
                L58:
                    r6 = r9
                    r9 = r7
                    r7 = r6
                L5b:
                    r0.E = r3
                    r0.D = r4
                    java.lang.Object r7 = r7.emit(r9, r0)
                    if (r7 != r1) goto L66
                L65:
                    return r1
                L66:
                    kotlin.Unit r7 = kotlin.Unit.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C1577b.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(uy0.g gVar, C1577b c1577b) {
            this.C = gVar;
            this.D = c1577b;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: Zt.b$h */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Las/S;", "entity", "LYt/d;", "<anonymous>", "(Las/S;)LYt/d;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl$recentAlarmLogsFlow$1$1", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {32}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<S, Continuation<? super ExpiringMediaAlarmLog>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(S s, Continuation<? super ExpiringMediaAlarmLog> continuation) {
            return create(s, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = C1577b.this.new h(continuation);
            hVar.D = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            S s = (S) this.D;
            C1577b c1577b = C1577b.this;
            this.C = 1;
            Object objN = c1577b.n(s, this);
            return objN == objF ? objF : objN;
        }
    }

    /* JADX INFO: renamed from: Zt.b$i */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((Yt.f) t).getChatLogCreatedAt()), Integer.valueOf(((Yt.f) t2).getChatLogCreatedAt()));
        }
    }

    /* JADX INFO: renamed from: Zt.b$j */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {40}, m = "toExpiringMediaAlarmLog")
    public static final class j extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C1577b.this.n(null, this);
        }
    }

    /* JADX INFO: renamed from: Zt.b$k */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.repository.ExpiringMediaAlarmLogRepositoryImpl", f = "ExpiringMediaAlarmLogRepositoryImpl.kt", l = {127}, m = "updateRead")
    public static final class k extends ContinuationImpl {
        public boolean C;
        public /* synthetic */ Object D;
        public int F;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C1577b.this.b(false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1577b() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ Object l(c.Companion companion, C1916c c1916c, Continuation continuation) {
        return companion.v(c1916c);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1576a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(boolean r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C1577b.k
            if (r0 == 0) goto L13
            r0 = r6
            Zt.b$k r0 = (ry0.C1577b.k) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Zt.b$k r0 = new Zt.b$k
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            boolean r5 = r0.C
            kotlin.ResultKt.b(r6)
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r6)
            Wt.a r4 = r4.dataSource
            r0.C = r5
            r0.F = r3
            java.lang.Object r4 = r4.j(r5, r0)
            if (r4 != r1) goto L43
            return r1
        L43:
            Vt.g r4 = ry0.C1155g.C
            r5 = r5 ^ r3
            r4.E(r5)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1577b.b(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC1576a
    public uy0.g<List<ExpiringMediaAlarmLog>> c() {
        return new g(this.dataSource.h(), this);
    }

    @Override // ry0.InterfaceC1576a
    public Object d(Continuation<? super Unit> continuation) {
        Object objA = this.dataSource.a(continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ce, code lost:
    
        if (androidx.room.f.d(r7, r8, r2) == r3) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ry0.InterfaceC1576a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(long r20, java.util.List<Yt.CreateExpiringMediaItemParams> r22, int r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) throws kotlinx.serialization.SerializationException {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1577b.e(long, java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC1576a
    public Object f(Continuation<? super Boolean> continuation) {
        return this.dataSource.e(continuation);
    }

    @Override // ry0.InterfaceC1576a
    public Object g(long j2, Continuation<? super ExpiringMediaAlarmLog> continuation) {
        return ry0.i.g(d0.b(), new M(j2, null), continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
    
        if (r13 != r1) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:13:0x003a, B:35:0x00c3, B:36:0x00cb, B:38:0x00d1, B:39:0x00e3, B:40:0x00e9, B:42:0x00ef, B:44:0x0103, B:45:0x010c, B:26:0x0078, B:28:0x007e, B:32:0x00a7, B:46:0x0112, B:20:0x0062, B:25:0x0075), top: B:50:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0112 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:13:0x003a, B:35:0x00c3, B:36:0x00cb, B:38:0x00d1, B:39:0x00e3, B:40:0x00e9, B:42:0x00ef, B:44:0x0103, B:45:0x010c, B:26:0x0078, B:28:0x007e, B:32:0x00a7, B:46:0x0112, B:20:0x0062, B:25:0x0075), top: B:50:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c0 -> B:14:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.util.List<java.lang.Long> r12, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.Long, ? extends com.kakao.talk.db.model.chatlog.c>> r13) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1577b.k(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object m(Continuation<? super Boolean> continuation) {
        return this.dataSource.d(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(as.S r14, kotlin.coroutines.Continuation<? super Yt.ExpiringMediaAlarmLog> r15) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1577b.n(as.S, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final uy0.g<Integer> o() {
        return this.dataSource.i();
    }

    public C1577b(a aVar, C3127g c3127g) {
        Intrinsics.j(aVar, "dataSource");
        Intrinsics.j(c3127g, "configRepository");
        this.dataSource = aVar;
        this.configRepository = c3127g;
        this.dao = MasterDatabase.INSTANCE.c().P();
    }

    public /* synthetic */ C1577b(a aVar, C3127g c3127g, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        aVar = (i2 & 1) != 0 ? new a() : aVar;
        if ((i2 & 2) != 0) {
            C3122b c3122b = null;
            c3127g = new C3127g(c3122b, 1, c3122b);
        }
        this(aVar, c3127g);
    }
}
