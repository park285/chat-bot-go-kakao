package ry0;

import c3.h;
import h3.c;
import h3.f;
import h3.i;
import h3.j;
import iq.EnumC2825b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import s90.a;
import uy0.g;

/* JADX INFO: renamed from: k90.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LockStorageDelegate.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b2\u0016\u0010\u0018\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u001f\u0010\u001e\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u0018\u0010\u001f\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006,"}, d2 = {"Lk90/c;", "", "Lc3/h;", "Lh3/f;", "preferences", "Ls90/a;", "crypto", "Ljava/util/concurrent/ConcurrentHashMap;", "", "memoryCache", "<init>", "(Lc3/h;Ls90/a;Ljava/util/concurrent/ConcurrentHashMap;)V", "key", "h", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function0;", "generator", "l", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/String;", "value", "", "o", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function1;", "transform", "p", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "m", "n", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "i", "(Ljava/lang/String;)Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "a", "Lc3/h;", "b", "Ls90/a;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "d", "lockMap", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2878c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final h<f> preferences;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a crypto;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, String> memoryCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, ReentrantReadWriteLock> lockMap;

    /* JADX INFO: renamed from: k90.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: LockStorageDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate$clear$1$1", f = "LockStorageDelegate.kt", l = {143}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(String str, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2878c.this.new M(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2878c c2878c = C2878c.this;
                String str = this.E;
                this.C = 1;
                if (c2878c.g(str, this) == objF) {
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

    /* JADX INFO: renamed from: k90.c$b */
    /* JADX INFO: compiled from: LockStorageDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate", f = "LockStorageDelegate.kt", l = {187}, m = "deleteDiskKey")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C2878c.this.g(null, this);
        }
    }

    /* JADX INFO: renamed from: k90.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LockStorageDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "pf", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate$deleteDiskKey$2$1", f = "LockStorageDelegate.kt", l = {}, m = "invokeSuspend")
    public static final class C0428c extends SuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0428c(String str, Continuation<? super C0428c> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0428c c0428c = new C0428c(this.E, continuation);
            c0428c.D = obj;
            return c0428c;
        }

        public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ((c) this.D).j(i.g(this.E));
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: k90.c$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: LockStorageDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate$loadFromDiskBlocking$1", f = "LockStorageDelegate.kt", l = {153, 159}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2879d extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ String F;

        /* JADX INFO: renamed from: k90.c$d$a */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements g<String> {
            public final /* synthetic */ g C;
            public final /* synthetic */ String D;

            /* JADX INFO: renamed from: k90.c$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0429a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ String D;

                /* JADX INFO: renamed from: k90.c$d$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate$loadFromDiskBlocking$1$invokeSuspend$$inlined$map$1$2", f = "LockStorageDelegate.kt", l = {50}, m = "emit")
                public static final class C0430a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0430a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0429a.this.emit(null, this);
                    }
                }

                public C0429a(uy0.h hVar, String str) {
                    this.C = hVar;
                    this.D = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ry0.C2878c.C2879d.a.C0429a.C0430a
                        if (r0 == 0) goto L13
                        r0 = r6
                        k90.c$d$a$a$a r0 = (ry0.C2878c.C2879d.a.C0429a.C0430a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        k90.c$d$a$a$a r0 = new k90.c$d$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r6 = r4.C
                        h3.f r5 = (h3.f) r5
                        java.lang.String r4 = r4.D
                        h3.f$a r4 = h3.i.g(r4)
                        java.lang.Object r4 = r5.c(r4)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L4b
                        return r1
                    L4b:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C2878c.C2879d.a.C0429a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(g gVar, String str) {
                this.C = gVar;
                this.D = str;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0429a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2879d(String str, Continuation<? super C2879d> continuation) {
            super(2, continuation);
            this.F = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2879d c2879d = C2878c.this.new C2879d(this.F, continuation);
            c2879d.D = obj;
            return c2879d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
        
            if (r1.g(r3, r7) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r7.C
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.b(r8)
                goto L7b
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                java.lang.Object r1 = r7.D
                ry0.M r1 = (ry0.M) r1
                kotlin.ResultKt.b(r8)
                goto L46
            L23:
                kotlin.ResultKt.b(r8)
                java.lang.Object r8 = r7.D
                ry0.M r8 = (ry0.M) r8
                k90.c r1 = ry0.C2878c.this
                c3.h r1 = ry0.C2878c.e(r1)
                uy0.g r1 = r1.getData()
                java.lang.String r5 = r7.F
                k90.c$d$a r6 = new k90.c$d$a
                r6.<init>(r1, r5)
                r7.D = r8
                r7.C = r3
                java.lang.Object r8 = uy0.i.I(r6, r7)
                if (r8 != r0) goto L46
                goto L7a
            L46:
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L7d
                k90.c r1 = ry0.C2878c.this
                java.lang.String r3 = r7.F
                kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L5d
                s90.a r5 = ry0.C2878c.d(r1)     // Catch: java.lang.Throwable -> L5d
                java.lang.String r8 = r5.b(r8)     // Catch: java.lang.Throwable -> L5d
                java.lang.Object r8 = kotlin.Result.b(r8)     // Catch: java.lang.Throwable -> L5d
                goto L68
            L5d:
                r8 = move-exception
                kotlin.Result$Companion r5 = kotlin.Result.D
                java.lang.Object r8 = kotlin.ResultKt.a(r8)
                java.lang.Object r8 = kotlin.Result.b(r8)
            L68:
                java.lang.Throwable r5 = kotlin.Result.e(r8)
                if (r5 != 0) goto L70
                r4 = r8
                goto L7b
            L70:
                r7.D = r4
                r7.C = r2
                java.lang.Object r7 = ry0.C2878c.c(r1, r3, r7)
                if (r7 != r0) goto L7b
            L7a:
                return r0
            L7b:
                java.lang.String r4 = (java.lang.String) r4
            L7d:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2878c.C2879d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: k90.c$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: LockStorageDelegate.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Lkotlin/Result;", "Lh3/f;", "<anonymous>", "(Lry0/M;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate$saveToDiskBlocking$1", f = "LockStorageDelegate.kt", l = {170}, m = "invokeSuspend")
    public static final class C2880e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Result<? extends f>>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ String E;
        public final /* synthetic */ C2878c F;
        public final /* synthetic */ String G;

        /* JADX INFO: renamed from: k90.c$e$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: LockStorageDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh3/c;", "pf", "", "<anonymous>", "(Lh3/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate$saveToDiskBlocking$1$1$1", f = "LockStorageDelegate.kt", l = {}, m = "invokeSuspend")
        public static final class C0431a extends SuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ f.a<String> E;
            public final /* synthetic */ C2878c F;
            public final /* synthetic */ String G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0431a(f.a<String> aVar, C2878c c2878c, String str, Continuation<? super C0431a> continuation) {
                super(2, continuation);
                this.E = aVar;
                this.F = c2878c;
                this.G = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0431a c0431a = new C0431a(this.E, this.F, this.G, continuation);
                c0431a.D = obj;
                return c0431a;
            }

            public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                c cVar = (c) this.D;
                String str = (String) cVar.c(this.E);
                if (str != null && StringsKt__StringsKt.z0(str)) {
                    cVar.j(this.E);
                }
                cVar.k(this.E, this.F.crypto.c(this.G));
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2880e(String str, C2878c c2878c, String str2, Continuation<? super C2880e> continuation) {
            super(2, continuation);
            this.E = str;
            this.F = c2878c;
            this.G = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2880e c2880e = new C2880e(this.E, this.F, this.G, continuation);
            c2880e.D = obj;
            return c2880e;
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objB;
            Object objF = rx0.a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    String str = this.E;
                    C2878c c2878c = this.F;
                    String str2 = this.G;
                    Result.Companion companion = Result.D;
                    f.a aVarG = i.g(str);
                    h hVar = c2878c.preferences;
                    C0431a c0431a = new C0431a(aVarG, c2878c, str2, null);
                    this.C = 1;
                    obj = j.a(hVar, c0431a, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                objB = Result.b((f) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Throwable thE = Result.e(objB);
            if (thE == null) {
                return Result.a(objB);
            }
            throw thE;
        }

        public final Object invoke(ry0.M m, Continuation<? super Result<? extends f>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: k90.c$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: LockStorageDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.storage.LockStorageDelegate$update$1$1", f = "LockStorageDelegate.kt", l = {EnumC2825b.GCM_TAG_BITS_LENGTH}, m = "invokeSuspend")
    public static final class C2881f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2881f(String str, Continuation<? super C2881f> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2878c.this.new C2881f(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2878c c2878c = C2878c.this;
                String str = this.E;
                this.C = 1;
                if (c2878c.g(str, this) == objF) {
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

    public C2878c(h<f> hVar, a aVar, ConcurrentHashMap<String, String> concurrentHashMap) {
        Intrinsics.j(hVar, "preferences");
        Intrinsics.j(aVar, "crypto");
        Intrinsics.j(concurrentHashMap, "memoryCache");
        this.preferences = hVar;
        this.crypto = aVar;
        this.memoryCache = concurrentHashMap;
        this.lockMap = new ConcurrentHashMap<>();
    }

    public static final ReentrantReadWriteLock j(String str) {
        Intrinsics.j(str, "it");
        return new ReentrantReadWriteLock();
    }

    public static final ReentrantReadWriteLock k(Function1 function1, Object obj) {
        return (ReentrantReadWriteLock) function1.invoke(obj);
    }

    public final void f(String key) {
        Intrinsics.j(key, "key");
        ReentrantReadWriteLock reentrantReadWriteLockI = i(key);
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLockI.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLockI.getWriteHoldCount() == 0 ? reentrantReadWriteLockI.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLockI.writeLock();
        writeLock.lock();
        try {
            i.f((CoroutineContext) null, new M(key, null), 1, (Object) null);
            this.memoryCache.remove(key);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C2878c.b
            if (r0 == 0) goto L13
            r0 = r6
            k90.c$b r0 = (ry0.C2878c.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            k90.c$b r0 = new k90.c$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L4d
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4d
            c3.h<h3.f> r4 = r4.preferences     // Catch: java.lang.Throwable -> L4d
            k90.c$c r6 = new k90.c$c     // Catch: java.lang.Throwable -> L4d
            r2 = 0
            r6.<init>(r5, r2)     // Catch: java.lang.Throwable -> L4d
            r0.E = r3     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r6 = h3.j.a(r4, r6, r0)     // Catch: java.lang.Throwable -> L4d
            if (r6 != r1) goto L47
            return r1
        L47:
            h3.f r6 = (h3.f) r6     // Catch: java.lang.Throwable -> L4d
            kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L4d
            goto L57
        L4d:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            kotlin.Result.b(r4)
        L57:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2878c.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String h(String key) {
        Intrinsics.j(key, "key");
        ReentrantReadWriteLock reentrantReadWriteLockI = i(key);
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLockI.readLock();
        lock.lock();
        try {
            String str = this.memoryCache.get(key);
            if (str != null) {
                return str;
            }
            lock.unlock();
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLockI.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLockI.getWriteHoldCount() == 0 ? reentrantReadWriteLockI.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLockI.writeLock();
            writeLock.lock();
            try {
                String str2 = this.memoryCache.get(key);
                if (str2 != null) {
                    return str2;
                }
                String strM = m(key);
                if (strM != null) {
                    this.memoryCache.put(key, strM);
                } else {
                    strM = null;
                }
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                return strM;
            } finally {
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
            }
        } finally {
            lock.unlock();
        }
    }

    public final ReentrantReadWriteLock i(String key) {
        ConcurrentHashMap<String, ReentrantReadWriteLock> concurrentHashMap = this.lockMap;
        final Function1 function1 = new Function1() { // from class: k90.a
            public final Object invoke(Object obj) {
                return C2878c.j((String) obj);
            }
        };
        ReentrantReadWriteLock reentrantReadWriteLockComputeIfAbsent = concurrentHashMap.computeIfAbsent(key, new Function() { // from class: k90.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C2878c.k(function1, obj);
            }
        });
        Intrinsics.i(reentrantReadWriteLockComputeIfAbsent, "computeIfAbsent(...)");
        return reentrantReadWriteLockComputeIfAbsent;
    }

    public final String l(String key, Function0<String> generator) {
        Intrinsics.j(key, "key");
        Intrinsics.j(generator, "generator");
        ReentrantReadWriteLock reentrantReadWriteLockI = i(key);
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLockI.readLock();
        lock.lock();
        try {
            String str = this.memoryCache.get(key);
            if (str != null) {
                return str;
            }
            lock.unlock();
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLockI.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLockI.getWriteHoldCount() == 0 ? reentrantReadWriteLockI.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLockI.writeLock();
            writeLock.lock();
            try {
                String str2 = this.memoryCache.get(key);
                if (str2 != null) {
                    while (i < readHoldCount) {
                        lock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return str2;
                }
                String strM = m(key);
                if (strM == null || StringsKt__StringsKt.z0(strM)) {
                    strM = (String) generator.invoke();
                    n(key, strM);
                    this.memoryCache.put(key, strM);
                } else {
                    this.memoryCache.put(key, strM);
                }
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                return strM;
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        } finally {
            lock.unlock();
        }
    }

    public final String m(String key) {
        return (String) i.f((CoroutineContext) null, new C2879d(key, null), 1, (Object) null);
    }

    public final void n(String key, String value) {
        i.f((CoroutineContext) null, new C2880e(key, this, value, null), 1, (Object) null);
    }

    public final void o(String key, String value) {
        Intrinsics.j(key, "key");
        if (value == null || StringsKt__StringsKt.z0(value)) {
            f(key);
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLockI = i(key);
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLockI.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLockI.getWriteHoldCount() == 0 ? reentrantReadWriteLockI.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLockI.writeLock();
        writeLock.lock();
        try {
            n(key, value);
            this.memoryCache.put(key, value);
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final String p(String key, Function1<? super String, String> transform) {
        Intrinsics.j(key, "key");
        Intrinsics.j(transform, "transform");
        ReentrantReadWriteLock reentrantReadWriteLockI = i(key);
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLockI.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLockI.getWriteHoldCount() == 0 ? reentrantReadWriteLockI.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLockI.writeLock();
        writeLock.lock();
        try {
            String strM = this.memoryCache.get(key);
            if (strM == null && (strM = m(key)) != null && !StringsKt__StringsKt.z0(strM)) {
                this.memoryCache.put(key, strM);
            }
            String str = (String) transform.invoke(strM);
            if (str == null || StringsKt__StringsKt.z0(str)) {
                i.f((CoroutineContext) null, new C2881f(key, null), 1, (Object) null);
                this.memoryCache.remove(key);
            } else {
                n(key, str);
                this.memoryCache.put(key, str);
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            return str;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}
