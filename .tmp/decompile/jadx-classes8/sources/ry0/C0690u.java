package ry0;

import android.content.Intent;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.manager.send.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;
import ry0.EnumC0700e;

/* JADX INFO: renamed from: Fp.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsConnectables.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J#\u0010\u0016\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"LFp/u;", "LFp/t;", "LFp/i;", "LFp/c;", "Landroid/content/Intent;", "intent", "", "LFp/k;", "connections", "<init>", "(Landroid/content/Intent;Ljava/util/List;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "userId", "", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "", "reason", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "", "r", "()Z", "Lorg/json/JSONObject;", "f", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "Ljava/util/concurrent/atomic/AtomicInteger;", "g", "Ljava/util/concurrent/atomic/AtomicInteger;", "q", "()Ljava/util/concurrent/atomic/AtomicInteger;", "counter", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0690u extends AbstractC0689t implements InterfaceC0669i, InterfaceC0663c {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AtomicInteger counter;

    /* JADX INFO: renamed from: Fp.u$a */
    /* JADX INFO: compiled from: ConnectionOsConnectables.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Fp/u$a", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements m {
        public final /* synthetic */ m b;

        public a(m mVar) {
            this.b = mVar;
        }

        public void onCompleted(c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            Intrinsics.j(sharedChatType, "sharedChatType");
            C0690u.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onCompleted(chatLog, chatRoomId, sharedChatType);
            }
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
            C0690u.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onException(e);
            }
        }

        public void onFailed(int status, String message) {
            C0690u.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onFailed(status, message);
            }
        }
    }

    /* JADX INFO: renamed from: Fp.u$b */
    /* JADX INFO: compiled from: ConnectionOsConnectables.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Fp/u$b", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements m {
        public final /* synthetic */ m b;

        public b(m mVar) {
            this.b = mVar;
        }

        public void onCompleted(c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            Intrinsics.j(sharedChatType, "sharedChatType");
            C0690u.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onCompleted(chatLog, chatRoomId, sharedChatType);
            }
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
            C0690u.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onException(e);
            }
        }

        public void onFailed(int status, String message) {
            C0690u.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onFailed(status, message);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0690u(Intent intent, List<? extends AbstractC0671k> list) {
        super(intent, list);
        Intrinsics.j(intent, "intent");
        Intrinsics.j(list, "connections");
        this.counter = new AtomicInteger();
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long userId) throws Exception {
        AtomicInteger atomicInteger = this.counter;
        List<AbstractC0671k> listP = p();
        int i = 0;
        if (!(listP instanceof Collection) || !listP.isEmpty()) {
            Iterator<T> it = listP.iterator();
            while (it.hasNext()) {
                if ((((AbstractC0671k) it.next()) instanceof InterfaceC0663c) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        atomicInteger.set(i);
        List<AbstractC0671k> listP2 = p();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listP2, 10));
        for (Object obj : listP2) {
            Intrinsics.h(obj, "null cannot be cast to non-null type com.kakao.talk.connection.Broadcastable");
            arrayList.add((InterfaceC0663c) obj);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0663c) it2.next()).a(new a(listener), userId);
        }
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) throws Exception {
        AtomicInteger atomicInteger = this.counter;
        List<AbstractC0671k> listP = p();
        int i = 0;
        if (!(listP instanceof Collection) || !listP.isEmpty()) {
            Iterator<T> it = listP.iterator();
            while (it.hasNext()) {
                if ((((AbstractC0671k) it.next()) instanceof InterfaceC0663c) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        atomicInteger.set(i);
        List<AbstractC0671k> listP2 = p();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listP2, 10));
        for (Object obj : listP2) {
            Intrinsics.h(obj, "null cannot be cast to non-null type com.kakao.talk.connection.Broadcastable");
            arrayList.add((InterfaceC0663c) obj);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0663c) it2.next()).b(new b(listener), chatRoomId);
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0669i
    public void d(m listener, String reason) throws Exception {
        List<AbstractC0671k> listP = p();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listP, 10));
        for (Object obj : listP) {
            Intrinsics.h(obj, "null cannot be cast to non-null type com.kakao.talk.connection.Connectable");
            arrayList.add((InterfaceC0669i) obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC0669i) it.next()).d(listener, reason);
        }
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final AtomicInteger getCounter() {
        return this.counter;
    }

    public final boolean r() {
        return this.counter.get() == 0;
    }
}
