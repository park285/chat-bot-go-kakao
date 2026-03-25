package ry0;

import IZ.a0;
import com.kakao.talk.drawer.error.DrawerNonCrashException;
import eA.C1938i;
import eA.C1946q;
import iy0.s;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.i;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import mM.c;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: hp.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomContentsUpdater.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001JB\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b$\u0010#J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\u0000¢\u0006\u0004\b&\u0010 J\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010(J\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020)2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0002¢\u0006\u0004\b2\u00103J%\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u00104\u001a\u00020\u000f¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>R\u0016\u0010E\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010>R%\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010\u001c¨\u0006K"}, d2 = {"Lhp/f0;", "LIZ/a0$b;", "", "Lhp/t;", "chatRoom", "Lhp/f0$a;", "delegate", "<init>", "(Lhp/t;Lhp/f0$a;)V", "", "key", "value", "", "l", "(Ljava/lang/String;Ljava/lang/String;)V", "", "k", "(Ljava/lang/String;J)V", "", "j", "(Ljava/lang/String;I)V", "m", "(Ljava/lang/String;Z)V", "s", "()I", "Ljava/util/LinkedHashMap;", "", "c", "()Ljava/util/LinkedHashMap;", "toString", "()Ljava/lang/String;", "q", "()Lhp/f0;", "notify", "r", "(Z)Lhp/f0;", "p", "o", "n", "d", "()V", "Ljava/util/concurrent/Future;", "g", "()Ljava/util/concurrent/Future;", "Ljava/lang/Runnable;", "after", "e", "(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;", "b", "()Ljava/lang/Boolean;", "i", "()Z", "lastSeenLogId", "h", "(Ljava/lang/Runnable;J)Ljava/util/concurrent/Future;", "t", "(Ljava/lang/Runnable;)Z", "C", "Lhp/t;", "D", "Lhp/f0$a;", "E", "Z", "isListNotify", "F", "isFriendListNotify", "G", "isChatRoomNotify", "H", "isChatLogNotify", "I", "Ljava/util/LinkedHashMap;", "getValues", "values", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2681f0 extends a0.b<Boolean> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C2730t chatRoom;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final a delegate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public boolean isListNotify;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean isFriendListNotify;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean isChatRoomNotify;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isChatLogNotify;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final LinkedHashMap<String, Object> values;

    /* JADX INFO: renamed from: hp.f0$a */
    /* JADX INFO: compiled from: ChatRoomContentsUpdater.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J%\u0010\u000b\u001a\u00020\u00022\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lhp/f0$a;", "", "", "d", "()Z", "f", "j", "e", "Ljava/util/LinkedHashMap;", "", "values", "g", "(Ljava/util/LinkedHashMap;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        boolean d();

        boolean e();

        boolean f();

        boolean g(LinkedHashMap<String, Object> values);

        boolean j();
    }

    public C2681f0(C2730t c2730t, a aVar) {
        Intrinsics.j(c2730t, "chatRoom");
        Intrinsics.j(aVar, "delegate");
        this.chatRoom = c2730t;
        this.delegate = aVar;
        this.values = new LinkedHashMap<>();
    }

    public static /* synthetic */ Future f(C2681f0 c2681f0, Runnable runnable, int i, Object obj) {
        if ((i & 1) != 0) {
            runnable = null;
        }
        return c2681f0.e(runnable);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() {
        LinkedHashMap<String, Object> linkedHashMapC = c();
        return Boolean.valueOf((linkedHashMapC.isEmpty() || this.delegate.f() || !this.delegate.d() || this.delegate.j()) ? false : this.delegate.g(linkedHashMapC));
    }

    public final synchronized LinkedHashMap<String, Object> c() {
        LinkedHashMap<String, Object> linkedHashMap;
        linkedHashMap = new LinkedHashMap<>(this.values);
        this.values.clear();
        return linkedHashMap;
    }

    public final void d() {
        t(null);
        call();
    }

    @JvmOverloads
    public final Future<Boolean> e(Runnable after) {
        if (!t(after)) {
            Future<Boolean> futureB = sP.a.b(Boolean.FALSE);
            Intrinsics.g(futureB);
            return futureB;
        }
        try {
            Future<Boolean> futureL = a0.a.l(this, after);
            Intrinsics.h(futureL, "null cannot be cast to non-null type java.util.concurrent.Future<kotlin.Boolean>");
            return futureL;
        } catch (Exception unused) {
            Future<Boolean> futureB2 = sP.a.b(Boolean.FALSE);
            Intrinsics.g(futureB2);
            return futureB2;
        }
    }

    public final Future<Boolean> g() {
        String name = Thread.currentThread().getName();
        Intrinsics.i(name, "getName(...)");
        if (!s.Y(name, "dbTaskQueue", false, 2, (Object) null)) {
            return e(null);
        }
        t(null);
        Future<Boolean> futureB = sP.a.b(call());
        Intrinsics.g(futureB);
        return futureB;
    }

    public final Future<Boolean> h(Runnable after, long lastSeenLogId) {
        if (t(after)) {
            Future<Boolean> futureL = a0.a.l(this, after);
            Intrinsics.h(futureL, "null cannot be cast to non-null type java.util.concurrent.Future<kotlin.Boolean>");
            return futureL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ChatRoomContentsUpdater failed,");
        sb.append("\nChatRoomId: " + this.chatRoom.getId());
        sb.append("\nsize: " + s());
        sb.append("\ndelegate.isDestroyedChatRoom(): " + this.delegate.f());
        sb.append("\n!delegate.isCreatedChatRoom(): " + (this.delegate.d() ^ true));
        sb.append("\nlastSeenLogId : " + lastSeenLogId);
        sb.append("\nchatRoom.lastReadLogId : " + this.chatRoom.getLastReadLogId());
        sb.append("\nchatRoom.lastUpdateSeenLogId : " + this.chatRoom.getLastUpdateSeenLogId());
        InterfaceC1569i interfaceC1569iJ = C1560c.a.j();
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        InterfaceC1569i.a.a(interfaceC1569iJ, new DrawerNonCrashException(string), null, 2, null);
        Future<Boolean> futureB = sP.a.b(Boolean.FALSE);
        Intrinsics.g(futureB);
        return futureB;
    }

    public final boolean i() {
        return (this.delegate.f() || !this.delegate.d() || this.delegate.j()) ? false : true;
    }

    public final synchronized void j(String key, int value) {
        Intrinsics.j(key, "key");
        this.values.put(key, Integer.valueOf(value));
    }

    public final synchronized void k(String key, long value) {
        Intrinsics.j(key, "key");
        this.values.put(key, Long.valueOf(value));
    }

    public final synchronized void l(String key, String value) {
        Intrinsics.j(key, "key");
        this.values.put(key, value);
    }

    public final synchronized void m(String key, boolean value) {
        Intrinsics.j(key, "key");
        this.values.put(key, Boolean.valueOf(value));
    }

    public final C2681f0 n() {
        this.isChatLogNotify = true;
        return this;
    }

    public final C2681f0 o(boolean notify) {
        this.isChatRoomNotify = notify;
        return this;
    }

    public final C2681f0 p(boolean notify) {
        this.isFriendListNotify = notify;
        return this;
    }

    public final C2681f0 q() {
        return r(true);
    }

    public final C2681f0 r(boolean notify) {
        this.isListNotify = notify;
        return this;
    }

    public final synchronized int s() {
        return this.values.size();
    }

    public final boolean t(Runnable after) {
        if (s() <= 0 || this.delegate.f() || !this.delegate.d()) {
            if (after != null) {
                after.run();
            }
            return false;
        }
        boolean zE = this.delegate.e();
        if (this.isListNotify || zE) {
            C2603J0.INSTANCE.j().v1(true, this.chatRoom.y1());
            this.isListNotify = false;
        }
        if (this.isChatRoomNotify) {
            Tp.a aVar = Tp.a.a;
            List listListOf = i.listOf(Long.valueOf(this.chatRoom.getId()));
            Boolean bool = Boolean.FALSE;
            aVar.b(new C1938i(26, new Triple(listListOf, bool, bool)));
            this.isChatRoomNotify = false;
        }
        if (this.isFriendListNotify) {
            Tp.a.a.b(new C1946q(4));
            this.isFriendListNotify = false;
        }
        if (this.isChatLogNotify) {
            Tp.a.f(Tp.a.a, new C1938i(31, c.h.a(Long.valueOf(this.chatRoom.getId()))), 0L, 200L, 2, null);
            this.isChatLogNotify = false;
        }
        return true;
    }

    public synchronized String toString() {
        String string;
        string = this.values.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }
}
