package ry0;

import P8.a;
import V8.c;
import Yq.j;
import android.content.Context;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import ry0.A0;
import ry0.K;
import ry0.d0;
import ry0.i;
import uy0.C;
import uy0.T;
import uy0.g;
import uy0.h;

/* JADX INFO: renamed from: Np.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TalkAdvertising.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(¨\u0006*"}, d2 = {"LNp/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/time/Duration;", "currentTimestamp", "LNp/a;", "f", "(Landroid/content/Context;J)LNp/a;", "", "i", "(Landroid/content/Context;)I", "Luy0/g;", "", "b", "Luy0/g;", "h", "()Luy0/g;", "availableGoogleAdId", "Luy0/C;", "c", "Luy0/C;", "cachedGoogleAdId", "d", "storedGoogleAdId", "e", "J", "fetchInterval", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "fetchTimestamp", "Lry0/A0;", "g", "Lry0/A0;", "fetchJob", "", "", "Ljava/util/List;", "EU_COUNTRIES", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0812c {
    public static final C0812c a = new C0812c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final g<Boolean> availableGoogleAdId = new C0087c(j.C.j().F().invoke());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final C<AdvertisingId> cachedGoogleAdId = T.a((Object) null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final C<AdvertisingId> storedGoogleAdId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final long fetchInterval;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final AtomicReference<Duration> fetchTimestamp;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static A0 fetchJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final List<String> EU_COUNTRIES;
    public static final int i;

    /* JADX INFO: renamed from: Np.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: TalkAdvertising.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ads.TalkAdvertising$fetch$1$2", f = "TalkAdvertising.kt", l = {73, 84}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ long E;
        public final /* synthetic */ Context F;

        /* JADX INFO: renamed from: Np.c$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: TalkAdvertising.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "LP8/a$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lry0/M;)LP8/a$a;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ads.TalkAdvertising$fetch$1$2$info$1", f = "TalkAdvertising.kt", l = {}, m = "invokeSuspend")
        public static final class C0086a extends SuspendLambda implements Function2<ry0.M, Continuation<? super a.a>, Object> {
            public int C;
            public final /* synthetic */ Context D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0086a(Context context, Continuation<? super C0086a> continuation) {
                super(2, continuation);
                this.D = context;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0086a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return a.a(this.D);
            }

            public final Object invoke(ry0.M m, Continuation<? super a.a> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(long j, Context context, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = j;
            this.F = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object value3;
            String str;
            AdvertisingId advertisingId;
            C c;
            Object value4;
            C c2;
            Object value5;
            Object objF = rx0.a.f();
            int i = this.D;
            try {
            } catch (GooglePlayServicesRepairableException unused) {
                C c3 = C0812c.cachedGoogleAdId;
                do {
                    value3 = c3.getValue();
                } while (!c3.compareAndSet(value3, (Object) null));
            } catch (IOException unused2) {
                C c4 = C0812c.cachedGoogleAdId;
                do {
                    value2 = c4.getValue();
                } while (!c4.compareAndSet(value2, (Object) null));
            } catch (Throwable unused3) {
                C c5 = C0812c.cachedGoogleAdId;
                do {
                    value = c5.getValue();
                } while (!c5.compareAndSet(value, new AdvertisingId(null, false, 3, null)));
                C0812c.fetchTimestamp.set(Duration.f(this.E));
            }
            if (i == 0) {
                ResultKt.b(obj);
                K kB = d0.b();
                C0086a c0086a = new C0086a(this.F, null);
                this.D = 1;
                obj = i.g(kB, c0086a, this);
                if (obj == objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                advertisingId = (AdvertisingId) this.C;
                ResultKt.b(obj);
                c = C0812c.cachedGoogleAdId;
                do {
                    value4 = c.getValue();
                } while (!c.compareAndSet(value4, advertisingId));
                c2 = C0812c.storedGoogleAdId;
                do {
                    value5 = c2.getValue();
                } while (!c2.compareAndSet(value5, advertisingId));
                C0812c.fetchTimestamp.set(Duration.f(this.E));
                return Unit.a;
            }
            ResultKt.b(obj);
            Intrinsics.i(obj, "withContext(...)");
            a.a aVar = (a.a) obj;
            String strA = aVar.a();
            if (strA == null) {
                strA = "";
            }
            AdvertisingId advertisingId2 = new AdvertisingId(strA, aVar.b());
            boolean limitAdTrackingEnabled = advertisingId2.getLimitAdTrackingEnabled();
            if (limitAdTrackingEnabled) {
                str = "t";
            } else {
                if (limitAdTrackingEnabled) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "f";
            }
            Z40.a<String> aVarH = j.C.j().h();
            String str2 = str + "|" + advertisingId2.getId();
            this.C = advertisingId2;
            this.D = 2;
            if (aVarH.set(str2, this) != objF) {
                advertisingId = advertisingId2;
                c = C0812c.cachedGoogleAdId;
                do {
                    value4 = c.getValue();
                } while (!c.compareAndSet(value4, advertisingId));
                c2 = C0812c.storedGoogleAdId;
                do {
                    value5 = c2.getValue();
                } while (!c2.compareAndSet(value5, advertisingId));
                C0812c.fetchTimestamp.set(Duration.f(this.E));
                return Unit.a;
            }
            return objF;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Np.c$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TalkAdvertising.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ads.TalkAdvertising$pair$1", f = "TalkAdvertising.kt", l = {53}, m = "invokeSuspend")
    public static final class C0813b extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C0813b(Continuation<? super C0813b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0813b(continuation);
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
            g gVarInvoke = j.C.j().h().invoke();
            this.C = 1;
            Object objG = uy0.i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Np.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0087c implements g<Boolean> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Np.c$c$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Np.c$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.ads.TalkAdvertising$special$$inlined$map$1$2", f = "TalkAdvertising.kt", l = {50}, m = "emit")
            public static final class C0088a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0088a(Continuation continuation) {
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
                    boolean r0 = r6 instanceof ry0.C0812c.C0087c.a.C0088a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Np.c$c$a$a r0 = (ry0.C0812c.C0087c.a.C0088a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Np.c$c$a$a r0 = new Np.c$c$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L63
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
                    if (r5 != 0) goto L55
                    java.util.List r5 = ry0.C0812c.c()
                    Kp.b r6 = Kp.b.a
                    Rq.b r6 = ry0.C0989d.a(r6)
                    java.lang.String r6 = r6.m()
                    boolean r5 = r5.contains(r6)
                    if (r5 != 0) goto L53
                    goto L55
                L53:
                    r5 = 0
                    goto L56
                L55:
                    r5 = r3
                L56:
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L63
                    return r1
                L63:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C0812c.C0087c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0087c(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    static {
        Object value;
        AdvertisingId advertisingId;
        C<AdvertisingId> cA = T.a(new AdvertisingId(null, false, 3, null));
        storedGoogleAdId = cA;
        Duration.Companion companion = Duration.D;
        fetchInterval = DurationKt.s(5, DurationUnit.MINUTES);
        fetchTimestamp = new AtomicReference<>(Duration.f(Duration.D.c()));
        String str = (String) i.f((CoroutineContext) null, new C0813b(null), 1, (Object) null);
        do {
            value = cA.getValue();
            if (StringsKt__StringsKt.z0(str) || str.length() <= 2) {
                advertisingId = new AdvertisingId(null, false, 3, null);
            } else {
                String strSubstring = str.substring(2);
                Intrinsics.i(strSubstring, "substring(...)");
                advertisingId = new AdvertisingId(strSubstring, str.charAt(0) == 't');
            }
        } while (!cA.compareAndSet(value, advertisingId));
        EU_COUNTRIES = CollectionsKt.listOf(new String[]{"GR", "NL", "DK", "DE", "LV", "RO", "LU", "LT", "MT", "BE", "BG", "SE", "ES", "SK", "SI", "IE", "EE", "AT", "IT", "CZ", "HR", "CY", "PT", "PL", "FR", "FI", "HU"});
        i = 8;
    }

    public static final Unit g(Throwable th) {
        fetchJob = null;
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ry0.AdvertisingId f(android.content.Context r12, long r13) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0812c.f(android.content.Context, long):Np.a");
    }

    public final g<Boolean> h() {
        return availableGoogleAdId;
    }

    public final int i(Context context) {
        try {
            return c.n().g(context);
        } catch (Throwable unused) {
            return 9;
        }
    }
}
