package Kz0;

import com.kakao.talk.core.loco.exception.LocoConnectException;
import com.kakao.talk.core.loco.exception.LocoConnectTimeoutException;
import com.kakao.talk.core.loco.exception.LocoException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import jq.k;
import jq.l;
import jq.v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineExceptionHandler;
import rx0.a;
import ry0.A0;
import ry0.InterfaceC1601n;
import ry0.K;
import ry0.L;
import ry0.N;
import ry0.O;
import ry0.V0;
import ry0.X0;
import ry0.d0;
import ry0.i;
import uy0.C;
import uy0.Q;
import uy0.T;

/* JADX INFO: compiled from: LocoClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 J2\u00020\u0001:\u0003DH@BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010%\u001a\u00020$*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010\u001eJ7\u00101\u001a\u00020\u00142&\u00100\u001a\"\b\u0001\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140.\u0012\u0006\u0012\u0004\u0018\u00010\u00010,j\u0002`/H\u0000¢\u0006\u0004\b1\u00102J7\u00103\u001a\u00020\u00142&\u00100\u001a\"\b\u0001\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140.\u0012\u0006\u0012\u0004\u0018\u00010\u00010,j\u0002`/H\u0000¢\u0006\u0004\b3\u00102J\r\u00104\u001a\u00020$¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0014H\u0016¢\u0006\u0004\b8\u0010\u001eJ_\u0010>\u001a\u00020!2\u0006\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"2\u0006\u00109\u001a\u00020$2\u0006\u0010:\u001a\u00020$2\"\u0010;\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140.\u0012\u0006\u0012\u0004\u0018\u00010\u00010,2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140<¢\u0006\u0004\b>\u0010?R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010bR \u0010j\u001a\b\u0012\u0004\u0012\u00020f0e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010g\u001a\u0004\bh\u0010iR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010g\u001a\u0004\bk\u0010iRÙ\u0001\u0010p\u001aÆ\u0001\u0012N\u0012L\b\u0001\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140.\u0012\u0006\u0012\u0004\u0018\u00010\u0001 m*&\b\u0001\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140.\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010,j\u0004\u0018\u0001`/0,j\u0002`/\u0012\f\u0012\n m*\u0004\u0018\u00010$0$ m*b\u0012N\u0012L\b\u0001\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140.\u0012\u0006\u0012\u0004\u0018\u00010\u0001 m*&\b\u0001\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140.\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010,j\u0004\u0018\u0001`/0,j\u0002`/\u0012\f\u0012\n m*\u0004\u0018\u00010$0$\u0018\u00010l0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010s\u001a\u00020q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bn\u0010r¨\u0006t"}, d2 = {"Lfq/g;", "", "Lfq/b;", "transport", "Lfq/a;", "option", "Lfq/d;", "endpoint", "Lkotlin/time/Duration;", "timeout", "Lfq/p;", "locoSocket", "Laq/n;", "locoInspectionLogger", "Lry0/K;", "ioDispatcher", "<init>", "(Lfq/b;Lfq/a;Lfq/d;JLfq/p;Laq/n;Lry0/K;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lfq/h;", "state", "", "D", "(Lfq/h;)V", "connectAt", "disconnectAt", "lastRequestAt", "lastReceiveAt", "B", "(Lkotlin/time/Duration;Lkotlin/time/Duration;Lkotlin/time/Duration;Lkotlin/time/Duration;)V", "E", "()V", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lfq/g$b;", "Ljq/v;", "collapsing", "", "A", "(Ljava/util/concurrent/ConcurrentHashMap;Ljq/v;)Z", "Ljq/k;", "locoReq", "x", "(Ljq/k;)V", "v", "Lkotlin/Function2;", "Ljq/l;", "Lkotlin/coroutines/Continuation;", "Lcom/kakao/talk/core/loco/net/PushListenerType;", "push", "l", "(Lkotlin/jvm/functions/Function2;)V", "w", "u", "()Z", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "stream", "stateless", "onCompleted", "Lkotlin/Function0;", "onCanceled", "y", "(Ljq/k;Ljq/v;ZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)Lfq/g$b;", "a", "Lfq/b;", "t", "()Lfq/b;", "b", "Lfq/a;", "q", "()Lfq/a;", "c", "Lfq/d;", "p", "()Lfq/d;", "d", "J", "e", "Lfq/p;", "f", "Laq/n;", "g", "Lry0/K;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "disposed", "Lry0/M;", "i", "Lry0/M;", "clientScope", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "j", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lkotlin/coroutines/CoroutineContext;", "k", "Lkotlin/coroutines/CoroutineContext;", "requestCoroutineContext", "receiveCoroutineContext", "Luy0/Q;", "Lfq/g$c;", "Luy0/Q;", "r", "()Luy0/Q;", "stat", "s", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "o", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "onPushListeners", "", "()Ljava/lang/String;", "correlationKey", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final ThreadLocal<ConcurrentHashMap<Integer, b>> q = ThreadLocal.withInitial(new Supplier() { // from class: fq.e
        @Override // java.util.function.Supplier
        public final Object get() {
            return g.z();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Kz0.b transport;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Option option;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final d endpoint;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long timeout;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final p locoSocket;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC1601n locoInspectionLogger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final K ioDispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final AtomicBoolean disposed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ry0.M clientScope;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final CoroutineExceptionHandler exceptionHandler;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final CoroutineContext requestCoroutineContext;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final CoroutineContext receiveCoroutineContext;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Q<Stat> stat;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Q<h> state;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ConcurrentHashMap.KeySetView<Function2<l, Continuation<? super Unit>, Object>, Boolean> onPushListeners;

    /* JADX INFO: renamed from: fq.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoClient.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003Rh\u0010\u000b\u001aV\u0012$\u0012\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t \n*\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00070\u0007 \n**\u0012$\u0012\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t \n*\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00070\u0007\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lfq/g$a;", "", "<init>", "()V", "", "b", "Ljava/lang/ThreadLocal;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lfq/g$b;", "kotlin.jvm.PlatformType", "sessions", "Ljava/lang/ThreadLocal;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void b() {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) g.q.get();
            if (concurrentHashMap != null) {
                Collection collectionValues = concurrentHashMap.values();
                Intrinsics.i(collectionValues, "<get-values>(...)");
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).a();
                }
                concurrentHashMap.clear();
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: LocoClient.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0012\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R0\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"R0\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lfq/g$b;", "", "", "id", "", "stream", "Ljq/v;", "collapsing", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onStart", "Ljq/l;", "onCompleted", "Lkotlin/Function0;", "onCanceled", "<init>", "(IZLjq/v;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "locoRes", "b", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "()V", "I", "getId", "()I", "Z", "d", "()Z", "c", "Ljq/v;", "()Ljq/v;", "Lkotlin/jvm/functions/Function2;", "f", "Lkotlin/jvm/functions/Function0;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean stream;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final v collapsing;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Function2<b, Continuation<? super Unit>, Object> onStart;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Function2<l, Continuation<? super Unit>, Object> onCompleted;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Function0<Unit> onCanceled;

        /* JADX WARN: Multi-variable type inference failed */
        public b(int i, boolean z, v vVar, Function2<? super b, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super l, ? super Continuation<? super Unit>, ? extends Object> function22, Function0<Unit> function0) {
            Intrinsics.j(vVar, "collapsing");
            Intrinsics.j(function2, "onStart");
            Intrinsics.j(function22, "onCompleted");
            Intrinsics.j(function0, "onCanceled");
            this.id = i;
            this.stream = z;
            this.collapsing = vVar;
            this.onStart = function2;
            this.onCompleted = function22;
            this.onCanceled = function0;
        }

        public final void a() {
            this.onCanceled.invoke();
        }

        public final Object b(l lVar, Continuation<? super Unit> continuation) {
            Object objInvoke = this.onCompleted.invoke(lVar, continuation);
            return objInvoke == a.f() ? objInvoke : Unit.a;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final v getCollapsing() {
            return this.collapsing;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getStream() {
            return this.stream;
        }

        public final Object e(Continuation<? super Unit> continuation) {
            Object objInvoke = this.onStart.invoke(this, continuation);
            return objInvoke == a.f() ? objInvoke : Unit.a;
        }
    }

    /* JADX INFO: renamed from: fq.g$c, reason: from toString */
    /* JADX INFO: compiled from: LocoClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lfq/g$c;", "", "Lkotlin/time/Duration;", "connectAt", "disconnectAt", "lastRequestAt", "lastReceiveAt", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJ)Lfq/g$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "b", "()J", "c", "e", "d", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Stat {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long connectAt;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long disconnectAt;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long lastRequestAt;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long lastReceiveAt;

        public /* synthetic */ Stat(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, j3, j4);
        }

        public final Stat a(long connectAt, long disconnectAt, long lastRequestAt, long lastReceiveAt) {
            return new Stat(connectAt, disconnectAt, lastRequestAt, lastReceiveAt, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getConnectAt() {
            return this.connectAt;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getDisconnectAt() {
            return this.disconnectAt;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getLastReceiveAt() {
            return this.lastReceiveAt;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getLastRequestAt() {
            return this.lastRequestAt;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Stat)) {
                return false;
            }
            Stat stat = (Stat) other;
            return Duration.l(this.connectAt, stat.connectAt) && Duration.l(this.disconnectAt, stat.disconnectAt) && Duration.l(this.lastRequestAt, stat.lastRequestAt) && Duration.l(this.lastReceiveAt, stat.lastReceiveAt);
        }

        public int hashCode() {
            return (((((Duration.A(this.connectAt) * 31) + Duration.A(this.disconnectAt)) * 31) + Duration.A(this.lastRequestAt)) * 31) + Duration.A(this.lastReceiveAt);
        }

        public String toString() {
            return "Stat(connectAt=" + Duration.U(this.connectAt) + ", disconnectAt=" + Duration.U(this.disconnectAt) + ", lastRequestAt=" + Duration.U(this.lastRequestAt) + ", lastReceiveAt=" + Duration.U(this.lastReceiveAt) + ")";
        }

        public Stat(long j, long j2, long j3, long j4) {
            this.connectAt = j;
            this.disconnectAt = j2;
            this.lastRequestAt = j3;
            this.lastReceiveAt = j4;
        }

        public /* synthetic */ Stat(long j, long j2, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Duration.D.c() : j, (i & 2) != 0 ? Duration.D.c() : j2, (i & 4) != 0 ? Duration.D.c() : j3, (i & 8) != 0 ? Duration.D.c() : j4, null);
        }
    }

    /* JADX INFO: renamed from: fq.g$d, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: LocoClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.net.LocoClient$receive$1", f = "LocoClient.kt", l = {233, 243}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = g.this.new M(continuation);
            m.F = obj;
            return m;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00d9, code lost:
        
            if (r1.b(r5, r12) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0127, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0113  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00e0 -> B:12:0x003d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00fb -> B:31:0x010d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 330
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Kz0.g.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: LocoClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lfq/g$b;", "it", "", "<anonymous>", "(Lfq/g$b;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.net.LocoClient$session$1", f = "LocoClient.kt", l = {}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<b, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ v F;
        public final /* synthetic */ k G;
        public final /* synthetic */ boolean H;

        /* JADX INFO: renamed from: fq.g$e$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: LocoClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.loco.net.LocoClient$session$1$1", f = "LocoClient.kt", l = {203}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ g D;
            public final /* synthetic */ v E;
            public final /* synthetic */ b F;
            public final /* synthetic */ k G;
            public final /* synthetic */ boolean H;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(g gVar, v vVar, b bVar, k kVar, boolean z, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = gVar;
                this.E = vVar;
                this.F = bVar;
                this.G = kVar;
                this.H = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, this.F, this.G, this.H, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) g.q.get();
                    if (concurrentHashMap == null || !this.D.A(concurrentHashMap, this.E)) {
                        this.F.a();
                        return Unit.a;
                    }
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) g.q.get();
                    if (concurrentHashMap2 != null) {
                        if (this.H) {
                            concurrentHashMap2 = null;
                        }
                        if (concurrentHashMap2 != null) {
                        }
                    }
                    this.D.x(this.G);
                    if (this.H) {
                        b bVar = this.F;
                        l lVar = new l(this.G.getHeader(), this.G.getBody());
                        this.C = 1;
                        if (bVar.b(lVar, this) == objF) {
                            return objF;
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(v vVar, k kVar, boolean z, Continuation<? super e> continuation) {
            super(2, continuation);
            this.F = vVar;
            this.G = kVar;
            this.H = z;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = g.this.new e(this.F, this.G, this.H, continuation);
            eVar.D = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            i.d(g.this.clientScope, g.this.requestCoroutineContext, (O) null, new M(g.this, this.F, (b) this.D, this.G, this.H, null), 2, (Object) null);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"fq/g$f", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ g C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(CoroutineExceptionHandler.a aVar, g gVar) {
            super(aVar);
            this.C = gVar;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            g.INSTANCE.b();
            this.C.n();
            this.C.D(h.DISCONNECTED);
        }
    }

    public /* synthetic */ g(Kz0.b bVar, Option option, d dVar, long j, p pVar, InterfaceC1601n interfaceC1601n, K k, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, option, dVar, j, pVar, interfaceC1601n, k);
    }

    public static /* synthetic */ void C(g gVar, Duration duration, Duration duration2, Duration duration3, Duration duration4, int i, Object obj) {
        if ((i & 1) != 0) {
            duration = null;
        }
        if ((i & 2) != 0) {
            duration2 = null;
        }
        if ((i & 4) != 0) {
            duration3 = null;
        }
        if ((i & 8) != 0) {
            duration4 = null;
        }
        gVar.B(duration, duration2, duration3, duration4);
    }

    public static final boolean F(g gVar, Socket socket) {
        Intrinsics.j(socket, "it");
        if (!(socket instanceof SSLSocket)) {
            return true;
        }
        SSLSocket sSLSocket = (SSLSocket) socket;
        if (sSLSocket.isConnected()) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(gVar.endpoint.getHostname(), sSLSocket.getSession());
        }
        return true;
    }

    public static final ConcurrentHashMap z() {
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean A(ConcurrentHashMap<Integer, b> concurrentHashMap, v vVar) throws NoWhenBranchMatchedException {
        if (vVar instanceof v.d) {
            return true;
        }
        if (vVar instanceof v.a) {
            return false;
        }
        if (vVar instanceof v.c) {
            return concurrentHashMap.isEmpty();
        }
        if (!(vVar instanceof v.CollapsedBy)) {
            throw new NoWhenBranchMatchedException();
        }
        Collection<b> collectionValues = concurrentHashMap.values();
        Intrinsics.i(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            v collapsing = ((b) it.next()).getCollapsing();
            v.CollapsedBy collapsedBy = collapsing instanceof v.CollapsedBy ? (v.CollapsedBy) collapsing : null;
            if (collapsedBy != null) {
                arrayList.add(collapsedBy);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((v.CollapsedBy) it2.next()).getKey() == ((v.CollapsedBy) vVar).getKey()) {
                return false;
            }
        }
        return true;
    }

    public final void B(Duration connectAt, Duration disconnectAt, Duration lastRequestAt, Duration lastReceiveAt) {
        Object value;
        Stat stat;
        C c = this.stat;
        Intrinsics.h(c, "null cannot be cast to non-null type kotlinx.coroutines.flow.MutableStateFlow<com.kakao.talk.core.loco.net.LocoClient.Stat>");
        C c2 = c;
        do {
            value = c2.getValue();
            stat = (Stat) value;
        } while (!c2.compareAndSet(value, stat.a(connectAt != null ? connectAt.W() : stat.getConnectAt(), disconnectAt != null ? disconnectAt.W() : stat.getDisconnectAt(), lastRequestAt != null ? lastRequestAt.W() : stat.getLastRequestAt(), lastReceiveAt != null ? lastReceiveAt.W() : stat.getLastReceiveAt())));
    }

    public final void D(h state) {
        Object value;
        C c = this.state;
        Intrinsics.h(c, "null cannot be cast to non-null type kotlinx.coroutines.flow.MutableStateFlow<com.kakao.talk.core.loco.net.LocoClient.Lifecycle.State>");
        C c2 = c;
        do {
            value = c2.getValue();
        } while (!c2.compareAndSet(value, state));
    }

    public final void E() {
        this.locoSocket.t(new Function1() { // from class: fq.f
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g.F(this.C, (Socket) obj));
            }
        });
    }

    public final void l(Function2<? super l, ? super Continuation<? super Unit>, ? extends Object> push) {
        Intrinsics.j(push, "push");
        this.onPushListeners.add(push);
    }

    public Object m(Continuation<? super Unit> continuation) {
        g gVar;
        if (!getOption().getAllowConnection()) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.disposed.get()) {
            throw new LocoException(new IllegalStateException("Illegal request to disposed loco client"));
        }
        try {
            this.locoSocket.j(this.endpoint.getHostname(), this.endpoint.getPort(), this.timeout);
            Duration.Companion companion = Duration.D;
            gVar = this;
        } catch (SocketTimeoutException e2) {
            e = e2;
            gVar = this;
        } catch (Exception e3) {
            e = e3;
            gVar = this;
        }
        try {
            C(gVar, Duration.f(DurationKt.t(System.currentTimeMillis(), DurationUnit.MILLISECONDS)), null, null, null, 14, null);
            gVar.locoInspectionLogger.getConnectionLogger().c(gVar.endpoint, gVar.getTransport(), System.currentTimeMillis());
            if (gVar.endpoint.c() == i.SSL) {
                gVar.E();
            }
            gVar.D(h.CONNECTED);
            gVar.v();
            return Unit.a;
        } catch (SocketTimeoutException e4) {
            e = e4;
            SocketTimeoutException socketTimeoutException = e;
            gVar.locoInspectionLogger.getConnectionLogger().d(gVar.endpoint, gVar.getTransport(), System.currentTimeMillis());
            throw new LocoConnectTimeoutException(gVar.endpoint.getHostname(), socketTimeoutException);
        } catch (Exception e5) {
            e = e5;
            Exception exc = e;
            gVar.locoInspectionLogger.getConnectionLogger().d(gVar.endpoint, gVar.getTransport(), System.currentTimeMillis());
            throw new LocoConnectException(gVar.endpoint.getHostname(), exc);
        }
    }

    public void n() {
        if (this.disposed.compareAndSet(false, true)) {
            this.locoSocket.k();
            D(h.DISCONNECTED);
            Duration.Companion companion = Duration.D;
            C(this, null, Duration.f(DurationKt.t(System.currentTimeMillis(), DurationUnit.MILLISECONDS)), null, null, 13, null);
        }
    }

    public final String o() {
        return hashCode() + "-" + Duration.r(((Stat) this.stat.getValue()).getConnectAt());
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final d getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public Option getOption() {
        return this.option;
    }

    public final Q<Stat> r() {
        return this.stat;
    }

    public final Q<h> s() {
        return this.state;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public Kz0.b getTransport() {
        return this.transport;
    }

    public final boolean u() {
        return !this.disposed.get() && this.locoSocket.o();
    }

    public final void v() {
        i.d(this.clientScope, this.receiveCoroutineContext, (O) null, new M(null), 2, (Object) null);
    }

    public final void w(Function2<? super l, ? super Continuation<? super Unit>, ? extends Object> push) {
        Intrinsics.j(push, "push");
        this.onPushListeners.remove(push);
    }

    public final void x(k locoReq) {
        this.locoSocket.u(locoReq.k()).flush();
        Duration.Companion companion = Duration.D;
        C(this, null, null, Duration.f(DurationKt.t(System.currentTimeMillis(), DurationUnit.MILLISECONDS)), null, 11, null);
    }

    public final b y(k locoReq, v collapsing, boolean stream, boolean stateless, Function2<? super l, ? super Continuation<? super Unit>, ? extends Object> onCompleted, Function0<Unit> onCanceled) {
        Intrinsics.j(locoReq, "locoReq");
        Intrinsics.j(collapsing, "collapsing");
        Intrinsics.j(onCompleted, "onCompleted");
        Intrinsics.j(onCanceled, "onCanceled");
        return new b(locoReq.f(), stream, collapsing, new e(collapsing, locoReq, stateless, null), onCompleted, onCanceled);
    }

    public g(Kz0.b bVar, Option option, d dVar, long j, p pVar, InterfaceC1601n interfaceC1601n, K k) {
        Intrinsics.j(bVar, "transport");
        Intrinsics.j(option, "option");
        Intrinsics.j(dVar, "endpoint");
        Intrinsics.j(pVar, "locoSocket");
        Intrinsics.j(interfaceC1601n, "locoInspectionLogger");
        Intrinsics.j(k, "ioDispatcher");
        this.transport = bVar;
        this.option = option;
        this.endpoint = dVar;
        this.timeout = j;
        this.locoSocket = pVar;
        this.locoInspectionLogger = interfaceC1601n;
        this.ioDispatcher = k;
        this.disposed = new AtomicBoolean(false);
        this.clientScope = N.a(V0.b((A0) null, 1, (Object) null));
        f fVar = new f(CoroutineExceptionHandler.M0, this);
        this.exceptionHandler = fVar;
        K kJ0 = K.j0(k, 1, (String) null, 2, (Object) null);
        L l = new L(g.class.getSimpleName() + "::requestCoroutineContext");
        ThreadLocal<ConcurrentHashMap<Integer, b>> threadLocal = q;
        Intrinsics.i(threadLocal, "sessions");
        this.requestCoroutineContext = kJ0.plus(l).plus(X0.b(threadLocal, (Object) null, 1, (Object) null)).plus(fVar);
        K kJ02 = K.j0(k, 1, (String) null, 2, (Object) null);
        L l2 = new L(g.class.getSimpleName() + "::receiveCoroutineContext");
        Intrinsics.i(threadLocal, "sessions");
        this.receiveCoroutineContext = kJ02.plus(l2).plus(X0.b(threadLocal, (Object) null, 1, (Object) null)).plus(fVar);
        this.stat = T.a(new Stat(0L, 0L, 0L, 0L, 15, null));
        this.state = T.a(h.INITIALIZED);
        this.onPushListeners = ConcurrentHashMap.newKeySet();
    }

    public /* synthetic */ g(Kz0.b bVar, Option option, d dVar, long j, p pVar, InterfaceC1601n interfaceC1601n, K k, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, option, dVar, j, pVar, interfaceC1601n, (i & 64) != 0 ? d0.b() : k, null);
    }
}
