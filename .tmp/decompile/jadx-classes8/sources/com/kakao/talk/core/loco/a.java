package com.kakao.talk.core.loco;

import Kz0.Option;
import Kz0.d;
import Kz0.g;
import Kz0.h;
import Kz0.u;
import com.kakao.talk.core.loco.LocoStrategy;
import com.kakao.talk.core.loco.a;
import hq.LocoSocketAddress;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.TrustManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import ry0.InterfaceC1601n;
import ry0.LocoStat;
import uy0.C;
import uy0.T;

/* JADX INFO: compiled from: LocoConnection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 J2\u00020\u0001:\u000281B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0080@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R*\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R*\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u00105\u001a\b\u0012\u0004\u0012\u0002000/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R \u0010<\u001a\b\u0012\u0004\u0012\u000207068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R&\u0010C\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00190=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR(\u0010I\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170E\u0012\u0004\u0012\u00020F0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lcom/kakao/talk/core/loco/a;", "", "Lcom/kakao/talk/core/loco/b;", "context", "Lkotlin/Function0;", "Ljavax/net/ssl/TrustManager;", "trustManagerFactory", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/time/Duration;", "timeout", "", "networkConnectivityCheckUrl", "Lfq/b;", "transport", "Lfq/a;", "option", "Lqq/e;", "locoSetting", "Laq/n;", "locoInspectionLogger", "<init>", "(Lcom/kakao/talk/core/loco/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lqq/e;Laq/n;)V", "Lfq/d;", "endpoint", "Lfq/g;", "w", "(Lfq/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfq/h;", "newState", "Lfq/g$c;", "newStat", "", "x", "(Lfq/h;Lfq/g$c;)V", "a", "Lcom/kakao/talk/core/loco/b;", "b", "Lkotlin/jvm/functions/Function0;", "c", "Lkotlin/jvm/functions/Function1;", "d", "e", "f", "Lqq/e;", "g", "Laq/n;", "Luy0/C;", "Lcom/kakao/talk/core/loco/a$i;", "h", "Luy0/C;", "y", "()Luy0/C;", "state", "Lv0/e;", "LXp/D;", "i", "Lv0/e;", "z", "()Lv0/e;", "stats", "Ljava/util/concurrent/ConcurrentHashMap;", "", "j", "Ljava/util/concurrent/ConcurrentHashMap;", "A", "()Ljava/util/concurrent/ConcurrentHashMap;", "trailerConnections", "", "Lkotlin/reflect/KClass;", "Lcom/kakao/talk/core/loco/LocoStrategy;", "k", "Ljava/util/Map;", "strategies", "l", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final com.kakao.talk.core.loco.b context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function0<TrustManager> trustManagerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<Continuation<? super Duration>, Object> timeout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function0<Kz0.b> transport;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<Continuation<? super Option>, Object> option;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final qq.e locoSetting;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final InterfaceC1601n locoInspectionLogger;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final C<i> state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final v0.e<LocoStat> stats;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, Kz0.g> trailerConnections;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Map<KClass<? extends Kz0.d>, LocoStrategy> strategies;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoConnection$12", f = "LocoConnection.kt", l = {}, m = "invokeSuspend")
    public static final class C0269a extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Integer>, Object> {
        public int C;

        public C0269a(Continuation<? super C0269a> continuation) {
            super(3, continuation);
        }

        public final Object a(boolean z, boolean z2, Continuation<? super Integer> continuation) {
            return new C0269a(continuation).invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return Boxing.d(0);
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Kz0.d, Continuation<? super Kz0.g>, Object>, SuspendFunction {
        public b(Object obj) {
            super(2, obj, a.class, "client", "client$loco_realRelease(Lcom/kakao/talk/core/loco/net/Endpoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Kz0.d dVar, Continuation<? super Kz0.g> continuation) {
            return ((a) ((CallableReference) this).receiver).w(dVar, continuation);
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoConnection$2", f = "LocoConnection.kt", l = {}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Integer>, Object> {
        public int C;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        public final Object a(boolean z, boolean z2, Continuation<? super Integer> continuation) {
            return new c(continuation).invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return Boxing.d(0);
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<Kz0.d, Continuation<? super Kz0.g>, Object>, SuspendFunction {
        public d(Object obj) {
            super(2, obj, a.class, "client", "client$loco_realRelease(Lcom/kakao/talk/core/loco/net/Endpoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Kz0.d dVar, Continuation<? super Kz0.g> continuation) {
            return ((a) ((CallableReference) this).receiver).w(dVar, continuation);
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function2<h, g.Stat, Unit> {
        public e(Object obj) {
            super(2, obj, a.class, "clientCollector", "clientCollector(Lcom/kakao/talk/core/loco/net/LocoClient$Lifecycle$State;Lcom/kakao/talk/core/loco/net/LocoClient$Stat;)V", 0);
        }

        public final void a(h hVar, g.Stat stat) {
            Intrinsics.j(hVar, "p0");
            Intrinsics.j(stat, "p1");
            ((a) ((CallableReference) this).receiver).x(hVar, stat);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((h) obj, (g.Stat) obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isWifi", "", "isIpV6"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoConnection$7", f = "LocoConnection.kt", l = {59, 61}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Integer>, Object> {
        public int C;
        public /* synthetic */ boolean D;
        public /* synthetic */ boolean E;

        public f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        public final Object a(boolean z, boolean z2, Continuation<? super Integer> continuation) {
            f fVar = a.this.new f(continuation);
            fVar.D = z;
            fVar.E = z2;
            return fVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
        
            if (r5 == r0) goto L18;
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
                goto L60
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.b(r5)
                goto L40
            L1e:
                kotlin.ResultKt.b(r5)
                boolean r5 = r4.D
                boolean r1 = r4.E
                if (r5 == 0) goto L47
                com.kakao.talk.core.loco.a r5 = com.kakao.talk.core.loco.a.this
                qq.e r5 = com.kakao.talk.core.loco.a.t(r5)
                com.kakao.talk.core.loco.a r1 = com.kakao.talk.core.loco.a.this
                com.kakao.talk.core.loco.b r1 = com.kakao.talk.core.loco.a.s(r1)
                java.lang.String r1 = r1.f()
                r4.C = r3
                java.lang.Object r5 = r5.b(r1, r4)
                if (r5 != r0) goto L40
                goto L5f
            L40:
                java.lang.Number r5 = (java.lang.Number) r5
                int r4 = r5.intValue()
                goto L66
            L47:
                com.kakao.talk.core.loco.a r5 = com.kakao.talk.core.loco.a.this
                qq.e r5 = com.kakao.talk.core.loco.a.t(r5)
                com.kakao.talk.core.loco.a r3 = com.kakao.talk.core.loco.a.this
                com.kakao.talk.core.loco.b r3 = com.kakao.talk.core.loco.a.s(r3)
                java.lang.String r3 = r3.f()
                r4.C = r2
                java.lang.Object r5 = r5.a(r3, r1, r4)
                if (r5 != r0) goto L60
            L5f:
                return r0
            L60:
                java.lang.Number r5 = (java.lang.Number) r5
                int r4 = r5.intValue()
            L66:
                java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.loco.a.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function2<Kz0.d, Continuation<? super Kz0.g>, Object>, SuspendFunction {
        public g(Object obj) {
            super(2, obj, a.class, "client", "client$loco_realRelease(Lcom/kakao/talk/core/loco/net/Endpoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Kz0.d dVar, Continuation<? super Kz0.g> continuation) {
            return ((a) ((CallableReference) this).receiver).w(dVar, continuation);
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/loco/a$i;", "", "<init>", "()V", "b", "a", "Lcom/kakao/talk/core/loco/a$i$a;", "Lcom/kakao/talk/core/loco/a$i$b;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class i {

        /* JADX INFO: renamed from: com.kakao.talk.core.loco.a$i$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocoConnection.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/core/loco/a$i$a;", "Lcom/kakao/talk/core/loco/a$i;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class C0270a extends i {
            public static final C0270a a = new C0270a();

            public C0270a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C0270a);
            }

            public int hashCode() {
                return 1270097876;
            }

            public String toString() {
                return "Established";
            }
        }

        /* JADX INFO: compiled from: LocoConnection.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/core/loco/a$i$b;", "Lcom/kakao/talk/core/loco/a$i;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class b extends i {
            public static final b a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 521260172;
            }

            public String toString() {
                return "Unavailable";
            }
        }

        public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public i() {
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class j {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LocoConnection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoConnection", f = "LocoConnection.kt", l = {141, 143}, m = "client$loco_realRelease")
    public static final class k extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public /* synthetic */ Object H;
        public int J;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return a.this.w(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(com.kakao.talk.core.loco.b bVar, Function0<? extends TrustManager> function0, Function1<? super Continuation<? super Duration>, ? extends Object> function1, Function0<String> function02, Function0<? extends Kz0.b> function03, Function1<? super Continuation<? super Option>, ? extends Object> function12, qq.e eVar, InterfaceC1601n interfaceC1601n) {
        Intrinsics.j(bVar, "context");
        Intrinsics.j(function0, "trustManagerFactory");
        Intrinsics.j(function1, "timeout");
        Intrinsics.j(function02, "networkConnectivityCheckUrl");
        Intrinsics.j(function03, "transport");
        Intrinsics.j(function12, "option");
        Intrinsics.j(eVar, "locoSetting");
        Intrinsics.j(interfaceC1601n, "locoInspectionLogger");
        this.context = bVar;
        this.trustManagerFactory = function0;
        this.timeout = function1;
        this.transport = function03;
        this.option = function12;
        this.locoSetting = eVar;
        this.locoInspectionLogger = interfaceC1601n;
        this.state = T.a(i.b.a);
        this.stats = new v0.e<>(8);
        this.trailerConnections = new ConcurrentHashMap<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.strategies = linkedHashMap;
        linkedHashMap.put(Reflection.c(d.Carriage.class), new LocoStrategy(new gq.a(function02, function1), new Function0() { // from class: Xp.h
            public final Object invoke() {
                return a.j();
            }
        }, new c(null), new Function2() { // from class: Xp.i
            public final Object invoke(Object obj, Object obj2) {
                return a.k(this.C, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
        }, new d(this), new e(this)));
        linkedHashMap.put(Reflection.c(d.Ticket.class), new LocoStrategy(new gq.a(function02, function1), new Function0() { // from class: Xp.j
            public final Object invoke() {
                return a.l();
            }
        }, new f(null), new Function2() { // from class: Xp.k
            public final Object invoke(Object obj, Object obj2) {
                return a.m(this.C, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
        }, new g(this), new Function2() { // from class: Xp.l
            public final Object invoke(Object obj, Object obj2) {
                return a.n((h) obj, (g.Stat) obj2);
            }
        }));
        linkedHashMap.put(Reflection.c(d.a.class), new LocoStrategy(new gq.a(function02, function1), new Function0() { // from class: Xp.m
            public final Object invoke() {
                return a.o();
            }
        }, new C0269a(null), new Function2() { // from class: Xp.n
            public final Object invoke(Object obj, Object obj2) {
                return a.p(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
        }, new b(this), new Function2() { // from class: Xp.o
            public final Object invoke(Object obj, Object obj2) {
                return a.q((h) obj, (g.Stat) obj2);
            }
        }));
    }

    public static final LocoStrategy.a j() {
        LocoStrategy.a.C0265a.Companion companion = LocoStrategy.a.C0265a.INSTANCE;
        Duration.Companion companion2 = Duration.D;
        return companion.a(DurationKt.s(8, DurationUnit.SECONDS), 3);
    }

    public static final List k(a aVar, boolean z, boolean z2) {
        return aVar.locoSetting.getLocoAddressSource().k(z, z2);
    }

    public static final LocoStrategy.a l() {
        LocoStrategy.a.C0265a.Companion companion = LocoStrategy.a.C0265a.INSTANCE;
        Duration.Companion companion2 = Duration.D;
        return companion.a(DurationKt.s(32, DurationUnit.SECONDS), 5);
    }

    public static final List m(a aVar, boolean z, boolean z2) {
        return aVar.locoSetting.getLocoAddressSource().e(z, z2);
    }

    public static final Unit n(h hVar, g.Stat stat) {
        Intrinsics.j(hVar, "<unused var>");
        Intrinsics.j(stat, "<unused var>");
        return Unit.a;
    }

    public static final LocoStrategy.a o() {
        LocoStrategy.a.C0265a.Companion companion = LocoStrategy.a.C0265a.INSTANCE;
        Duration.Companion companion2 = Duration.D;
        return companion.a(DurationKt.s(32, DurationUnit.SECONDS), 5);
    }

    public static final List p(boolean z, boolean z2) {
        d.a aVar = d.a.a;
        return kotlin.collections.i.listOf(new LocoSocketAddress(aVar.getHostname(), aVar.getPort()));
    }

    public static final Unit q(h hVar, g.Stat stat) {
        Intrinsics.j(hVar, "<unused var>");
        Intrinsics.j(stat, "<unused var>");
        return Unit.a;
    }

    public static final Socket v(Kz0.d dVar, a aVar) {
        return u.a(dVar.c(), (TrustManager) aVar.trustManagerFactory.invoke(), dVar.d());
    }

    public final ConcurrentHashMap<Long, Kz0.g> A() {
        return this.trailerConnections;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(Kz0.d r12, kotlin.coroutines.Continuation<? super Kz0.g> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.kakao.talk.core.loco.a.k
            if (r0 == 0) goto L13
            r0 = r13
            com.kakao.talk.core.loco.a$k r0 = (com.kakao.talk.core.loco.a.k) r0
            int r1 = r0.J
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.J = r1
            goto L18
        L13:
            com.kakao.talk.core.loco.a$k r0 = new com.kakao.talk.core.loco.a$k
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.H
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.J
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5e
            if (r2 == r4) goto L4b
            if (r2 != r3) goto L43
            java.lang.Object r11 = r0.G
            fq.d r11 = (Kz0.d) r11
            java.lang.Object r12 = r0.F
            fq.a r12 = (Kz0.Option) r12
            java.lang.Object r1 = r0.E
            fq.b r1 = (Kz0.b) r1
            java.lang.Object r2 = r0.D
            fq.d r2 = (Kz0.d) r2
            java.lang.Object r0 = r0.C
            com.kakao.talk.core.loco.a r0 = (com.kakao.talk.core.loco.a) r0
            kotlin.ResultKt.b(r13)
            r5 = r11
            r4 = r12
            r3 = r1
            goto L9a
        L43:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L4b:
            java.lang.Object r11 = r0.E
            fq.b r11 = (Kz0.b) r11
            java.lang.Object r12 = r0.D
            fq.d r12 = (Kz0.d) r12
            java.lang.Object r2 = r0.C
            com.kakao.talk.core.loco.a r2 = (com.kakao.talk.core.loco.a) r2
            kotlin.ResultKt.b(r13)
            r10 = r2
            r2 = r11
            r11 = r10
            goto L7d
        L5e:
            kotlin.ResultKt.b(r13)
            kotlin.jvm.functions.Function0<fq.b> r13 = r11.transport
            java.lang.Object r13 = r13.invoke()
            fq.b r13 = (Kz0.b) r13
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super fq.a>, java.lang.Object> r2 = r11.option
            r0.C = r11
            r0.D = r12
            r0.E = r13
            r0.J = r4
            java.lang.Object r2 = r2.invoke(r0)
            if (r2 != r1) goto L7a
            goto L93
        L7a:
            r10 = r2
            r2 = r13
            r13 = r10
        L7d:
            fq.a r13 = (Kz0.Option) r13
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.time.Duration>, java.lang.Object> r4 = r11.timeout
            r0.C = r11
            r0.D = r12
            r0.E = r2
            r0.F = r13
            r0.G = r12
            r0.J = r3
            java.lang.Object r0 = r4.invoke(r0)
            if (r0 != r1) goto L94
        L93:
            return r1
        L94:
            r5 = r12
            r4 = r13
            r13 = r0
            r3 = r2
            r0 = r11
            r2 = r5
        L9a:
            kotlin.time.Duration r13 = (kotlin.time.Duration) r13
            long r6 = r13.W()
            fq.i r11 = r2.c()
            Xp.p r12 = new Xp.p
            r12.<init>()
            fq.p r8 = Kz0.s.c(r11, r12)
            aq.n r9 = r0.locoInspectionLogger
            fq.g r11 = Kz0.c.a(r3, r4, r5, r6, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.loco.a.w(fq.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void x(h newState, g.Stat newStat) {
        Object value;
        Object obj;
        C<i> c2 = this.state;
        do {
            value = c2.getValue();
            obj = j.a[newState.ordinal()] == 1 ? i.C0270a.a : i.b.a;
        } while (!c2.compareAndSet(value, obj));
        if (!Intrinsics.e(obj, i.C0270a.a)) {
            if (this.stats.d()) {
                return;
            }
            v0.e<LocoStat> eVar = this.stats;
            eVar.a(LocoStat.b((LocoStat) eVar.e(), 0L, newStat.getDisconnectAt(), newStat.getLastRequestAt(), newStat.getLastReceiveAt(), 0L, 0L, 49, null));
            return;
        }
        if (!this.stats.d() && Duration.l(((LocoStat) this.stats.c()).getDisconnectAt(), Duration.D.c())) {
            v0.e<LocoStat> eVar2 = this.stats;
            eVar2.a(LocoStat.b((LocoStat) eVar2.e(), 0L, newStat.getDisconnectAt(), newStat.getLastRequestAt(), newStat.getLastReceiveAt(), 0L, 0L, 49, null));
        } else {
            if (this.stats.g() == 8) {
                this.stats.f(1);
            }
            this.stats.a(new LocoStat(newStat.getConnectAt(), 0L, 0L, 0L, 0L, 0L, 62, null));
        }
    }

    public final C<i> y() {
        return this.state;
    }

    public final v0.e<LocoStat> z() {
        return this.stats;
    }
}
