package Tp;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import tA0.c;

/* JADX INFO: compiled from: EventBusManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\n\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001d\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0012J'\u0010\u0019\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#¨\u0006%"}, d2 = {"LTp/a;", "", "<init>", "()V", "subscriber", "", "i", "(Ljava/lang/Object;)V", "k", "", "a", "(Ljava/lang/Object;)Z", "event", "b", "LUp/a;", "", "delayMillis", "c", "(LUp/a;J)V", "j", "(LUp/a;)V", "throttleTime", "d", "delayTime", "g", "e", "(LUp/a;JJ)V", "", "key", "h", "(LUp/a;Ljava/lang/String;JJ)V", "", "Ljava/util/Map;", "throttleMap", "LTp/a$a;", "LTp/a$a;", "mainHandler", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<String, Long> throttleMap = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final HandlerC0166a mainHandler;
    public static final int d;

    /* JADX INFO: renamed from: Tp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventBusManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LTp/a$a;", "Landroid/os/Handler;", "Landroid/os/Looper;", "looper", "<init>", "(Landroid/os/Looper;)V", "Landroid/os/Message;", "msg", "", "handleMessage", "(Landroid/os/Message;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HandlerC0166a extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC0166a(Looper looper) {
            super(looper);
            Intrinsics.j(looper, "looper");
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.j(msg, "msg");
            c.c().m(msg.obj);
        }
    }

    /* JADX INFO: compiled from: EventBusManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LTp/a$b;", "", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
    }

    static {
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.i(mainLooper, "getMainLooper(...)");
        mainHandler = new HandlerC0166a(mainLooper);
        d = 8;
    }

    @JvmStatic
    public static final boolean a(Object subscriber) {
        return c.c().k(subscriber);
    }

    public static /* synthetic */ void f(a aVar, Up.a aVar2, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1000;
        }
        aVar.e(aVar2, j, j2);
    }

    @JvmStatic
    public static final void i(Object subscriber) {
        c.c().r(subscriber);
    }

    @JvmStatic
    public static final void k(Object subscriber) {
        c.c().u(subscriber);
    }

    public final void b(Object event) {
        c.c().m(event);
    }

    public final void c(Up.a event, long delayMillis) {
        Intrinsics.j(event, "event");
        HandlerC0166a handlerC0166a = mainHandler;
        Message messageObtainMessage = handlerC0166a.obtainMessage();
        messageObtainMessage.what = event.a();
        messageObtainMessage.obj = event;
        Intrinsics.i(messageObtainMessage, "apply(...)");
        handlerC0166a.sendMessageAtTime(messageObtainMessage, SystemClock.uptimeMillis() + delayMillis);
    }

    public final void d(Up.a event, long throttleTime) {
        Intrinsics.j(event, "event");
        Map<String, Long> map = throttleMap;
        Long l = map.get(event.getClass().getName());
        long jLongValue = l != null ? l.longValue() : 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - jLongValue > throttleTime) {
            map.put(event.getClass().getName(), Long.valueOf(jElapsedRealtime));
            c.c().m(event);
        }
    }

    public final void e(Up.a event, long throttleTime, long delayTime) {
        Intrinsics.j(event, "event");
        h(event, event.getClass().getName() + event.a(), throttleTime, delayTime);
    }

    public final void g(Up.a event, long delayTime) {
        Intrinsics.j(event, "event");
        String name = event.getClass().getName();
        Intrinsics.i(name, "getName(...)");
        h(event, name, 1000L, delayTime);
    }

    public final void h(Up.a event, String key, long throttleTime, long delayTime) {
        Map<String, Long> map = throttleMap;
        Long l = map.get(key);
        long jLongValue = l != null ? l.longValue() : 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - jLongValue > throttleTime) {
            map.put(key, Long.valueOf(jElapsedRealtime));
            c.c().m(event);
        } else {
            j(event);
            c(event, delayTime);
        }
    }

    public final void j(Up.a event) {
        Intrinsics.j(event, "event");
        mainHandler.removeMessages(event.a());
    }
}
