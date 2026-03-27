package qA;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: FcmTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ-\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R!\u00100\u001a\u00020+8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b,\u0010\"\u0012\u0004\b/\u0010\u0003\u001a\u0004\b-\u0010.R\"\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"LqA/m;", "", "<init>", "()V", "", "messageId", "payload", "", "s", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/concurrent/Future;", "", "processing", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/Future;)V", "", "seq", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/Future;I)V", "LqA/i;", "reason", "r", "(Ljava/lang/String;Ljava/lang/String;LqA/i;)V", "g", "(Ljava/lang/String;)V", "id", "o", "(Ljava/lang/String;)Ljava/lang/Object;", "T", "defaultValue", "k", "(Ljava/util/concurrent/Future;Ljava/lang/Object;)Ljava/lang/Object;", "Landroid/os/HandlerThread;", "b", "Lkotlin/Lazy;", "i", "()Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/Handler;", "c", "h", "()Landroid/os/Handler;", "handler", "Landroid/os/Looper;", "d", "j", "()Landroid/os/Looper;", "getInternalLooper$app_realRelease$annotations", "internalLooper", "", "e", "Ljava/util/Map;", "tokenStore", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class m {
    public static final m a = new m();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy handlerThread = LazyKt__LazyJVMKt.b(new Function0() { // from class: qA.j
        public final Object invoke() {
            return m.l();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy handler = LazyKt__LazyJVMKt.b(new Function0() { // from class: qA.k
        public final Object invoke() {
            return m.m();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Lazy internalLooper = LazyKt__LazyJVMKt.b(new Function0() { // from class: qA.l
        public final Object invoke() {
            return m.n();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Map<String, Object> tokenStore = new S40.g();
    public static final int f = 8;

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension
    public static final class a implements Runnable {
        public final /* synthetic */ Future C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ int F;

        public a(Future future, String str, String str2, int i) {
            this.C = future;
            this.D = str;
            this.E = str2;
            this.F = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.C.isDone()) {
                m.a.p(this.D, this.E, this.C, this.F + 1);
                return;
            }
            m mVar = m.a;
            if (((Boolean) mVar.k(this.C, Boolean.FALSE)).booleanValue()) {
                return;
            }
            mVar.r(this.D, this.E, i.PUSH_PROCESS_FAILURE);
        }
    }

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension
    public static final class b implements Runnable {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;

        public b(String str, String str2) {
            this.C = str;
            this.D = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.a.r(this.C, this.D, i.SERVICE_DELAYED);
        }
    }

    public static final HandlerThread l() {
        HandlerThread handlerThread2 = new HandlerThread("FcmTrackerThread", 10);
        handlerThread2.start();
        return handlerThread2;
    }

    public static final Handler m() {
        return new Handler(a.j());
    }

    public static final Looper n() {
        return a.i().getLooper();
    }

    public static /* synthetic */ void q(m mVar, String str, String str2, Future future, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        mVar.p(str, str2, future, i);
    }

    @JvmStatic
    public static final void s(String messageId, String payload) {
        Intrinsics.j(messageId, "messageId");
        Intrinsics.j(payload, "payload");
        m mVar = a;
        Handler handlerH = mVar.h();
        Object objO = mVar.o(messageId);
        b bVar = new b(messageId, payload);
        if (objO == null) {
            handlerH.postDelayed(bVar, 10000L);
        } else {
            N2.g.b(handlerH, bVar, objO, 10000L);
        }
    }

    @JvmStatic
    public static final void t(String messageId, String payload, Future<Boolean> processing) {
        Intrinsics.j(messageId, "messageId");
        Intrinsics.j(payload, "payload");
        Intrinsics.j(processing, "processing");
        m mVar = a;
        mVar.g(messageId);
        if (!processing.isDone()) {
            q(mVar, messageId, payload, processing, 0, 8, null);
        } else {
            if (((Boolean) mVar.k(processing, Boolean.FALSE)).booleanValue()) {
                return;
            }
            mVar.r(messageId, payload, i.PUSH_PROCESS_FAILURE_IMMEDIATELY);
        }
    }

    public final void g(String messageId) {
        h().removeCallbacksAndMessages(o(messageId));
    }

    public final Handler h() {
        return (Handler) handler.getValue();
    }

    public final HandlerThread i() {
        return (HandlerThread) handlerThread.getValue();
    }

    public final Looper j() {
        Object value = internalLooper.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (Looper) value;
    }

    public final <T> T k(Future<T> future, T t) {
        try {
            T t2 = future.get();
            Intrinsics.g(t2);
            return t2;
        } catch (Exception e) {
            if (HU.f.a.s2()) {
                InterfaceC1569i.a.a(C1560c.a.j(), e, null, 2, null);
            }
            return t;
        }
    }

    public final Object o(String id) {
        Map<String, Object> map = tokenStore;
        Object obj = map.get(id);
        if (obj != null) {
            return obj;
        }
        Object obj2 = new Object();
        map.put(id, obj2);
        return obj2;
    }

    public final void p(String messageId, String payload, Future<Boolean> processing, int seq) {
        if (seq < 5) {
            h().postDelayed(new a(processing, messageId, payload, seq), 1000L);
        } else {
            r(messageId, payload, i.PUSH_PROCESS_DELAYED);
        }
    }

    public final void r(String messageId, String payload, i reason) {
        try {
            Long lValueOf = Long.valueOf(new JSONObject(payload).optLong("logId", -1L));
            if (lValueOf.longValue() < 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                JK.b.a.f(lValueOf.longValue(), reason.getCode());
            }
        } catch (JSONException unused) {
        }
    }
}
