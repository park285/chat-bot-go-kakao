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
import ry0.InterfaceC0670j;

/* JADX INFO: renamed from: Fp.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsChatRoomConnectables.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J+\u0010\u001b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"LFp/s;", "LFp/t;", "LFp/j;", "Landroid/content/Intent;", "intent", "", "LFp/k;", "connections", "<init>", "(Landroid/content/Intent;Ljava/util/List;)V", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoom", "", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "", "reason", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "r", "()Z", "Ljava/util/List;", "connectables", "Lorg/json/JSONObject;", "g", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "Ljava/util/concurrent/atomic/AtomicInteger;", "h", "Ljava/util/concurrent/atomic/AtomicInteger;", "q", "()Ljava/util/concurrent/atomic/AtomicInteger;", "counter", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0688s extends AbstractC0689t implements InterfaceC0670j {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<InterfaceC0670j> connectables;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final AtomicInteger counter;

    /* JADX INFO: renamed from: Fp.s$a */
    /* JADX INFO: compiled from: ConnectionOsChatRoomConnectables.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Fp/s$a", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements m {
        public final /* synthetic */ m b;

        public a(m mVar) {
            this.b = mVar;
        }

        public void onCompleted(c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            Intrinsics.j(sharedChatType, "sharedChatType");
            C0688s.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onCompleted(chatLog, chatRoomId, sharedChatType);
            }
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
            C0688s.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onException(e);
            }
        }

        public void onFailed(int status, String message) {
            C0688s.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onFailed(status, message);
            }
        }
    }

    /* JADX INFO: renamed from: Fp.s$b */
    /* JADX INFO: compiled from: ConnectionOsChatRoomConnectables.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Fp/s$b", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements m {
        public final /* synthetic */ m b;

        public b(m mVar) {
            this.b = mVar;
        }

        public void onCompleted(c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            Intrinsics.j(sharedChatType, "sharedChatType");
            C0688s.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onCompleted(chatLog, chatRoomId, sharedChatType);
            }
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
            C0688s.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onException(e);
            }
        }

        public void onFailed(int status, String message) {
            C0688s.this.getCounter().decrementAndGet();
            m mVar = this.b;
            if (mVar != null) {
                mVar.onFailed(status, message);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0688s(Intent intent, List<? extends AbstractC0671k> list) {
        super(intent, list);
        Intrinsics.j(intent, "intent");
        Intrinsics.j(list, "connections");
        List<? extends AbstractC0671k> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj : list2) {
            Intrinsics.h(obj, "null cannot be cast to non-null type com.kakao.talk.connection.ConnectableToChatRoom");
            arrayList.add((InterfaceC0670j) obj);
        }
        this.connectables = arrayList;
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
        Iterator<T> it2 = this.connectables.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0670j) it2.next()).a(new a(listener), userId);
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
        Iterator<T> it2 = this.connectables.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0670j) it2.next()).b(new b(listener), chatRoomId);
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0670j
    public void e(com.kakao.talk.activity.chatroom.c chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        Iterator<T> it = this.connectables.iterator();
        while (it.hasNext()) {
            ((InterfaceC0670j) it.next()).e(chatRoom);
        }
    }

    @Override // ry0.InterfaceC0670j
    public void f(m listener, String reason, boolean fromFileChatLog) {
        Iterator<T> it = this.connectables.iterator();
        while (it.hasNext()) {
            InterfaceC0670j.a.a((InterfaceC0670j) it.next(), listener, reason, false, 4, null);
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
