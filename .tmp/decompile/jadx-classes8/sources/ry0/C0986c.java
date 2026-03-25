package ry0;

import Cy0.a;
import Cy0.g;
import Yq.j;
import iq.EnumC2825b;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import r50.h;
import uy0.i;

/* JADX INFO: renamed from: Rq.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Me.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\bÂ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0010\u0010\tJ\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010&\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0018\u0010(\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010'R\u0014\u0010*\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010\u000f\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010,R\u0014\u0010/\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010.R\u0014\u0010\u0012\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0016R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0011018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010.R\u0014\u00107\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010.R\u0014\u00109\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0016¨\u0006:"}, d2 = {"LRq/c;", "LRq/b;", "<init>", "()V", "", "d", "", "userId", "k", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "(J)Z", "accountId", "e", "", "country", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "decryptedUserId", "LCy0/a;", "c", "LCy0/a;", "userIdMutex", "Ljava/lang/Long;", "cachedAccountId", "accountIdMutex", "Ljava/lang/String;", "cachedCustomCountry", "g", "customCountryMutex", "getUserId", "()J", "l", "()Z", "isAccountAvailable", "m", "Luy0/g;", "j", "()Luy0/g;", "countryAsFlow", "i", "isKoreanUser", "isJapanUser", "a", "localeText", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class C0986c implements InterfaceC0985b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static volatile long decryptedUserId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile Long cachedAccountId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static volatile String cachedCustomCountry;
    public static final C0986c a = new C0986c();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final a userIdMutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final a accountIdMutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final a customCountryMutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: Rq.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: Me.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)J"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.preferences.MeImpl$accountId$1$1", f = "Me.kt", l = {233, 169}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Long>, Object> {
        public Object C;
        public Object D;
        public int E;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0986c.this.new M(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x006b A[Catch: all -> 0x001b, TryCatch #1 {all -> 0x001b, blocks: (B:7:0x0017, B:21:0x0067, B:23:0x006b, B:25:0x0072), top: B:34:0x0017 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.E
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L33
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r0 = r6.D
                Rq.c r0 = (ry0.C0986c) r0
                java.lang.Object r6 = r6.C
                Cy0.a r6 = (Cy0.a) r6
                kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L1b
                goto L67
            L1b:
                r7 = move-exception
                goto L85
            L1e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L26:
                java.lang.Object r1 = r6.D
                Rq.c r1 = (ry0.C0986c) r1
                java.lang.Object r3 = r6.C
                Cy0.a r3 = (Cy0.a) r3
                kotlin.ResultKt.b(r7)
                r7 = r3
                goto L49
            L33:
                kotlin.ResultKt.b(r7)
                Cy0.a r7 = ry0.C0986c.n()
                Rq.c r1 = ry0.C0986c.this
                r6.C = r7
                r6.D = r1
                r6.E = r3
                java.lang.Object r3 = r7.j(r4, r6)
                if (r3 != r0) goto L49
                goto L63
            L49:
                Yq.j r3 = Yq.j.C     // Catch: java.lang.Throwable -> L81
                Yq.a r3 = r3.j()     // Catch: java.lang.Throwable -> L81
                Z40.b r3 = r3.b()     // Catch: java.lang.Throwable -> L81
                uy0.g r3 = r3.invoke()     // Catch: java.lang.Throwable -> L81
                r6.C = r7     // Catch: java.lang.Throwable -> L81
                r6.D = r1     // Catch: java.lang.Throwable -> L81
                r6.E = r2     // Catch: java.lang.Throwable -> L81
                java.lang.Object r6 = uy0.i.G(r3, r6)     // Catch: java.lang.Throwable -> L81
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                r5 = r7
                r7 = r6
                r6 = r5
            L67:
                java.lang.Long r7 = (java.lang.Long) r7     // Catch: java.lang.Throwable -> L1b
                if (r7 == 0) goto L70
                long r0 = r7.longValue()     // Catch: java.lang.Throwable -> L1b
                goto L72
            L70:
                r0 = 0
            L72:
                java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.e(r0)     // Catch: java.lang.Throwable -> L1b
                ry0.C0986c.r(r7)     // Catch: java.lang.Throwable -> L1b
                java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.e(r0)     // Catch: java.lang.Throwable -> L1b
                r6.k(r4)
                return r7
            L81:
                r6 = move-exception
                r5 = r7
                r7 = r6
                r6 = r5
            L85:
                r6.k(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0986c.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Long> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Rq.c$b */
    /* JADX INFO: compiled from: Me.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.MeImpl", f = "Me.kt", l = {233}, m = "clearUserIdCacheData")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C0986c.this.f(this);
        }
    }

    /* JADX INFO: renamed from: Rq.c$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: Me.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.preferences.MeImpl$country$1$1", f = "Me.kt", l = {233, 192}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0987c extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public Object C;
        public Object D;
        public int E;

        public C0987c(Continuation<? super C0987c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0986c.this.new C0987c(continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            a aVar;
            C0986c c0986c;
            Throwable th;
            a aVar2;
            Object objF = rx0.a.f();
            int i = this.E;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    aVar = C0986c.customCountryMutex;
                    c0986c = C0986c.this;
                    this.C = aVar;
                    this.D = c0986c;
                    this.E = 1;
                    if (aVar.j((Object) null, this) != objF) {
                    }
                    return objF;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (a) this.C;
                    try {
                        ResultKt.b(obj);
                        String str = (String) obj;
                        C0986c.cachedCustomCountry = str;
                        aVar2.k((Object) null);
                        return str;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.k((Object) null);
                        throw th;
                    }
                }
                c0986c = (C0986c) this.D;
                a aVar3 = (a) this.C;
                ResultKt.b(obj);
                aVar = aVar3;
                uy0.g gVarInvoke = j.C.j().d().invoke();
                this.C = aVar;
                this.D = c0986c;
                this.E = 2;
                Object objG = i.G(gVarInvoke, this);
                if (objG != objF) {
                    a aVar4 = aVar;
                    obj = objG;
                    aVar2 = aVar4;
                    String str2 = (String) obj;
                    C0986c.cachedCustomCountry = str2;
                    aVar2.k((Object) null);
                    return str2;
                }
                return objF;
            } catch (Throwable th3) {
                a aVar5 = aVar;
                th = th3;
                aVar2 = aVar5;
                aVar2.k((Object) null);
                throw th;
            }
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Rq.c$d */
    /* JADX INFO: compiled from: Me.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.MeImpl", f = "Me.kt", l = {233, 179}, m = "setAccountId")
    public static final class d extends ContinuationImpl {
        public long C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C0986c.this.e(0L, this);
        }
    }

    /* JADX INFO: renamed from: Rq.c$e */
    /* JADX INFO: compiled from: Me.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.MeImpl", f = "Me.kt", l = {233, 204}, m = "setCountry")
    public static final class e extends ContinuationImpl {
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
            return C0986c.this.b(null, this);
        }
    }

    /* JADX INFO: renamed from: Rq.c$f */
    /* JADX INFO: compiled from: Me.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.MeImpl", f = "Me.kt", l = {233, 146}, m = "setUserId")
    public static final class f extends ContinuationImpl {
        public long C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C0986c.this.k(0L, this);
        }
    }

    /* JADX INFO: renamed from: Rq.c$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: Me.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)J"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.preferences.MeImpl$userId$3", f = "Me.kt", l = {233, EnumC2825b.GCM_TAG_BITS_LENGTH, 136}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0988g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Long>, Object> {
        public Object C;
        public int D;

        public C0988g(Continuation<? super C0988g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0988g(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3, types: [Cy0.a] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5, types: [Cy0.a] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9, types: [Cy0.a] */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.D
                r3 = 0
                r5 = 3
                r6 = 2
                r7 = 1
                r8 = 0
                if (r2 == 0) goto L43
                if (r2 == r7) goto L3b
                if (r2 == r6) goto L2d
                if (r2 != r5) goto L25
                java.lang.Object r0 = r0.C
                r1 = r0
                Cy0.a r1 = (Cy0.a) r1
                kotlin.ResultKt.b(r18)     // Catch: java.lang.Throwable -> L22
                r0 = r18
                goto Lab
            L22:
                r0 = move-exception
                goto Lc4
            L25:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2d:
                java.lang.Object r2 = r0.C
                Cy0.a r2 = (Cy0.a) r2
                kotlin.ResultKt.b(r18)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                r6 = r18
                goto L78
            L37:
                r0 = move-exception
                r1 = r2
                goto Lc4
            L3b:
                java.lang.Object r2 = r0.C
                Cy0.a r2 = (Cy0.a) r2
                kotlin.ResultKt.b(r18)
                goto L55
            L43:
                kotlin.ResultKt.b(r18)
                Cy0.a r2 = ry0.C0986c.q()
                r0.C = r2
                r0.D = r7
                java.lang.Object r7 = r2.j(r8, r0)
                if (r7 != r1) goto L55
                goto La9
            L55:
                long r9 = ry0.C0986c.p()     // Catch: java.lang.Throwable -> L37
                int r7 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r7 <= 0) goto L5f
            L5d:
                r1 = r2
                goto Lbc
            L5f:
                Yq.j r7 = Yq.j.C     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                Yq.a r7 = r7.j()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                Z40.b r7 = r7.v()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                uy0.g r7 = r7.invoke()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                r0.C = r2     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                r0.D = r6     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                java.lang.Object r6 = uy0.i.G(r7, r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                if (r6 != r1) goto L78
                goto La9
            L78:
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                if (r6 == 0) goto L8b
                ar.b r9 = new ar.b     // Catch: java.lang.Throwable -> L37 java.lang.RuntimeException -> L8b java.lang.Exception -> L91
                r13 = 7
                r14 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r9.<init>(r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L37 java.lang.RuntimeException -> L8b java.lang.Exception -> L91
                java.lang.String r6 = r9.a(r6)     // Catch: java.lang.Throwable -> L37 java.lang.RuntimeException -> L8b java.lang.Exception -> L91
                goto L8c
            L8b:
                r6 = r8
            L8c:
                long r0 = r50.j.d(r6, r3)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L91
                goto Lb4
            L91:
                Yq.j r3 = Yq.j.C     // Catch: java.lang.Throwable -> L37
                Yq.a r3 = r3.j()     // Catch: java.lang.Throwable -> L37
                Z40.a r3 = r3.w()     // Catch: java.lang.Throwable -> L37
                uy0.g r3 = r3.invoke()     // Catch: java.lang.Throwable -> L37
                r0.C = r2     // Catch: java.lang.Throwable -> L37
                r0.D = r5     // Catch: java.lang.Throwable -> L37
                java.lang.Object r0 = uy0.i.G(r3, r0)     // Catch: java.lang.Throwable -> L37
                if (r0 != r1) goto Laa
            La9:
                return r1
            Laa:
                r1 = r2
            Lab:
                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L22
                long r2 = r0.longValue()     // Catch: java.lang.Throwable -> L22
                r15 = r2
                r2 = r1
                r0 = r15
            Lb4:
                ry0.C0986c.t(r0)     // Catch: java.lang.Throwable -> L37
                long r9 = ry0.C0986c.p()     // Catch: java.lang.Throwable -> L37
                goto L5d
            Lbc:
                java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.e(r9)     // Catch: java.lang.Throwable -> L22
                r1.k(r8)
                return r0
            Lc4:
                r1.k(r8)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0986c.C0988g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Long> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    @Override // ry0.InterfaceC0985b
    public String a() {
        String strA = h.a.a();
        if (StringsKt__StringsKt.z0(m())) {
            return strA;
        }
        String str = strA + "_" + m();
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC0985b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ry0.C0986c.e
            if (r0 == 0) goto L13
            r0 = r8
            Rq.c$e r0 = (ry0.C0986c.e) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Rq.c$e r0 = new Rq.c$e
            r0.<init>(r8)
        L18:
            java.lang.Object r6 = r0.E
            java.lang.Object r8 = rx0.a.f()
            int r1 = r0.G
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L4d
            if (r1 == r3) goto L3f
            if (r1 != r2) goto L37
            java.lang.Object r7 = r0.D
            Cy0.a r7 = (Cy0.a) r7
            java.lang.Object r8 = r0.C
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L35
            goto L78
        L35:
            r6 = move-exception
            goto L86
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            java.lang.Object r7 = r0.D
            Cy0.a r7 = (Cy0.a) r7
            java.lang.Object r1 = r0.C
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r6)
            r6 = r7
            r7 = r1
            goto L5f
        L4d:
            kotlin.ResultKt.b(r6)
            Cy0.a r6 = ry0.C0986c.customCountryMutex
            r0.C = r7
            r0.D = r6
            r0.G = r3
            java.lang.Object r1 = r6.j(r4, r0)
            if (r1 != r8) goto L5f
            goto L75
        L5f:
            Yq.j r1 = Yq.j.C     // Catch: java.lang.Throwable -> L82
            Yq.a r1 = r1.j()     // Catch: java.lang.Throwable -> L82
            Z40.a r1 = r1.d()     // Catch: java.lang.Throwable -> L82
            r0.C = r7     // Catch: java.lang.Throwable -> L82
            r0.D = r6     // Catch: java.lang.Throwable -> L82
            r0.G = r2     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = r1.set(r7, r0)     // Catch: java.lang.Throwable -> L82
            if (r0 != r8) goto L76
        L75:
            return r8
        L76:
            r8 = r7
            r7 = r6
        L78:
            ry0.C0986c.cachedCustomCountry = r8     // Catch: java.lang.Throwable -> L35
            kotlin.Unit r6 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L35
            r7.k(r4)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L82:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L86:
            r7.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0986c.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC0985b
    public boolean c() {
        return l() != 0;
    }

    @Override // ry0.InterfaceC0985b
    public void d() {
        getUserId();
        l();
        m();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC0985b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(long r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ry0.C0986c.d
            if (r0 == 0) goto L13
            r0 = r8
            Rq.c$d r0 = (ry0.C0986c.d) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Rq.c$d r0 = new Rq.c$d
            r0.<init>(r8)
        L18:
            java.lang.Object r5 = r0.E
            java.lang.Object r8 = rx0.a.f()
            int r1 = r0.G
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L48
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L35
            long r6 = r0.C
            java.lang.Object r8 = r0.D
            Cy0.a r8 = (Cy0.a) r8
            kotlin.ResultKt.b(r5)     // Catch: java.lang.Throwable -> L33
            goto L76
        L33:
            r5 = move-exception
            goto L87
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            long r6 = r0.C
            java.lang.Object r1 = r0.D
            Cy0.a r1 = (Cy0.a) r1
            kotlin.ResultKt.b(r5)
            r5 = r1
            goto L5a
        L48:
            kotlin.ResultKt.b(r5)
            Cy0.a r5 = ry0.C0986c.accountIdMutex
            r0.D = r5
            r0.C = r6
            r0.G = r3
            java.lang.Object r1 = r5.j(r4, r0)
            if (r1 != r8) goto L5a
            goto L74
        L5a:
            Yq.j r1 = Yq.j.C     // Catch: java.lang.Throwable -> L84
            Yq.a r1 = r1.j()     // Catch: java.lang.Throwable -> L84
            Z40.b r1 = r1.b()     // Catch: java.lang.Throwable -> L84
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r6)     // Catch: java.lang.Throwable -> L84
            r0.D = r5     // Catch: java.lang.Throwable -> L84
            r0.C = r6     // Catch: java.lang.Throwable -> L84
            r0.G = r2     // Catch: java.lang.Throwable -> L84
            java.lang.Object r0 = r1.set(r3, r0)     // Catch: java.lang.Throwable -> L84
            if (r0 != r8) goto L75
        L74:
            return r8
        L75:
            r8 = r5
        L76:
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.e(r6)     // Catch: java.lang.Throwable -> L33
            ry0.C0986c.cachedAccountId = r5     // Catch: java.lang.Throwable -> L33
            kotlin.Unit r5 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L33
            r8.k(r4)
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L84:
            r6 = move-exception
            r8 = r5
            r5 = r6
        L87:
            r8.k(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0986c.e(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof C0986c);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC0985b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ry0.C0986c.b
            if (r0 == 0) goto L13
            r0 = r5
            Rq.c$b r0 = (ry0.C0986c.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Rq.c$b r0 = new Rq.c$b
            r0.<init>(r5)
        L18:
            java.lang.Object r4 = r0.D
            java.lang.Object r5 = rx0.a.f()
            int r1 = r0.F
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r5 = r0.C
            Cy0.a r5 = (Cy0.a) r5
            kotlin.ResultKt.b(r4)
            goto L47
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.b(r4)
            Cy0.a r4 = ry0.C0986c.userIdMutex
            r0.C = r4
            r0.F = r2
            java.lang.Object r0 = r4.j(r3, r0)
            if (r0 != r5) goto L46
            return r5
        L46:
            r5 = r4
        L47:
            r0 = 0
            ry0.C0986c.decryptedUserId = r0     // Catch: java.lang.Throwable -> L53
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L53
            r5.k(r3)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L53:
            r4 = move-exception
            r5.k(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0986c.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC0985b
    public boolean g() {
        return Intrinsics.e(m(), "JP");
    }

    @Override // ry0.InterfaceC0985b
    public long getUserId() {
        Long lValueOf = Long.valueOf(decryptedUserId);
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        return lValueOf != null ? lValueOf.longValue() : ((Number) i.f((CoroutineContext) null, new C0988g(null), 1, (Object) null)).longValue();
    }

    @Override // ry0.InterfaceC0985b
    public boolean h(long userId) {
        return getUserId() == userId;
    }

    public int hashCode() {
        return -969997325;
    }

    @Override // ry0.InterfaceC0985b
    public boolean i() {
        return Intrinsics.e(m(), "KR");
    }

    @Override // ry0.InterfaceC0985b
    public uy0.g<String> j() {
        return j.C.j().d().invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC0985b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(long r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof ry0.C0986c.f
            if (r0 == 0) goto L13
            r0 = r14
            Rq.c$f r0 = (ry0.C0986c.f) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Rq.c$f r0 = new Rq.c$f
            r0.<init>(r14)
        L18:
            java.lang.Object r11 = r0.E
            java.lang.Object r14 = rx0.a.f()
            int r1 = r0.G
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L49
            if (r1 == r3) goto L3e
            if (r1 != r2) goto L36
            long r12 = r0.C
            java.lang.Object r14 = r0.D
            Cy0.a r14 = (Cy0.a) r14
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L33
            goto L85
        L33:
            r0 = move-exception
            r11 = r0
            goto L93
        L36:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3e:
            long r12 = r0.C
            java.lang.Object r1 = r0.D
            Cy0.a r1 = (Cy0.a) r1
            kotlin.ResultKt.b(r11)
            r11 = r1
            goto L5b
        L49:
            kotlin.ResultKt.b(r11)
            Cy0.a r11 = ry0.C0986c.userIdMutex
            r0.D = r11
            r0.C = r12
            r0.G = r3
            java.lang.Object r1 = r11.j(r4, r0)
            if (r1 != r14) goto L5b
            goto L83
        L5b:
            Yq.j r1 = Yq.j.C     // Catch: java.lang.Throwable -> L8f
            Yq.a r1 = r1.j()     // Catch: java.lang.Throwable -> L8f
            Z40.b r1 = r1.v()     // Catch: java.lang.Throwable -> L8f
            ar.b r5 = new ar.b     // Catch: java.lang.Throwable -> L8f
            r9 = 7
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = r5.b(r3)     // Catch: java.lang.Throwable -> L8f
            r0.D = r11     // Catch: java.lang.Throwable -> L8f
            r0.C = r12     // Catch: java.lang.Throwable -> L8f
            r0.G = r2     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r0 = r1.set(r3, r0)     // Catch: java.lang.Throwable -> L8f
            if (r0 != r14) goto L84
        L83:
            return r14
        L84:
            r14 = r11
        L85:
            ry0.C0986c.decryptedUserId = r12     // Catch: java.lang.Throwable -> L33
            kotlin.Unit r11 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L33
            r14.k(r4)
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L8f:
            r0 = move-exception
            r12 = r0
            r14 = r11
            r11 = r12
        L93:
            r14.k(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0986c.k(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC0985b
    public long l() {
        Long l = cachedAccountId;
        return l != null ? l.longValue() : ((Number) i.f((CoroutineContext) null, new M(null), 1, (Object) null)).longValue();
    }

    @Override // ry0.InterfaceC0985b
    public String m() {
        String str = cachedCustomCountry;
        return str == null ? (String) i.f((CoroutineContext) null, new C0987c(null), 1, (Object) null) : str;
    }

    public String toString() {
        return "MeImpl";
    }
}
