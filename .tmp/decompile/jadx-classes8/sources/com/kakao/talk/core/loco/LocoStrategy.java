package com.kakao.talk.core.loco;

import Kz0.g;
import Kz0.h;
import com.kakao.talk.core.loco.LocoStrategy;
import com.kakao.talk.core.loco.exception.LocoException;
import hq.LocoSocketAddress;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import ry0.C1399b;
import ry0.L;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.X;
import uy0.i;

/* JADX INFO: compiled from: LocoStrategy.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\u0002-NBá\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012F\u0010\u000f\u001aB\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012<\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\"\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010\u0012\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"J9\u0010%\u001a\u00020\u00002\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b)\u0010(J\u0013\u0010*\u001a\u00020\u0019*\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100RT\u0010\u000f\u001aB\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102RJ\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R0\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0015078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u0016\u0010$\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/kakao/talk/core/loco/LocoStrategy;", "", "Lgq/a;", "networkConnectivityChecker", "Lkotlin/Function0;", "Lcom/kakao/talk/core/loco/LocoStrategy$a;", "backoffGetter", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "isWifi", "isIpV6", "Lkotlin/coroutines/Continuation;", "", "lastRotateAttemptGetter", "Lkotlin/Function2;", "", "Lhq/a;", "addressesGetter", "Lfq/d;", "Lfq/g;", "clientFactory", "Lfq/h;", "Lfq/g$c;", "", "flowCollector", "<init>", "(Lgq/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "p", "()Lfq/g;", "s", "()V", "o", "(ZZ)Z", "addresses", "lastRotateAttempt", "v", "(Ljava/util/List;ZZLjava/lang/Integer;)Lcom/kakao/talk/core/loco/LocoStrategy;", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "q", "(Lfq/g;)V", "u", "a", "Lgq/a;", "b", "Lkotlin/jvm/functions/Function0;", "c", "Lkotlin/jvm/functions/Function3;", "d", "Lkotlin/jvm/functions/Function2;", "e", "f", "Ljava/util/concurrent/atomic/AtomicReference;", "g", "Ljava/util/concurrent/atomic/AtomicReference;", "client", "Lkotlin/collections/ArrayDeque;", "h", "Lkotlin/collections/ArrayDeque;", "LCy0/a;", "i", "LCy0/a;", "mutex", "Lry0/M;", "j", "Lry0/M;", "scope", "k", "Lcom/kakao/talk/core/loco/LocoStrategy$a;", "backoff", "l", "Ljava/lang/Boolean;", "m", "n", "I", "BackoffMaxAttemptException", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class LocoStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final gq.a networkConnectivityChecker;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function0<a> backoffGetter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function3<Boolean, Boolean, Continuation<? super Integer>, Object> lastRotateAttemptGetter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function2<Boolean, Boolean, List<LocoSocketAddress>> addressesGetter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function2<Kz0.d, Continuation<? super Kz0.g>, Object> clientFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function2<h, g.Stat, Unit> flowCollector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AtomicReference<Kz0.g> client;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ArrayDeque<LocoSocketAddress> addresses;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Cy0.a mutex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final M scope;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public a backoff;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Boolean isWifi;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Boolean isIpV6;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int lastRotateAttempt;

    /* JADX INFO: compiled from: LocoStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/talk/core/loco/LocoStrategy$BackoffMaxAttemptException;", "Lcom/kakao/talk/core/loco/exception/LocoException;", "<init>", "()V", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BackoffMaxAttemptException extends LocoException {
    }

    /* JADX INFO: compiled from: LocoStrategy.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/core/loco/LocoStrategy$a;", "", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: com.kakao.talk.core.loco.LocoStrategy$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocoStrategy.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\u0018\u0000 !2\u00020\u0001:\u0001\u001aB\u0086\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00123\b\u0002\u0010\u000e\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006\u00128\b\u0002\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R?\u0010\u000e\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bRD\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019¨\u0006\""}, d2 = {"Lcom/kakao/talk/core/loco/LocoStrategy$a$a;", "Lcom/kakao/talk/core/loco/LocoStrategy$a;", "Lkotlin/time/Duration;", "cap", "", "maxAttempt", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "timeMillis", "Lkotlin/coroutines/Continuation;", "", "", "wait", "from", "to", "getRandom", "<init>", "(JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "e", "()V", "I", "b", "Lkotlin/jvm/functions/Function2;", "c", "J", "base", "f", "attempt", "g", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0265a implements a {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int maxAttempt;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final Function2<Long, Continuation<? super Unit>, Object> wait;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final Function2<Long, Long, Long> getRandom;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final long cap;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public final long base;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public int attempt;

            /* JADX INFO: renamed from: com.kakao.talk.core.loco.LocoStrategy$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LocoStrategy.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.loco.LocoStrategy$Backoff$EqualJitteredExponential$1", f = "LocoStrategy.kt", l = {230}, m = "invokeSuspend")
            public static final class C0266a extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
                public int C;
                public /* synthetic */ long D;

                public C0266a(Continuation<? super C0266a> continuation) {
                    super(2, continuation);
                }

                public final Object a(long j, Continuation<? super Unit> continuation) {
                    return create(Long.valueOf(j), continuation).invokeSuspend(Unit.a);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0266a c0266a = new C0266a(continuation);
                    c0266a.D = ((Number) obj).longValue();
                    return c0266a;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a(((Number) obj).longValue(), (Continuation) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = rx0.a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        long j = this.D;
                        this.C = 1;
                        if (X.b(j, this) == objF) {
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
            }

            /* JADX INFO: renamed from: com.kakao.talk.core.loco.LocoStrategy$a$a$b, reason: from kotlin metadata */
            /* JADX INFO: compiled from: LocoStrategy.kt */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/core/loco/LocoStrategy$a$a$b;", "", "<init>", "()V", "Lkotlin/time/Duration;", "cap", "", "maxAttempt", "Lcom/kakao/talk/core/loco/LocoStrategy$a$a;", "a", "(JI)Lcom/kakao/talk/core/loco/LocoStrategy$a$a;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final C0265a a(long cap, int maxAttempt) {
                    return new C0265a(cap, maxAttempt, null, null, 12, null);
                }

                public Companion() {
                }
            }

            public /* synthetic */ C0265a(long j, int i, Function2 function2, Function2 function22, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, i, function2, function22);
            }

            public static final long c(long j, long j2) {
                return Random.C.s(j, j2 + 1);
            }

            @Override // com.kakao.talk.core.loco.LocoStrategy.a
            public Object a(Continuation<? super Unit> continuation) {
                this.attempt = 1;
                return Unit.a;
            }

            @Override // com.kakao.talk.core.loco.LocoStrategy.a
            public Object d(Continuation<? super Unit> continuation) {
                e();
                double d = this.base;
                int i = this.attempt;
                this.attempt = i + 1;
                long jN = kotlin.ranges.b.n((long) (d * Math.pow(2.0d, i)), this.cap) / ((long) 2);
                long j = jN / ((long) 1000);
                Duration.Companion companion = Duration.D;
                Object objInvoke = this.wait.invoke(Boxing.e(jN + Duration.r(DurationKt.t(j > 0 ? ((Number) this.getRandom.invoke(Boxing.e(0L), Boxing.e(j))).longValue() : 0L, DurationUnit.SECONDS))), continuation);
                return objInvoke == rx0.a.f() ? objInvoke : Unit.a;
            }

            public final void e() {
                if (this.attempt > this.maxAttempt) {
                    throw new BackoffMaxAttemptException();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0265a(long j, int i, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Long, ? super Long, Long> function22) {
                Intrinsics.j(function2, "wait");
                Intrinsics.j(function22, "getRandom");
                this.maxAttempt = i;
                this.wait = function2;
                this.getRandom = function22;
                this.cap = Duration.r(j);
                this.base = Duration.r(DurationKt.s(500, DurationUnit.MILLISECONDS));
                this.attempt = 1;
            }

            public /* synthetic */ C0265a(long j, int i, Function2 function2, Function2 function22, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, i, (i2 & 4) != 0 ? new C0266a(null) : function2, (i2 & 8) != 0 ? new Function2() { // from class: Xp.F
                    public final Object invoke(Object obj, Object obj2) {
                        return Long.valueOf(LocoStrategy.a.C0265a.c(((Long) obj).longValue(), ((Long) obj2).longValue()));
                    }
                } : function22, null);
            }
        }

        Object a(Continuation<? super Unit> continuation);

        Object d(Continuation<? super Unit> continuation);
    }

    /* JADX INFO: compiled from: LocoStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoStrategy$collect$1", f = "LocoStrategy.kt", l = {180}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Kz0.g E;
        public final /* synthetic */ LocoStrategy F;

        /* JADX INFO: compiled from: LocoStrategy.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lfq/h;", "state", "Lfq/g$c;", "stat", "", "<anonymous>", "(Lfq/h;Lfq/g$c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.loco.LocoStrategy$collect$1$2", f = "LocoStrategy.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function3<h, g.Stat, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public /* synthetic */ Object E;
            public final /* synthetic */ LocoStrategy F;
            public final /* synthetic */ M G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocoStrategy locoStrategy, M m, Continuation<? super a> continuation) {
                super(3, continuation);
                this.F = locoStrategy;
                this.G = m;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h hVar, g.Stat stat, Continuation<? super Unit> continuation) {
                a aVar = new a(this.F, this.G, continuation);
                aVar.D = hVar;
                aVar.E = stat;
                return aVar.invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                h hVar = (h) this.D;
                this.F.flowCollector.invoke(hVar, (g.Stat) this.E);
                if (hVar == h.DISCONNECTED) {
                    this.F.client.set(null);
                    N.e(this.G, (CancellationException) null, 1, (Object) null);
                }
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.core.loco.LocoStrategy$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0267b implements uy0.g<h> {
            public final /* synthetic */ uy0.g C;

            /* JADX INFO: renamed from: com.kakao.talk.core.loco.LocoStrategy$b$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: com.kakao.talk.core.loco.LocoStrategy$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.loco.LocoStrategy$collect$1$invokeSuspend$$inlined$filterNot$1$2", f = "LocoStrategy.kt", l = {50}, m = "emit")
                public static final class C0268a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0268a(Continuation continuation) {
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
                        boolean r0 = r6 instanceof com.kakao.talk.core.loco.LocoStrategy.b.C0267b.a.C0268a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.kakao.talk.core.loco.LocoStrategy$b$b$a$a r0 = (com.kakao.talk.core.loco.LocoStrategy.b.C0267b.a.C0268a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        com.kakao.talk.core.loco.LocoStrategy$b$b$a$a r0 = new com.kakao.talk.core.loco.LocoStrategy$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        r6 = r5
                        fq.h r6 = (Kz0.h) r6
                        fq.h r2 = Kz0.h.INITIALIZED
                        if (r6 != r2) goto L3e
                        goto L47
                    L3e:
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.loco.LocoStrategy.b.C0267b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0267b(uy0.g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Kz0.g gVar, LocoStrategy locoStrategy, Continuation<? super b> continuation) {
            super(2, continuation);
            this.E = gVar;
            this.F = locoStrategy;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.E, this.F, continuation);
            bVar.D = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.g gVarS = i.S(new C0267b(this.E.s()), this.E.r(), new a(this.F, (M) this.D, null));
                this.C = 1;
                if (i.k(gVarS, this) == objF) {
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

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: LocoStrategy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.LocoStrategy", f = "LocoStrategy.kt", l = {154, 158}, m = "doBackoff")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return LocoStrategy.this.r(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocoStrategy(gq.a aVar, Function0<? extends a> function0, Function3<? super Boolean, ? super Boolean, ? super Continuation<? super Integer>, ? extends Object> function3, Function2<? super Boolean, ? super Boolean, ? extends List<LocoSocketAddress>> function2, Function2<? super Kz0.d, ? super Continuation<? super Kz0.g>, ? extends Object> function22, Function2<? super h, ? super g.Stat, Unit> function23) {
        Intrinsics.j(aVar, "networkConnectivityChecker");
        Intrinsics.j(function0, "backoffGetter");
        Intrinsics.j(function3, "lastRotateAttemptGetter");
        Intrinsics.j(function2, "addressesGetter");
        Intrinsics.j(function22, "clientFactory");
        Intrinsics.j(function23, "flowCollector");
        this.networkConnectivityChecker = aVar;
        this.backoffGetter = function0;
        this.lastRotateAttemptGetter = function3;
        this.addressesGetter = function2;
        this.clientFactory = function22;
        this.flowCollector = function23;
        this.client = new AtomicReference<>();
        this.addresses = new ArrayDeque<>();
        this.mutex = Cy0.g.b(false, 1, (Object) null);
        this.scope = N.a(C1399b.d(new L(String.valueOf(Reflection.c(LocoStrategy.class).D())), null, null, 6, null));
    }

    public final boolean o(boolean isWifi, boolean isIpV6) {
        return !this.addresses.isEmpty() && Intrinsics.e(this.isWifi, Boolean.valueOf(isWifi)) && Intrinsics.e(this.isIpV6, Boolean.valueOf(isIpV6));
    }

    public final Kz0.g p() {
        Kz0.g gVar = this.client.get();
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void q(Kz0.g gVar) {
        ry0.i.d(this.scope, (CoroutineContext) null, (O) null, new b(gVar, this, null), 3, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r6.d(r0) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.kakao.talk.core.loco.LocoStrategy.c
            if (r0 == 0) goto L13
            r0 = r6
            com.kakao.talk.core.loco.LocoStrategy$c r0 = (com.kakao.talk.core.loco.LocoStrategy.c) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakao.talk.core.loco.LocoStrategy$c r0 = new com.kakao.talk.core.loco.LocoStrategy$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.D
            java.lang.Object r0 = r0.C
            com.kakao.talk.core.loco.LocoStrategy r0 = (com.kakao.talk.core.loco.LocoStrategy) r0
            kotlin.ResultKt.b(r6)
            goto La4
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            java.lang.Object r5 = r0.D
            com.kakao.talk.core.loco.LocoStrategy r5 = (com.kakao.talk.core.loco.LocoStrategy) r5
            java.lang.Object r2 = r0.C
            com.kakao.talk.core.loco.LocoStrategy r2 = (com.kakao.talk.core.loco.LocoStrategy) r2
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L47
            goto L70
        L47:
            r5 = move-exception
            goto L86
        L49:
            kotlin.ResultKt.b(r6)
            com.kakao.talk.core.loco.LocoStrategy$a r6 = r5.backoff
            if (r6 != 0) goto L58
            kotlin.jvm.functions.Function0<com.kakao.talk.core.loco.LocoStrategy$a> r6 = r5.backoffGetter
            java.lang.Object r6 = r6.invoke()
            com.kakao.talk.core.loco.LocoStrategy$a r6 = (com.kakao.talk.core.loco.LocoStrategy.a) r6
        L58:
            r5.backoff = r6
            kotlin.Result$Companion r2 = kotlin.Result.D     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L6f
            r0.C = r5     // Catch: java.lang.Throwable -> L6b
            r0.D = r5     // Catch: java.lang.Throwable -> L6b
            r0.G = r4     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r6 = r6.d(r0)     // Catch: java.lang.Throwable -> L6b
            if (r6 != r1) goto L6f
            goto La2
        L6b:
            r6 = move-exception
            r2 = r5
            r5 = r6
            goto L86
        L6f:
            r2 = r5
        L70:
            r5.u()     // Catch: java.lang.Throwable -> L47
            int r6 = r5.lastRotateAttempt     // Catch: java.lang.Throwable -> L47
            int r6 = r6 + r4
            kotlin.collections.ArrayDeque<hq.a> r4 = r5.addresses     // Catch: java.lang.Throwable -> L47
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L47
            int r6 = r6 % r4
            r5.lastRotateAttempt = r6     // Catch: java.lang.Throwable -> L47
            kotlin.Unit r5 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L47
            java.lang.Object r5 = kotlin.Result.b(r5)     // Catch: java.lang.Throwable -> L47
            goto L90
        L86:
            kotlin.Result$Companion r6 = kotlin.Result.D
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.b(r5)
        L90:
            java.lang.Throwable r6 = kotlin.Result.e(r5)
            if (r6 == 0) goto La7
            r0.C = r2
            r0.D = r5
            r0.G = r3
            java.lang.Object r6 = r2.t(r0)
            if (r6 != r1) goto La3
        La2:
            return r1
        La3:
            r0 = r2
        La4:
            r0.s()
        La7:
            kotlin.ResultKt.b(r5)
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.loco.LocoStrategy.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void s() {
        this.addresses.clear();
        this.isWifi = null;
        this.isIpV6 = null;
        this.lastRotateAttempt = 0;
    }

    public final Object t(Continuation<? super Unit> continuation) {
        a aVar = this.backoff;
        if (aVar == null) {
            return Unit.a;
        }
        Object objA = aVar.a(continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public final void u() {
        if (this.addresses.isEmpty()) {
            return;
        }
        ArrayDeque<LocoSocketAddress> arrayDeque = this.addresses;
        arrayDeque.addLast(arrayDeque.removeFirst());
    }

    public final LocoStrategy v(List<LocoSocketAddress> addresses, boolean isWifi, boolean isIpV6, Integer lastRotateAttempt) {
        this.isWifi = Boolean.valueOf(isWifi);
        this.isIpV6 = Boolean.valueOf(isIpV6);
        this.lastRotateAttempt = lastRotateAttempt != null ? lastRotateAttempt.intValue() : 0;
        ArrayDeque<LocoSocketAddress> arrayDeque = this.addresses;
        arrayDeque.clear();
        arrayDeque.addAll(addresses);
        this.backoff = null;
        if (lastRotateAttempt != null) {
            int iIntValue = lastRotateAttempt.intValue();
            for (int i = 0; i < iIntValue; i++) {
                u();
            }
        }
        return this;
    }
}
