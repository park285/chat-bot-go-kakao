package rq;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.core.loco.model.proto.LocoGetConfStore;
import com.kakao.talk.core.loco.model.proto.LocoLastCheckInRotateAttempt;
import com.kakao.talk.core.loco.model.proto.LocoPref;
import com.kakao.talk.core.loco.model.protocol.GetConf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import qq.e;

/* JADX INFO: compiled from: LocoSettingImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J \u0010\u001a\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b \u0010!J(\u0010\"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b\"\u0010#J \u0010$\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b&\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00190\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010.¨\u00065"}, d2 = {"Lrq/t;", "Lqq/e;", "Lqq/d;", "locoPrefDataSource", "Lqq/c;", "locoGetConfDataSource", "Lqq/a;", "locoAddressSource", "<init>", "(Lqq/d;Lqq/c;Lqq/a;)V", "", "value", "", "v", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqq/e$a;", "network", "Luy0/g;", "Lkotlin/time/Duration;", "q", "(Lqq/e$a;)Luy0/g;", "e", "g", "", "mccmnc", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "w", "(Ljava/lang/String;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isIpV6", "", "a", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "Lqq/d;", "Lqq/c;", "c", "Lqq/a;", "f", "()Lqq/a;", "t", "()Luy0/g;", "revision", "bookingRequired", "p", "allowConnection", "d", "getConfResponse", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class t implements qq.e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final qq.d locoPrefDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final qq.c locoGetConfDataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final qq.a locoAddressSource;

    /* JADX INFO: compiled from: LocoSettingImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.Cellular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.Wifi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements uy0.g<Duration> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ e.a D;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ e.a D;

            /* JADX INFO: renamed from: rq.t$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoSettingImpl$getConnectTimeout$$inlined$map$1$2", f = "LocoSettingImpl.kt", l = {50}, m = "emit")
            public static final class C0472a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0472a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar, e.a aVar) {
                this.C = hVar;
                this.D = aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) throws kotlin.NoWhenBranchMatchedException {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof rq.t.b.a.C0472a
                    if (r0 == 0) goto L13
                    r0 = r6
                    rq.t$b$a$a r0 = (rq.t.b.a.C0472a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    rq.t$b$a$a r0 = new rq.t$b$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L73
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r6 = r4.C
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response r5 = (com.kakao.talk.core.loco.model.protocol.GetConf.Response) r5
                    kotlin.time.Duration$Companion r2 = kotlin.time.Duration.D
                    qq.e$a r4 = r4.D
                    int[] r2 = rq.t.a.a
                    int r4 = r4.ordinal()
                    r4 = r2[r4]
                    if (r4 == r3) goto L58
                    r2 = 2
                    if (r4 != r2) goto L52
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response$ConnInfo r4 = r5.getConnInfoForWifi()
                    int r4 = r4.getConnTimeout()
                    goto L60
                L52:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                L58:
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response$ConnInfo r4 = r5.getConnInfoForCellular()
                    int r4 = r4.getConnTimeout()
                L60:
                    kotlin.time.DurationUnit r5 = kotlin.time.DurationUnit.SECONDS
                    long r4 = kotlin.time.DurationKt.s(r4, r5)
                    kotlin.time.Duration r4 = kotlin.time.Duration.f(r4)
                    r0.D = r3
                    java.lang.Object r4 = r6.emit(r4, r0)
                    if (r4 != r1) goto L73
                    return r1
                L73:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: rq.t.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(uy0.g gVar, e.a aVar) {
            this.C = gVar;
            this.D = aVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements uy0.g<Duration> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ e.a D;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ e.a D;

            /* JADX INFO: renamed from: rq.t$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoSettingImpl$getProtocolTimeout$$inlined$map$1$2", f = "LocoSettingImpl.kt", l = {50}, m = "emit")
            public static final class C0473a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0473a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar, e.a aVar) {
                this.C = hVar;
                this.D = aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) throws kotlin.NoWhenBranchMatchedException {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof rq.t.c.a.C0473a
                    if (r0 == 0) goto L13
                    r0 = r6
                    rq.t$c$a$a r0 = (rq.t.c.a.C0473a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    rq.t$c$a$a r0 = new rq.t$c$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L73
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r6 = r4.C
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response r5 = (com.kakao.talk.core.loco.model.protocol.GetConf.Response) r5
                    kotlin.time.Duration$Companion r2 = kotlin.time.Duration.D
                    qq.e$a r4 = r4.D
                    int[] r2 = rq.t.a.a
                    int r4 = r4.ordinal()
                    r4 = r2[r4]
                    if (r4 == r3) goto L58
                    r2 = 2
                    if (r4 != r2) goto L52
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response$ConnInfo r4 = r5.getConnInfoForWifi()
                    int r4 = r4.getRecvHeaderTimeout()
                    goto L60
                L52:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                L58:
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response$ConnInfo r4 = r5.getConnInfoForCellular()
                    int r4 = r4.getRecvHeaderTimeout()
                L60:
                    kotlin.time.DurationUnit r5 = kotlin.time.DurationUnit.SECONDS
                    long r4 = kotlin.time.DurationKt.s(r4, r5)
                    kotlin.time.Duration r4 = kotlin.time.Duration.f(r4)
                    r0.D = r3
                    java.lang.Object r4 = r6.emit(r4, r0)
                    if (r4 != r1) goto L73
                    return r1
                L73:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: rq.t.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(uy0.g gVar, e.a aVar) {
            this.C = gVar;
            this.D = aVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements uy0.g<Duration> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ e.a D;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ e.a D;

            /* JADX INFO: renamed from: rq.t$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoSettingImpl$getReadTimeout$$inlined$map$1$2", f = "LocoSettingImpl.kt", l = {50}, m = "emit")
            public static final class C0474a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0474a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar, e.a aVar) {
                this.C = hVar;
                this.D = aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) throws kotlin.NoWhenBranchMatchedException {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof rq.t.d.a.C0474a
                    if (r0 == 0) goto L13
                    r0 = r6
                    rq.t$d$a$a r0 = (rq.t.d.a.C0474a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    rq.t$d$a$a r0 = new rq.t$d$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L73
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r6 = r4.C
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response r5 = (com.kakao.talk.core.loco.model.protocol.GetConf.Response) r5
                    kotlin.time.Duration$Companion r2 = kotlin.time.Duration.D
                    qq.e$a r4 = r4.D
                    int[] r2 = rq.t.a.a
                    int r4 = r4.ordinal()
                    r4 = r2[r4]
                    if (r4 == r3) goto L58
                    r2 = 2
                    if (r4 != r2) goto L52
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response$ConnInfo r4 = r5.getConnInfoForWifi()
                    int r4 = r4.getInSegTimeout()
                    goto L60
                L52:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                L58:
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response$ConnInfo r4 = r5.getConnInfoForCellular()
                    int r4 = r4.getInSegTimeout()
                L60:
                    kotlin.time.DurationUnit r5 = kotlin.time.DurationUnit.SECONDS
                    long r4 = kotlin.time.DurationKt.s(r4, r5)
                    kotlin.time.Duration r4 = kotlin.time.Duration.f(r4)
                    r0.D = r3
                    java.lang.Object r4 = r6.emit(r4, r0)
                    if (r4 != r1) goto L73
                    return r1
                L73:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: rq.t.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(uy0.g gVar, e.a aVar) {
            this.C = gVar;
            this.D = aVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements uy0.g<Integer> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: rq.t$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.loco.setting.impl.LocoSettingImpl$special$$inlined$map$1$2", f = "LocoSettingImpl.kt", l = {50}, m = "emit")
            public static final class C0475a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0475a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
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
                    boolean r0 = r6 instanceof rq.t.e.a.C0475a
                    if (r0 == 0) goto L13
                    r0 = r6
                    rq.t$e$a$a r0 = (rq.t.e.a.C0475a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    rq.t$e$a$a r0 = new rq.t$e$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L49
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    com.kakao.talk.core.loco.model.protocol.GetConf$Response r5 = (com.kakao.talk.core.loco.model.protocol.GetConf.Response) r5
                    int r5 = r5.getRevision()
                    java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L49
                    return r1
                L49:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: rq.t.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public t(qq.d dVar, qq.c cVar, qq.a aVar) {
        Intrinsics.j(dVar, "locoPrefDataSource");
        Intrinsics.j(cVar, "locoGetConfDataSource");
        Intrinsics.j(aVar, "locoAddressSource");
        this.locoPrefDataSource = dVar;
        this.locoGetConfDataSource = cVar;
        this.locoAddressSource = aVar;
    }

    public static final boolean m(LocoPref locoPref) {
        Intrinsics.j(locoPref, "$this$locoPrefDataSource");
        Boolean boolValueOf = Boolean.valueOf(locoPref.getAllowConnection());
        if (!locoPref.hasAllowConnection()) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }

    public static final boolean n(LocoPref locoPref) {
        Intrinsics.j(locoPref, "$this$locoPrefDataSource");
        return locoPref.getBookingRequired();
    }

    public static final GetConf.Response o(LocoGetConfStore locoGetConfStore) {
        GetConf.Response responseA;
        Intrinsics.j(locoGetConfStore, "$this$locoGetConfDataSource");
        LocoGetConf locoGetConf = locoGetConfStore.getConfigurationsMap().get(m50.d.d(m50.d.a, 0, 1, (Object) null));
        if (locoGetConf != null) {
            LocoGetConf locoGetConf2 = locoGetConf.getRevision() != 0 ? locoGetConf : null;
            if (locoGetConf2 != null && (responseA = sq.a.a(locoGetConf2)) != null) {
                return responseA;
            }
        }
        return com.kakao.talk.core.loco.model.protocol.a.e(GetConf.Response.INSTANCE);
    }

    public static final int r(String str, boolean z, LocoGetConfStore locoGetConfStore) {
        Intrinsics.j(locoGetConfStore, "$this$locoGetConfDataSource");
        LocoLastCheckInRotateAttempt locoLastCheckInRotateAttempt = locoGetConfStore.getLastCheckInRotateAttemptMap().get(str);
        if (locoLastCheckInRotateAttempt != null) {
            return z ? locoLastCheckInRotateAttempt.getCellularIpv6() : locoLastCheckInRotateAttempt.getCellularIpv4();
        }
        return 0;
    }

    public static final int s(String str, LocoGetConfStore locoGetConfStore) {
        Intrinsics.j(locoGetConfStore, "$this$locoGetConfDataSource");
        LocoLastCheckInRotateAttempt locoLastCheckInRotateAttempt = locoGetConfStore.getLastCheckInRotateAttemptMap().get(str);
        if (locoLastCheckInRotateAttempt != null) {
            return locoLastCheckInRotateAttempt.getWifi();
        }
        return 0;
    }

    @Override // qq.e
    public Object a(final String str, final boolean z, Continuation<? super Integer> continuation) {
        return uy0.i.G(v.c(this.locoGetConfDataSource, new Function1() { // from class: rq.s
            public final Object invoke(Object obj) {
                return Integer.valueOf(t.r(str, z, (LocoGetConfStore) obj));
            }
        }), continuation);
    }

    @Override // qq.e
    public Object b(final String str, Continuation<? super Integer> continuation) {
        return uy0.i.G(v.c(this.locoGetConfDataSource, new Function1() { // from class: rq.r
            public final Object invoke(Object obj) {
                return Integer.valueOf(t.s(str, (LocoGetConfStore) obj));
            }
        }), continuation);
    }

    @Override // qq.e
    public uy0.g<Boolean> c() {
        return v.c(this.locoPrefDataSource, new Function1() { // from class: rq.q
            public final Object invoke(Object obj) {
                return Boolean.valueOf(t.n((LocoPref) obj));
            }
        });
    }

    @Override // qq.e
    public uy0.g<GetConf.Response> d() {
        return v.c(this.locoGetConfDataSource, new Function1() { // from class: rq.o
            public final Object invoke(Object obj) {
                return t.o((LocoGetConfStore) obj);
            }
        });
    }

    @Override // qq.e
    public uy0.g<Duration> e(e.a network) {
        Intrinsics.j(network, "network");
        return new c(d(), network);
    }

    @Override // qq.e
    /* JADX INFO: renamed from: f, reason: from getter */
    public qq.a getLocoAddressSource() {
        return this.locoAddressSource;
    }

    @Override // qq.e
    public uy0.g<Duration> g(e.a network) {
        Intrinsics.j(network, "network");
        return new d(d(), network);
    }

    public uy0.g<Boolean> p() {
        return v.c(this.locoPrefDataSource, new Function1() { // from class: rq.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(t.m((LocoPref) obj));
            }
        });
    }

    public uy0.g<Duration> q(e.a network) {
        Intrinsics.j(network, "network");
        return new b(d(), network);
    }

    public uy0.g<Integer> t() {
        return new e(d());
    }

    public Object u(String str, Continuation<? super Unit> continuation) {
        Object objB = this.locoGetConfDataSource.b(str, continuation);
        return objB == rx0.a.f() ? objB : Unit.a;
    }

    public Object v(boolean z, Continuation<? super Unit> continuation) {
        Object objD = this.locoPrefDataSource.d(z, continuation);
        return objD == rx0.a.f() ? objD : Unit.a;
    }

    public Object w(String str, GetConf.Response response, Continuation<? super Unit> continuation) {
        Object objF = this.locoGetConfDataSource.f(str, sq.a.b(response), continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }

    public Object x(String str, boolean z, int i, Continuation<? super Unit> continuation) {
        Object objA = this.locoGetConfDataSource.a(str, z, i, continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public Object y(String str, int i, Continuation<? super Unit> continuation) {
        Object objE = this.locoGetConfDataSource.e(str, i, continuation);
        return objE == rx0.a.f() ? objE : Unit.a;
    }
}
