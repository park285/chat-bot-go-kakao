package ry0;

import Xq.y2;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.v;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import ry0.C1072I;
import ry0.InterfaceC1137e;
import uy0.C1062d;
import uy0.g;
import uy0.h;
import uy0.i;

/* JADX INFO: renamed from: Vp.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\n\u0010\bJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\u0010J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LVp/g;", "LVp/e;", "<init>", "()V", "", "text", "", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "version", "c", "LVp/e$b;", "type", "Luy0/g;", "", "f", "(LVp/e$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/EnumSet;", "i", "(Ljava/lang/String;)Ljava/util/EnumSet;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1142g implements InterfaceC1137e {
    public static final C1142g a = new C1142g();

    /* JADX INFO: renamed from: Vp.g$a */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureImpl", f = "Feature.kt", l = {129}, m = "getAllTypes")
    public static final class a extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C1142g.this.a(this);
        }
    }

    /* JADX INFO: renamed from: Vp.g$b */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements g<Boolean> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Vp.g$b$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Vp.g$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureImpl$isOff$$inlined$map$1$2", f = "Feature.kt", l = {50}, m = "emit")
            public static final class C0181a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0181a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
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
                    boolean r0 = r6 instanceof ry0.C1142g.b.a.C0181a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Vp.g$b$a$a r0 = (ry0.C1142g.b.a.C0181a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Vp.g$b$a$a r0 = new Vp.g$b$a$a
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
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    r5 = r5 ^ r3
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4a
                    return r1
                L4a:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C1142g.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: Vp.g$c */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureImpl", f = "Feature.kt", l = {125}, m = "isOff")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C1142g.this.b(null, this);
        }
    }

    /* JADX INFO: renamed from: Vp.g$d */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "flagsString", "", "featureFlagsVersion", "featureFlagsIgnoreServer"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureImpl$isOn$2", f = "Feature.kt", l = {}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function4<String, String, Boolean, Continuation<? super Boolean>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public /* synthetic */ Object E;
        public /* synthetic */ boolean F;
        public final /* synthetic */ InterfaceC1137e.b G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC1137e.b bVar, Continuation<? super d> continuation) {
            super(4, continuation);
            this.G = bVar;
        }

        public final Object a(String str, String str2, boolean z, Continuation<? super Boolean> continuation) {
            d dVar = new d(this.G, continuation);
            dVar.D = str;
            dVar.E = str2;
            dVar.F = z;
            return dVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return a((String) obj, (String) obj2, ((Boolean) obj3).booleanValue(), (Continuation) obj4);
        }

        public final Object invokeSuspend(Object obj) {
            Object objB;
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            String str = (String) this.D;
            String str2 = (String) this.E;
            boolean z = this.F;
            InterfaceC1137e.b bVar = this.G;
            EnumSet enumSetI = C1142g.a.i(str);
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(C1072I.a(str2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            KotlinVersion kotlinVersion = new KotlinVersion(0, 0, 0);
            if (Result.g(objB)) {
                objB = kotlinVersion;
            }
            return Boxing.a(C1143h.b(bVar, enumSetI, z, (KotlinVersion) objB));
        }
    }

    /* JADX INFO: renamed from: Vp.g$e */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureImpl", f = "Feature.kt", l = {90, 91}, m = "setRawText")
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C1142g.this.g(null, this);
        }
    }

    /* JADX INFO: renamed from: Vp.g$f */
    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.FeatureImpl", f = "Feature.kt", l = {95, 96}, m = "setVersionText")
    public static final class f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C1142g.this.c(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1137e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super java.util.Set<? extends ry0.InterfaceC1137e.b>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ry0.C1142g.a
            if (r0 == 0) goto L13
            r0 = r5
            Vp.g$a r0 = (ry0.C1142g.a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Vp.g$a r0 = new Vp.g$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            Vp.g r4 = (ry0.C1142g) r4
            kotlin.ResultKt.b(r5)
            goto L51
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r5)
            Xq.y2 r5 = Xq.y2.C
            Xq.n1 r5 = r5.C()
            Z40.b r5 = r5.c()
            uy0.g r5 = r5.invoke()
            r0.C = r4
            r0.F = r3
            java.lang.Object r5 = uy0.i.G(r5, r0)
            if (r5 != r1) goto L51
            return r1
        L51:
            java.lang.String r5 = (java.lang.String) r5
            java.util.EnumSet r4 = r4.i(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1142g.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1137e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(ry0.InterfaceC1137e.b r5, kotlin.coroutines.Continuation<? super uy0.g<java.lang.Boolean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C1142g.c
            if (r0 == 0) goto L13
            r0 = r6
            Vp.g$c r0 = (ry0.C1142g.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Vp.g$c r0 = new Vp.g$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            r0.E = r3
            java.lang.Object r6 = r4.f(r5, r0)
            if (r6 != r1) goto L3d
            return r1
        L3d:
            uy0.g r6 = (uy0.g) r6
            Vp.g$b r4 = new Vp.g$b
            r4.<init>(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1142g.b(Vp.e$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r4.c(r0) == r6) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1137e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C1142g.f
            if (r0 == 0) goto L13
            r0 = r6
            Vp.g$f r0 = (ry0.C1142g.f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Vp.g$f r0 = new Vp.g$f
            r0.<init>(r6)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r6 = rx0.a.f()
            int r1 = r0.E
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.b(r4)
            goto L59
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.b(r4)
            goto L4e
        L38:
            kotlin.ResultKt.b(r4)
            Xq.y2 r4 = Xq.y2.C
            Xq.n1 r4 = r4.C()
            Z40.a r4 = r4.d()
            r0.E = r3
            java.lang.Object r4 = r4.set(r5, r0)
            if (r4 != r6) goto L4e
            goto L58
        L4e:
            Vp.f r4 = ry0.C1139f.a
            r0.E = r2
            java.lang.Object r4 = r4.c(r0)
            if (r4 != r6) goto L59
        L58:
            return r6
        L59:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1142g.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC1137e
    @Deprecated
    public boolean d(InterfaceC1137e.b bVar) {
        return InterfaceC1137e.a.b(this, bVar);
    }

    @Override // ry0.InterfaceC1137e
    @Deprecated
    public boolean e(InterfaceC1137e.b bVar) {
        return InterfaceC1137e.a.a(this, bVar);
    }

    @Override // ry0.InterfaceC1137e
    public Object f(InterfaceC1137e.b bVar, Continuation<? super g<Boolean>> continuation) {
        y2 y2Var = y2.C;
        return i.v(i.n(y2Var.C().c().invoke(), y2Var.C().d().invoke(), C1062d.a.t().invoke(), new d(bVar, null)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r4.c(r0) == r6) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1137e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C1142g.e
            if (r0 == 0) goto L13
            r0 = r6
            Vp.g$e r0 = (ry0.C1142g.e) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Vp.g$e r0 = new Vp.g$e
            r0.<init>(r6)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r6 = rx0.a.f()
            int r1 = r0.E
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.b(r4)
            goto L59
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.b(r4)
            goto L4e
        L38:
            kotlin.ResultKt.b(r4)
            Xq.y2 r4 = Xq.y2.C
            Xq.n1 r4 = r4.C()
            Z40.b r4 = r4.c()
            r0.E = r3
            java.lang.Object r4 = r4.set(r5, r0)
            if (r4 != r6) goto L4e
            goto L58
        L4e:
            Vp.f r4 = ry0.C1139f.a
            r0.E = r2
            java.lang.Object r4 = r4.c(r0)
            if (r4 != r6) goto L59
        L58:
            return r6
        L59:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1142g.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final EnumSet<InterfaceC1137e.b> i(String str) {
        JSONArray jSONArray;
        if (str == null || str.length() == 0) {
            EnumSet<InterfaceC1137e.b> enumSetNoneOf = EnumSet.noneOf(InterfaceC1137e.b.class);
            Intrinsics.i(enumSetNoneOf, "noneOf(...)");
            return enumSetNoneOf;
        }
        Object[] array = InterfaceC1137e.b.getEntries().toArray(new InterfaceC1137e.b[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.b.h(v.e(array.length), 16));
        for (Object obj : array) {
            linkedHashMap.put(((InterfaceC1137e.b) obj).getKey(), obj);
        }
        try {
            jSONArray = new JSONArray(str);
        } catch (JSONException unused) {
            jSONArray = new JSONArray();
        }
        List listCreateListBuilder = kotlin.collections.i.createListBuilder();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            Intrinsics.i(objOpt, "opt(...)");
            String str2 = objOpt instanceof String ? (String) objOpt : null;
            if (str2 == null) {
                str2 = "";
            }
            listCreateListBuilder.add(str2);
        }
        List listBuild = kotlin.collections.i.build(listCreateListBuilder);
        EnumSet<InterfaceC1137e.b> enumSetNoneOf2 = EnumSet.noneOf(InterfaceC1137e.b.class);
        Intrinsics.i(enumSetNoneOf2, "noneOf(...)");
        Iterator it = listBuild.iterator();
        while (it.hasNext()) {
            InterfaceC1137e.b bVar = (InterfaceC1137e.b) linkedHashMap.get((String) it.next());
            if (bVar != null) {
                enumSetNoneOf2.add(bVar);
            }
        }
        return enumSetNoneOf2;
    }
}
