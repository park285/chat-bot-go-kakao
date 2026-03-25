package np;

import Ry0.e;
import Ry0.w;
import com.kakao.talk.commerce.api.response.ShopperBanner;
import com.kakao.talk.commerce.api.response.ShopperConfig;
import com.kakao.talk.commerce.api.response.ShopperConfigButton;
import com.kakao.talk.commerce.api.response.ShopperGnb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp.InterfaceC2893a;
import lp.C2895a;
import ry0.C0710j;
import uy0.g;
import uy0.h;

/* JADX INFO: compiled from: ShopperRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0013\u0010\u0010J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0015\u0010\fJ\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0016\u0010\u0010J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0017\u0010\fJ\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010+¨\u0006-"}, d2 = {"Lnp/b;", "", "Lkp/a;", "remoteDataSource", "Llp/a;", "localDataSource", "<init>", "(Lkp/a;Llp/a;)V", "", "consumedId", "", "n", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "Lcom/kakao/talk/commerce/api/response/ShopperGnb;", "i", "()Luy0/g;", "Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "d", "e", "uid", "l", "f", "m", "updateTime", "k", "(J)V", "h", "()J", "Lcom/kakao/talk/commerce/api/response/ShopperConfig;", "g", "a", "Lkp/a;", "getRemoteDataSource", "()Lkp/a;", "b", "Llp/a;", "getLocalDataSource", "()Llp/a;", "LRy0/b;", "c", "LRy0/b;", "json", "Lcom/kakao/talk/commerce/api/response/ShopperConfig;", "defaultShopperConfig", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2893a remoteDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C2895a localDataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Ry0.b json;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ShopperConfig defaultShopperConfig;

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements g<ShopperBanner> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: np.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0445a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: np.b$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.commerce.api.repository.ShopperRepository$getBanner$$inlined$map$1$2", f = "ShopperRepository.kt", l = {50}, m = "emit")
            public static final class C0446a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0446a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0445a.this.emit(null, this);
                }
            }

            public C0445a(h hVar) {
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
                    boolean r0 = r6 instanceof np.b.a.C0445a.C0446a
                    if (r0 == 0) goto L13
                    r0 = r6
                    np.b$a$a$a r0 = (np.b.a.C0445a.C0446a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    np.b$a$a$a r0 = new np.b$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    com.kakao.talk.commerce.api.response.ShopperConfig r5 = (com.kakao.talk.commerce.api.response.ShopperConfig) r5
                    com.kakao.talk.commerce.api.response.ShopperBanner r5 = r5.getBanner()
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: np.b.a.C0445a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0445a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: np.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0447b implements g<ShopperConfig> {
        public final /* synthetic */ g C;
        public final /* synthetic */ b D;

        /* JADX INFO: renamed from: np.b$b$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;
            public final /* synthetic */ b D;

            /* JADX INFO: renamed from: np.b$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.commerce.api.repository.ShopperRepository$getConfig$$inlined$map$1$2", f = "ShopperRepository.kt", l = {50}, m = "emit")
            public static final class C0448a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0448a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar, b bVar) {
                this.C = hVar;
                this.D = bVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof np.b.C0447b.a.C0448a
                    if (r0 == 0) goto L13
                    r0 = r7
                    np.b$b$a$a r0 = (np.b.C0447b.a.C0448a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    np.b$b$a$a r0 = new np.b$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r7)
                    goto L77
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.b(r7)
                    uy0.h r7 = r5.C
                    java.lang.String r6 = (java.lang.String) r6
                    np.b r2 = r5.D
                    kotlin.Result$Companion r4 = kotlin.Result.D     // Catch: java.lang.Throwable -> L56
                    Ry0.b r2 = np.b.c(r2)     // Catch: java.lang.Throwable -> L56
                    r2.a()     // Catch: java.lang.Throwable -> L56
                    com.kakao.talk.commerce.api.response.ShopperConfig$Companion r4 = com.kakao.talk.commerce.api.response.ShopperConfig.INSTANCE     // Catch: java.lang.Throwable -> L56
                    kotlinx.serialization.KSerializer r4 = r4.serializer()     // Catch: java.lang.Throwable -> L56
                    My0.c r4 = (My0.c) r4     // Catch: java.lang.Throwable -> L56
                    java.lang.Object r6 = r2.c(r4, r6)     // Catch: java.lang.Throwable -> L56
                    com.kakao.talk.commerce.api.response.ShopperConfig r6 = (com.kakao.talk.commerce.api.response.ShopperConfig) r6     // Catch: java.lang.Throwable -> L56
                    java.lang.Object r6 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L56
                    goto L61
                L56:
                    r6 = move-exception
                    kotlin.Result$Companion r2 = kotlin.Result.D
                    java.lang.Object r6 = kotlin.ResultKt.a(r6)
                    java.lang.Object r6 = kotlin.Result.b(r6)
                L61:
                    np.b r5 = r5.D
                    com.kakao.talk.commerce.api.response.ShopperConfig r5 = np.b.b(r5)
                    boolean r2 = kotlin.Result.g(r6)
                    if (r2 == 0) goto L6e
                    r6 = r5
                L6e:
                    r0.D = r3
                    java.lang.Object r5 = r7.emit(r6, r0)
                    if (r5 != r1) goto L77
                    return r1
                L77:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: np.b.C0447b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0447b(g gVar, b bVar) {
            this.C = gVar;
            this.D = bVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements g<ShopperGnb> {
        public final /* synthetic */ g C;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: np.b$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.commerce.api.repository.ShopperRepository$getOptionsMenu$$inlined$map$1$2", f = "ShopperRepository.kt", l = {50}, m = "emit")
            public static final class C0449a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0449a(Continuation continuation) {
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
                    boolean r0 = r6 instanceof np.b.c.a.C0449a
                    if (r0 == 0) goto L13
                    r0 = r6
                    np.b$c$a$a r0 = (np.b.c.a.C0449a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    np.b$c$a$a r0 = new np.b$c$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    com.kakao.talk.commerce.api.response.ShopperConfig r5 = (com.kakao.talk.commerce.api.response.ShopperConfig) r5
                    com.kakao.talk.commerce.api.response.ShopperGnb r5 = r5.getGnb()
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: np.b.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: ShopperRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.commerce.api.repository.ShopperRepository", f = "ShopperRepository.kt", l = {49, 50}, m = "updateBannerConsumedId")
    public static final class d extends ContinuationImpl {
        public Object C;
        public long D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return b.this.l(0L, this);
        }
    }

    /* JADX INFO: compiled from: ShopperRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.commerce.api.repository.ShopperRepository", f = "ShopperRepository.kt", l = {59, 60}, m = "updateBannerLastShownId")
    public static final class e extends ContinuationImpl {
        public Object C;
        public long D;
        public /* synthetic */ Object E;
        public int G;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return b.this.m(0L, this);
        }
    }

    /* JADX INFO: compiled from: ShopperRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.commerce.api.repository.ShopperRepository", f = "ShopperRepository.kt", l = {29, 31}, m = "updateConfig")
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
            return b.this.n(0L, this);
        }
    }

    public b(InterfaceC2893a interfaceC2893a, C2895a c2895a) {
        Intrinsics.j(interfaceC2893a, "remoteDataSource");
        Intrinsics.j(c2895a, "localDataSource");
        this.remoteDataSource = interfaceC2893a;
        this.localDataSource = c2895a;
        this.json = w.b((Ry0.b) null, new Function1() { // from class: np.a
            public final Object invoke(Object obj) {
                return b.j((e) obj);
            }
        }, 1, (Object) null);
        String str = C0710j.b1;
        this.defaultShopperConfig = new ShopperConfig(new ShopperGnb(CollectionsKt.listOf(new ShopperConfigButton[]{new ShopperConfigButton("search", "https://" + str + "/kctab/v2/search"), new ShopperConfigButton("my", "https://" + str + "/kctab/my/home"), new ShopperConfigButton("config", "")})), null);
    }

    public static final Unit j(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.k(true);
        eVar.g(true);
        return Unit.a;
    }

    public final g<ShopperBanner> d() {
        return new a(g());
    }

    public final g<Long> e() {
        return this.localDataSource.a();
    }

    public final g<Long> f() {
        return this.localDataSource.b();
    }

    public final g<ShopperConfig> g() {
        return new C0447b(this.localDataSource.c(), this);
    }

    public final long h() {
        return this.localDataSource.d();
    }

    public final g<ShopperGnb> i() {
        return new c(g());
    }

    public final void k(long updateTime) {
        this.localDataSource.e(updateTime);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.f(r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(long r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof np.b.d
            if (r0 == 0) goto L13
            r0 = r9
            np.b$d r0 = (np.b.d) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            np.b$d r0 = new np.b$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r9)
            goto L6a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            long r7 = r0.D
            java.lang.Object r6 = r0.C
            np.b r6 = (np.b) r6
            kotlin.ResultKt.b(r9)
            goto L52
        L3e:
            kotlin.ResultKt.b(r9)
            uy0.g r9 = r6.e()
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r9 = uy0.i.G(r9, r0)
            if (r9 != r1) goto L52
            goto L69
        L52:
            java.lang.Number r9 = (java.lang.Number) r9
            long r4 = r9.longValue()
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 >= 0) goto L6d
            lp.a r6 = r6.localDataSource
            r9 = 0
            r0.C = r9
            r0.G = r3
            java.lang.Object r6 = r6.f(r7, r0)
            if (r6 != r1) goto L6a
        L69:
            return r1
        L6a:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: np.b.l(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.g(r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(long r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof np.b.e
            if (r0 == 0) goto L13
            r0 = r9
            np.b$e r0 = (np.b.e) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            np.b$e r0 = new np.b$e
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r9)
            goto L6a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            long r7 = r0.D
            java.lang.Object r6 = r0.C
            np.b r6 = (np.b) r6
            kotlin.ResultKt.b(r9)
            goto L52
        L3e:
            kotlin.ResultKt.b(r9)
            uy0.g r9 = r6.f()
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r9 = uy0.i.G(r9, r0)
            if (r9 != r1) goto L52
            goto L69
        L52:
            java.lang.Number r9 = (java.lang.Number) r9
            long r4 = r9.longValue()
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 >= 0) goto L6d
            lp.a r6 = r6.localDataSource
            r9 = 0
            r0.C = r9
            r0.G = r3
            java.lang.Object r6 = r6.g(r7, r0)
            if (r6 != r1) goto L6a
        L69:
            return r1
        L6a:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: np.b.m(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r5.h(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(long r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof np.b.f
            if (r0 == 0) goto L13
            r0 = r8
            np.b$f r0 = (np.b.f) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            np.b$f r0 = new np.b$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r8)
            goto L6d
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.C
            np.b r5 = (np.b) r5
            kotlin.ResultKt.b(r8)
            goto L4c
        L3c:
            kotlin.ResultKt.b(r8)
            kp.a r8 = r5.remoteDataSource
            r0.C = r5
            r0.F = r4
            java.lang.Object r8 = r8.b(r6, r0)
            if (r8 != r1) goto L4c
            goto L6c
        L4c:
            com.kakao.talk.commerce.api.response.ShopperConfig r8 = (com.kakao.talk.commerce.api.response.ShopperConfig) r8
            Ry0.b r6 = r5.json
            r6.a()
            com.kakao.talk.commerce.api.response.ShopperConfig$Companion r7 = com.kakao.talk.commerce.api.response.ShopperConfig.INSTANCE
            kotlinx.serialization.KSerializer r7 = r7.serializer()
            My0.p r7 = (My0.p) r7
            java.lang.String r6 = r6.b(r7, r8)
            lp.a r5 = r5.localDataSource
            r7 = 0
            r0.C = r7
            r0.F = r3
            java.lang.Object r5 = r5.h(r6, r0)
            if (r5 != r1) goto L6d
        L6c:
            return r1
        L6d:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: np.b.n(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
