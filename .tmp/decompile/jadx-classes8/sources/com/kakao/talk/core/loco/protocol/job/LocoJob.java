package com.kakao.talk.core.loco.protocol.job;

import eq.AbstractC1996l2;
import iq.EnumC2825b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import jq.LocoBody;
import jq.k;
import jq.l;
import jq.m;
import jq.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.TimeoutCancellationException;
import lq.F;
import ry0.M;
import ty0.v;

/* JADX INFO: compiled from: LocoJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 9*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0006\u0018?;TU)BO\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H$¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0094@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\fH¤@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u0018\u0010)\u001a\u00028\u00012\u0006\u0010(\u001a\u00020'H\u0086@¢\u0006\u0004\b)\u0010*J)\u0010,\u001a\u00020\n*\u00020\n2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b,\u0010-J)\u0010.\u001a\u00020\f*\u00020\f2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020\nH\u0082@¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\u00028\u00008\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0006\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010AR\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010AR\u001a\u0010F\u001a\u00020B8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b6\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010J\u001a\u00020\u00138\u0014X\u0094D¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\u0015R\u001a\u0010P\u001a\u00020K8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020Q8$X¤\u0004¢\u0006\u0006\u001a\u0004\bL\u0010R¨\u0006V"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "T", "R", "Llq/F;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Ljava/lang/Object;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "", "p", "()Z", "o", "Ljq/v;", "d", "()Ljq/v;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d;", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Leq/l2;", "t", "(Ljq/l;)Leq/l2;", "Ljq/m;", "status", "u", "(Ljq/m;)Z", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hook", "m", "(Ljq/k;Lkotlin/jvm/functions/Function1;)Ljq/k;", "n", "(Ljq/l;Lkotlin/jvm/functions/Function1;)Ljq/l;", "", "v", "(Ljq/l;)V", "w", "(Ljq/k;)Ljq/k;", "locoReq", "f", "(Ljq/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "b", "Lqq/e;", "j", "()Lqq/e;", "c", "Lfq/g;", "Lkotlin/jvm/functions/Function1;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c;", "l", "()Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c;", "validator", "g", "Z", "k", "throwIfNotAcceptableStatus", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "h", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "getExceptionHandler", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Ljq/d;", "()Ljq/d;", "method", "LocoStatusException", "LocoInvalidException", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class LocoJob<T, R> implements F<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final T request;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final qq.e setting;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Kz0.g client;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<k, k> hookOnReq;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<l, l> hookOnRes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final c validator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean throwIfNotAcceptableStatus;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final CoroutineExceptionHandler exceptionHandler;

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$LocoInvalidException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Ljq/c;", "type", "<init>", "(Ljq/c;)V", "C", "Ljq/c;", "c", "()Ljq/c;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LocoInvalidException extends RuntimeException {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final jq.c type;

        public LocoInvalidException(jq.c cVar) {
            Intrinsics.j(cVar, "type");
            this.type = cVar;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final jq.c getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$LocoStatusException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Leq/l2$a;", "status", "<init>", "(Leq/l2$a;)V", "C", "Leq/l2$a;", "c", "()Leq/l2$a;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LocoStatusException extends RuntimeException {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final AbstractC1996l2.Error status;

        public LocoStatusException(AbstractC1996l2.Error error) {
            Intrinsics.j(error, "status");
            this.status = error;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final AbstractC1996l2.Error getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$b;", "", "<init>", "()V", "", "a", "()I", "Lkotlin/ranges/IntRange;", "b", "Lkotlin/ranges/IntRange;", "range", "Ljava/util/concurrent/atomic/AtomicInteger;", "c", "Ljava/util/concurrent/atomic/AtomicInteger;", "id", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static final b a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final IntRange range;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final AtomicInteger id;

        static {
            IntRange intRange = new IntRange(1000, 100000000);
            range = intRange;
            id = new AtomicInteger(intRange.g());
        }

        public final int a() {
            AtomicInteger atomicInteger = id;
            IntRange intRange = range;
            atomicInteger.compareAndSet(intRange.j(), intRange.g());
            return atomicInteger.getAndIncrement();
        }
    }

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bt\u0018\u00002\u00020\u0001:\u0002\u0005\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c;", "", "Ljq/k;", "req", "", "a", "(Ljq/k;)Z", "b", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c$a;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c$b;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {

        /* JADX INFO: compiled from: LocoJob.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c$a;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c;", "<init>", "()V", "Ljq/k;", "req", "", "a", "(Ljq/k;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class a implements c {
            public static final a a = new a();

            @Override // com.kakao.talk.core.loco.protocol.job.LocoJob.c
            public boolean a(k req) {
                Intrinsics.j(req, "req");
                return req.k().length <= 25600;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 92472874;
            }

            public String toString() {
                return "Default";
            }
        }

        /* JADX INFO: compiled from: LocoJob.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c$b;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$c;", "<init>", "()V", "Ljq/k;", "req", "", "a", "(Ljq/k;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class b implements c {
            public static final b a = new b();

            @Override // com.kakao.talk.core.loco.protocol.job.LocoJob.c
            public boolean a(k req) {
                Intrinsics.j(req, "req");
                return req.k().length <= 102400;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 401488496;
            }

            public String toString() {
                return "Extended";
            }
        }

        boolean a(k req);
    }

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b4\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d;", "", "<init>", "()V", "a", "b", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d$a;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d$b;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class d {

        /* JADX INFO: compiled from: LocoJob.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d$a;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class a extends d {
            public static final a a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 721875265;
            }

            public String toString() {
                return "Execute";
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.core.loco.protocol.job.LocoJob$d$b, reason: from toString */
        /* JADX INFO: compiled from: LocoJob.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d$b;", "R", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d;", "response", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NoExecute<R> extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final R response;

            public NoExecute(R r) {
                super(null);
                this.response = r;
            }

            public final R a() {
                return this.response;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NoExecute) && Intrinsics.e(this.response, ((NoExecute) other).response);
            }

            public int hashCode() {
                R r = this.response;
                if (r == null) {
                    return 0;
                }
                return r.hashCode();
            }

            public String toString() {
                return "NoExecute(response=" + this.response + ")";
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
        }
    }

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.protocol.job.LocoJob", f = "LocoJob.kt", l = {108, EnumC2825b.GCM_TAG_BITS_LENGTH, 149}, m = "execute-VtjQ1oo")
    public static final class e extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public long G;
        public /* synthetic */ Object H;
        public final /* synthetic */ LocoJob<T, R> I;
        public int J;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LocoJob<T, R> locoJob, Continuation<? super e> continuation) {
            super(continuation);
            this.I = locoJob;
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return this.I.a(0L, this);
        }
    }

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.protocol.job.LocoJob", f = "LocoJob.kt", l = {173, 239}, m = "execute")
    public static final class f extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public final /* synthetic */ LocoJob<T, R> E;
        public int F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(LocoJob<T, R> locoJob, Continuation<? super f> continuation) {
            super(continuation);
            this.E = locoJob;
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return this.E.f(null, this);
        }
    }

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljq/l;", "it", "", "<anonymous>", "(Ljq/l;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.protocol.job.LocoJob$execute$6$1", f = "LocoJob.kt", l = {171}, m = "invokeSuspend")
    public static final class g extends SuspendLambda implements Function2<l, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ ty0.g<l> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ty0.g<l> gVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.E = gVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(l lVar, Continuation<? super Unit> continuation) {
            return create(lVar, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.E, continuation);
            gVar.D = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                l lVar = (l) this.D;
                ty0.g<l> gVar = this.E;
                this.C = 1;
                if (gVar.w(lVar, this) == objF) {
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

    /* JADX INFO: compiled from: LocoJob.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Ljq/l;", "<anonymous>", "(Lry0/M;)Ljq/l;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.protocol.job.LocoJob$execute$response$1$1", f = "LocoJob.kt", l = {EnumC2825b.GCM_TAG_BITS_LENGTH}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<M, Continuation<? super l>, Object> {
        public int C;
        public final /* synthetic */ LocoJob<T, R> D;
        public final /* synthetic */ k E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LocoJob<T, R> locoJob, k kVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.D = locoJob;
            this.E = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.D, this.E, continuation);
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
            LocoJob<T, R> locoJob = this.D;
            k kVar = this.E;
            this.C = 1;
            Object objF2 = locoJob.f(kVar, this);
            return objF2 == objF ? objF : objF2;
        }

        public final Object invoke(M m, Continuation<? super l> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/kakao/talk/core/loco/protocol/job/LocoJob$i", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public i(CoroutineExceptionHandler.a aVar) {
            super(aVar);
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            boolean z = exception instanceof TimeoutCancellationException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocoJob(T t, qq.e eVar, Kz0.g gVar, Function1<? super k, k> function1, Function1<? super l, l> function12) {
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        this.request = t;
        this.setting = eVar;
        this.client = gVar;
        this.hookOnReq = function1;
        this.hookOnRes = function12;
        this.validator = c.a.a;
        this.throwIfNotAcceptableStatus = true;
        this.exceptionHandler = new i(CoroutineExceptionHandler.M0);
    }

    public static final Unit g(ty0.g gVar) {
        v.a.a(gVar, (CancellationException) null, 1, (Object) null);
        return Unit.a;
    }

    public static /* synthetic */ <T, R> Object s(LocoJob<T, R> locoJob, Continuation<? super d> continuation) {
        return d.a.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // lq.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r19, kotlin.coroutines.Continuation<? super R> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.loco.protocol.job.LocoJob.a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public jq.v d() {
        return v.d.a;
    }

    public abstract k.a e(k.a aVar);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(jq.k r14, kotlin.coroutines.Continuation<? super jq.l> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.kakao.talk.core.loco.protocol.job.LocoJob.f
            if (r0 == 0) goto L13
            r0 = r15
            com.kakao.talk.core.loco.protocol.job.LocoJob$f r0 = (com.kakao.talk.core.loco.protocol.job.LocoJob.f) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.core.loco.protocol.job.LocoJob$f r0 = new com.kakao.talk.core.loco.protocol.job.LocoJob$f
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.b(r15)
            return r15
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            java.lang.Object r13 = r0.C
            ty0.g r13 = (ty0.g) r13
            kotlin.ResultKt.b(r15)
            goto L6f
        L3d:
            kotlin.ResultKt.b(r15)
            ty0.a r15 = ty0.a.SUSPEND
            ty0.g r15 = ty0.j.a(r5, r15, r4)
            fq.g r6 = r13.client
            jq.v r8 = r13.d()
            boolean r9 = r13.p()
            boolean r10 = r13.o()
            com.kakao.talk.core.loco.protocol.job.LocoJob$g r11 = new com.kakao.talk.core.loco.protocol.job.LocoJob$g
            r11.<init>(r15, r4)
            lq.N r12 = new lq.N
            r12.<init>()
            r7 = r14
            fq.g$b r13 = r6.y(r7, r8, r9, r10, r11, r12)
            r0.C = r15
            r0.F = r5
            java.lang.Object r13 = r13.e(r0)
            if (r13 != r1) goto L6e
            goto L79
        L6e:
            r13 = r15
        L6f:
            r0.C = r4
            r0.F = r3
            java.lang.Object r13 = r13.t(r0)
            if (r13 != r1) goto L7a
        L79:
            return r1
        L7a:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.loco.protocol.job.LocoJob.f(jq.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract jq.d h();

    public final T i() {
        return this.request;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final qq.e getSetting() {
        return this.setting;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public boolean getThrowIfNotAcceptableStatus() {
        return this.throwIfNotAcceptableStatus;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public c getValidator() {
        return this.validator;
    }

    public final k m(k kVar, Function1<? super k, k> function1) {
        k kVar2;
        return (function1 == null || (kVar2 = (k) function1.invoke(kVar)) == null) ? kVar : kVar2;
    }

    public final l n(l lVar, Function1<? super l, l> function1) {
        l lVar2;
        return (function1 == null || (lVar2 = (l) function1.invoke(lVar)) == null) ? lVar : lVar2;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public abstract Object q(l lVar, Continuation<? super R> continuation);

    public Object r(Continuation<? super d> continuation) {
        return s(this, continuation);
    }

    public AbstractC1996l2 t(l response) {
        Integer num;
        Integer num2;
        String str;
        String str2;
        String str3;
        Intrinsics.j(response, "response");
        LocoBody body = response.getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("status");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("status");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        int iIntValue = num != null ? num.intValue() : m.Undefined.getStatus();
        if (u(m.INSTANCE.a(iIntValue))) {
            return AbstractC1996l2.b.b;
        }
        LocoBody body2 = response.getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body2.getBson().get("qt");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num2 = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body2.getBson().get("qt");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num2 = (Integer) obj4;
        }
        Integer num3 = num2;
        LocoBody body3 = response.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body3.getBson().get("errMsg");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            str = (String) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body3.getBson().get("errMsg");
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            str = (String) obj6;
        }
        String str4 = str;
        LocoBody body4 = response.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body4.getBson().get("errUrl");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            str2 = (String) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body4.getBson().get("errUrl");
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            str2 = (String) obj8;
        }
        String str5 = str2;
        LocoBody body5 = response.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body5.getBson().get("errUrlLabel");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            str3 = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = body5.getBson().get("errUrlLabel");
            str3 = (String) (obj10 instanceof String ? obj10 : null);
        }
        return new AbstractC1996l2.Error(iIntValue, num3, str4, str5, str3);
    }

    public boolean u(m status) {
        return status == m.Success;
    }

    public final void v(l response) {
        if (getThrowIfNotAcceptableStatus()) {
            AbstractC1996l2 abstractC1996l2T = t(response);
            if (abstractC1996l2T instanceof AbstractC1996l2.Error) {
                throw new LocoStatusException((AbstractC1996l2.Error) abstractC1996l2T);
            }
        }
    }

    public final k w(k kVar) {
        if (getValidator().a(kVar)) {
            return kVar;
        }
        int length = kVar.k().length;
        throw new LocoInvalidException(jq.c.INVALID_PAYLOAD_SIZE);
    }

    public /* synthetic */ LocoJob(Object obj, qq.e eVar, Kz0.g gVar, Function1 function1, Function1 function12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, eVar, gVar, (i2 & 8) != 0 ? null : function1, (i2 & 16) != 0 ? null : function12);
    }
}
