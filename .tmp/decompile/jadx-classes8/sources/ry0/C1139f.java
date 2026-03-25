package ry0;

import Kp.b;
import Xq.y2;
import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import rx0.a;
import ry0.C1072I;
import ry0.InterfaceC1137e;
import ry0.i;
import uy0.C1062d;
import uy0.g;

/* JADX INFO: renamed from: Vp.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0080@¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\rR$\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LVp/f;", "", "<init>", "()V", "LVp/e$b;", "type", "", "b", "(LVp/e$b;)Z", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ljava/util/Set;", "featureFlagsCache", "Lkotlin/KotlinVersion;", "value", "Lkotlin/KotlinVersion;", "a", "()Lkotlin/KotlinVersion;", "featureFlagsVersionCache", "d", "Z", "ignoreServerFeatureFlagCache", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1139f {
    public static final C1139f a = new C1139f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static Set<? extends InterfaceC1137e.b> featureFlagsCache = (Set) i.f((CoroutineContext) null, new M(null), 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static KotlinVersion featureFlagsVersionCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static boolean ignoreServerFeatureFlagCache;
    public static final int e;

    /* JADX INFO: renamed from: Vp.f$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "LVp/e$b;", "<anonymous>", "(Lry0/M;)Ljava/util/Set;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureFlagCacheManager$featureFlagsCache$1", f = "Feature.kt", l = {179}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Set<? extends InterfaceC1137e.b>>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            InterfaceC1137e interfaceC1137eA = C1147l.c(b.a).a();
            this.C = 1;
            Object objA = interfaceC1137eA.a(this);
            return objA == objF ? objF : objA;
        }

        public final Object invoke(ry0.M m, Continuation<? super Set<? extends InterfaceC1137e.b>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Vp.f$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureFlagCacheManager$featureFlagsVersionCache$1$1", f = "Feature.kt", l = {183}, m = "invokeSuspend")
    public static final class C1140b extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C1140b(Continuation<? super C1140b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1140b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = y2.C.C().d().invoke();
            this.C = 1;
            Object objG = uy0.i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Vp.f$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureFlagCacheManager$ignoreServerFeatureFlagCache$1", f = "Feature.kt", l = {189}, m = "invokeSuspend")
    public static final class C1141c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
        public int C;

        public C1141c(Continuation<? super C1141c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1141c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = C1062d.a.t().invoke();
            this.C = 1;
            Object objG = uy0.i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Vp.f$d */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureFlagCacheManager", f = "Feature.kt", l = {206, 208}, m = "refresh$core_realRelease")
    public static final class d extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C1139f.this.c(this);
        }
    }

    static {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(C1072I.a((String) i.f((CoroutineContext) null, new C1140b(null), 1, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion = new KotlinVersion(0, 0, 0);
        if (Result.g(objB)) {
            objB = kotlinVersion;
        }
        featureFlagsVersionCache = (KotlinVersion) objB;
        ignoreServerFeatureFlagCache = ((Boolean) i.f((CoroutineContext) null, new C1141c(null), 1, (Object) null)).booleanValue();
        e = 8;
    }

    public final KotlinVersion a() {
        return featureFlagsVersionCache;
    }

    public final boolean b(InterfaceC1137e.b type) {
        Intrinsics.j(type, "type");
        return C1143h.b(type, featureFlagsCache, ignoreServerFeatureFlagCache, featureFlagsVersionCache);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        if (r6 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ry0.C1139f.d
            if (r0 == 0) goto L13
            r0 = r6
            Vp.f$d r0 = (ry0.C1139f.d) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Vp.f$d r0 = new Vp.f$d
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
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L7f
            goto L74
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.C
            Vp.f r5 = (ry0.C1139f) r5
            kotlin.ResultKt.b(r6)
            goto L54
        L3c:
            kotlin.ResultKt.b(r6)
            Kp.b r6 = Kp.b.a
            Vp.i r6 = ry0.C1147l.c(r6)
            Vp.e r6 = r6.a()
            r0.C = r5
            r0.F = r4
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L54
            goto L73
        L54:
            java.util.Set r6 = (java.util.Set) r6
            ry0.C1139f.featureFlagsCache = r6
            kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L7f
            Xq.y2 r5 = Xq.y2.C     // Catch: java.lang.Throwable -> L7f
            Xq.n1 r5 = r5.C()     // Catch: java.lang.Throwable -> L7f
            Z40.a r5 = r5.d()     // Catch: java.lang.Throwable -> L7f
            uy0.g r5 = r5.invoke()     // Catch: java.lang.Throwable -> L7f
            r6 = 0
            r0.C = r6     // Catch: java.lang.Throwable -> L7f
            r0.F = r3     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r6 = uy0.i.G(r5, r0)     // Catch: java.lang.Throwable -> L7f
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L7f
            kotlin.KotlinVersion r5 = ry0.C1072I.a(r6)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r5 = kotlin.Result.b(r5)     // Catch: java.lang.Throwable -> L7f
            goto L8a
        L7f:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.D
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.b(r5)
        L8a:
            kotlin.KotlinVersion r6 = new kotlin.KotlinVersion
            r0 = 0
            r6.<init>(r0, r0, r0)
            boolean r0 = kotlin.Result.g(r5)
            if (r0 == 0) goto L97
            r5 = r6
        L97:
            kotlin.KotlinVersion r5 = (kotlin.KotlinVersion) r5
            ry0.C1139f.featureFlagsVersionCache = r5
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1139f.c(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
