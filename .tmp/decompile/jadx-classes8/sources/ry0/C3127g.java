package ry0;

import Ry0.e;
import Ry0.k;
import Ry0.w;
import Xq.y2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import okhttp3.Request;
import rx0.a;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: rA.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FeatureConfigRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001\u0013B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"LrA/g;", "", "LrA/b;", "dailyRandomTimeScheduler", "<init>", "(LrA/b;)V", "LrA/c;", "T", "LrA/h;", "featureConfigType", "i", "(LrA/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "", "jsonString", "o", "(LrA/h;Ljava/lang/String;)LrA/c;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "LrA/b;", "Lokhttp3/Request;", "b", "Lkotlin/Lazy;", "m", "()Lokhttp3/Request;", "request", "LZ40/a;", "c", "k", "()LZ40/a;", "configPref", "LRy0/b;", "d", "LRy0/b;", "json", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3127g {
    public static final int f = 8;
    public static final String g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C3122b dailyRandomTimeScheduler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy request;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy configPref;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Ry0.b json;

    /* JADX INFO: renamed from: rA.g$b */
    /* JADX INFO: compiled from: FeatureConfigRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Kp.d.values().length];
            try {
                iArr[Kp.d.Real.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kp.d.Sandbox.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kp.d.Cbt.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rA.g$c */
    /* JADX INFO: compiled from: FeatureConfigRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, d2 = {"LrA/c;", "T", "Lry0/M;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.featureconfig.FeatureConfigRepository$fetchConfig$2", f = "FeatureConfigRepository.kt", l = {108, 44, 50}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c<T> extends SuspendLambda implements Function2<ry0.M, Continuation<? super T>, Object> {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;
        public final /* synthetic */ AbstractC3128h<T> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC3128h<T> abstractC3128h, Continuation<? super c> continuation) {
            super(2, continuation);
            this.H = abstractC3128h;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C3127g.this.new c(this.H, continuation);
            cVar.F = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x00ad, code lost:
        
            if (r9 == r0) goto L45;
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3127g.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super T> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: rA.g$d */
    /* JADX INFO: compiled from: FeatureConfigRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.featureconfig.FeatureConfigRepository", f = "FeatureConfigRepository.kt", l = {88}, m = "fetchInternal")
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
            return C3127g.this.j(this);
        }
    }

    /* JADX INFO: renamed from: rA.g$e */
    /* JADX INFO: compiled from: FeatureConfigRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.featureconfig.FeatureConfigRepository", f = "FeatureConfigRepository.kt", l = {60, 64}, m = "getCurrentConfig")
    public static final class e<T extends InterfaceC3123c> extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C3127g.this.l(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rA.g$f */
    /* JADX INFO: compiled from: FeatureConfigRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, d2 = {"LrA/c;", "T", "Lry0/M;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.featureconfig.FeatureConfigRepository$getCurrentConfig$2$1", f = "FeatureConfigRepository.kt", l = {}, m = "invokeSuspend")
    public static final class f<T> extends SuspendLambda implements Function2<ry0.M, Continuation<? super T>, Object> {
        public int C;
        public final /* synthetic */ AbstractC3128h<T> E;
        public final /* synthetic */ String F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC3128h<T> abstractC3128h, String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.E = abstractC3128h;
            this.F = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3127g.this.new f(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return C3127g.this.o(this.E, this.F);
        }

        public final Object invoke(ry0.M m, Continuation<? super T> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: rA.g$g, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: FeatureConfigRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.featureconfig.FeatureConfigRepository$getCurrentConfig$2$config$1", f = "FeatureConfigRepository.kt", l = {108, 62}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public Object C;
        public int D;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3127g.this.new M(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
        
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
                int r1 = r4.D
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r5)
                goto L55
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                java.lang.Object r1 = r4.C
                java.lang.String r1 = (java.lang.String) r1
                kotlin.ResultKt.b(r5)
                goto L3c
            L22:
                kotlin.ResultKt.b(r5)
                rA.g r5 = ry0.C3127g.this
                Z40.a r5 = ry0.C3127g.e(r5)
                uy0.g r5 = r5.invoke()
                java.lang.String r1 = ""
                r4.C = r1
                r4.D = r3
                java.lang.Object r5 = uy0.i.I(r5, r4)
                if (r5 != r0) goto L3c
                goto L54
            L3c:
                if (r5 != 0) goto L3f
                r5 = r1
            L3f:
                java.lang.String r5 = (java.lang.String) r5
                rA.g r1 = ry0.C3127g.this
                boolean r3 = kotlin.text.StringsKt__StringsKt.z0(r5)
                if (r3 == 0) goto L57
                r5 = 0
                r4.C = r5
                r4.D = r2
                java.lang.Object r5 = ry0.C3127g.d(r1, r4)
                if (r5 != r0) goto L55
            L54:
                return r0
            L55:
                java.lang.String r5 = (java.lang.String) r5
            L57:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3127g.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    static {
        String str;
        int i = b.a[Kp.d.INSTANCE.a().ordinal()];
        if (i != 1) {
            str = "https://t1-sandbox.kakaocdn.net/drawer/config/android/config_meta.json";
            if (i != 2 && i == 3) {
                str = "https://t1-beta.kakaocdn.net/drawer/config/android/config_meta.json";
            }
        } else {
            str = "https://t1.kakaocdn.net/drawer/config/android/config_meta.json";
        }
        g = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3127g() {
        C3122b c3122b = null;
        this(c3122b, 1, c3122b);
    }

    public static final Z40.a h() {
        return y2.C.z().R();
    }

    public static final Unit n(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        return Unit.a;
    }

    public static final Request p() {
        return new Request.a().p(g).b();
    }

    public final <T extends InterfaceC3123c> Object i(AbstractC3128h<T> abstractC3128h, Continuation<? super T> continuation) {
        return i.g(d0.b(), new c(abstractC3128h, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(kotlin.coroutines.Continuation<? super java.lang.String> r5) throws java.lang.IllegalStateException {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ry0.C3127g.d
            if (r0 == 0) goto L13
            r0 = r5
            rA.g$d r0 = (ry0.C3127g.d) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            rA.g$d r0 = new rA.g$d
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r5)
            goto L75
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r5)
            okhttp3.OkHttpClient r5 = new okhttp3.OkHttpClient
            r5.<init>()
            okhttp3.Request r2 = r4.m()
            okhttp3.Call r5 = r5.newCall(r2)
            okhttp3.Response r5 = r5.execute()
            boolean r2 = r5.isSuccessful()
            if (r2 == 0) goto L77
            okhttp3.m r5 = r5.body()
            if (r5 == 0) goto L5a
            java.lang.String r5 = r5.o()
            goto L5b
        L5a:
            r5 = 0
        L5b:
            if (r5 != 0) goto L5f
            java.lang.String r5 = ""
        L5f:
            int r2 = r5.length()
            if (r2 <= 0) goto L76
            Z40.a r4 = r4.k()
            r0.C = r5
            r0.F = r3
            java.lang.Object r4 = r4.set(r5, r0)
            if (r4 != r1) goto L74
            return r1
        L74:
            r4 = r5
        L75:
            return r4
        L76:
            return r5
        L77:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            int r5 = r5.code()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Failed to fetch config:) "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3127g.j(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Z40.a<String> k() {
        return (Z40.a) this.configPref.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
    
        if (r8 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends ry0.InterfaceC3123c> java.lang.Object l(ry0.AbstractC3128h<T> r7, kotlin.coroutines.Continuation<? super T> r8) throws kotlinx.serialization.SerializationException {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ry0.C3127g.e
            if (r0 == 0) goto L13
            r0 = r8
            rA.g$e r0 = (ry0.C3127g.e) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            rA.g$e r0 = new rA.g$e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.C
            r7 = r6
            rA.h r7 = (ry0.AbstractC3128h) r7
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L7b
        L32:
            r6 = move-exception
            goto L82
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r0.D
            rA.g r6 = (ry0.C3127g) r6
            java.lang.Object r7 = r0.C
            rA.h r7 = (ry0.AbstractC3128h) r7
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L63
        L48:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L32
            ry0.K r8 = ry0.d0.b()     // Catch: java.lang.Throwable -> L32
            rA.g$g r2 = new rA.g$g     // Catch: java.lang.Throwable -> L32
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L32
            r0.C = r7     // Catch: java.lang.Throwable -> L32
            r0.D = r6     // Catch: java.lang.Throwable -> L32
            r0.G = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r8 = ry0.i.g(r8, r2, r0)     // Catch: java.lang.Throwable -> L32
            if (r8 != r1) goto L63
            goto L7a
        L63:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L32
            ry0.K r2 = ry0.d0.a()     // Catch: java.lang.Throwable -> L32
            rA.g$f r4 = new rA.g$f     // Catch: java.lang.Throwable -> L32
            r4.<init>(r7, r8, r5)     // Catch: java.lang.Throwable -> L32
            r0.C = r7     // Catch: java.lang.Throwable -> L32
            r0.D = r5     // Catch: java.lang.Throwable -> L32
            r0.G = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r8 = ry0.i.g(r2, r4, r0)     // Catch: java.lang.Throwable -> L32
            if (r8 != r1) goto L7b
        L7a:
            return r1
        L7b:
            rA.c r8 = (ry0.InterfaceC3123c) r8     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = kotlin.Result.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L8c
        L82:
            kotlin.Result$Companion r8 = kotlin.Result.D
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            java.lang.Object r6 = kotlin.Result.b(r6)
        L8c:
            kotlin.Result.e(r6)
            rA.c r7 = r7.a()
            boolean r8 = kotlin.Result.g(r6)
            if (r8 == 0) goto L9a
            r6 = r7
        L9a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3127g.l(rA.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Request m() {
        return (Request) this.request.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public final <T extends InterfaceC3123c> T o(AbstractC3128h<T> abstractC3128h, String str) throws SerializationException {
        JsonObject jsonObjectO;
        JsonElement jsonElement = (JsonElement) k.o(this.json.h(str)).get(abstractC3128h.getName());
        if (jsonElement != null && (jsonObjectO = k.o(jsonElement)) != null) {
            return (T) this.json.d((My0.c) abstractC3128h.c(), jsonObjectO);
        }
        throw new SerializationException("Missing " + abstractC3128h.getName());
    }

    public C3127g(C3122b c3122b) {
        Intrinsics.j(c3122b, "dailyRandomTimeScheduler");
        this.dailyRandomTimeScheduler = c3122b;
        this.request = LazyKt__LazyJVMKt.b(new Function0() { // from class: rA.d
            public final Object invoke() {
                return C3127g.p();
            }
        });
        this.configPref = LazyKt__LazyJVMKt.b(new Function0() { // from class: rA.e
            public final Object invoke() {
                return C3127g.h();
            }
        });
        this.json = w.b((Ry0.b) null, new Function1() { // from class: rA.f
            public final Object invoke(Object obj) {
                return C3127g.n((e) obj);
            }
        }, 1, (Object) null);
    }

    public /* synthetic */ C3127g(C3122b c3122b, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C3122b() : c3122b);
    }
}
