package uy0;

import Es.d;
import android.content.Intent;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.drawer.warehouse.WarehouseMediaInfo;
import com.kakao.talk.drawer.warehouse.repository.api.data.Message;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: DummyWarehouseShare.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007J<\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J^\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u000e2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000bH\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ$\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b \u0010!J%\u0010$\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000bH\u0016¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"LAs/u;", "LEs/d;", "<init>", "()V", "Lhp/t;", "chatRoom", "a", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "originChatId", "targetChatRoomId", "", "", "mediaIds", "", "bundled", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/Message;", "b", "(JJLjava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentLogId", "tokens", "longMessage", "hasMarkdown", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "c", "(JJJLjava/util/List;Ljava/lang/String;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "f", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Intent;", "d", "(Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/drawer/warehouse/WarehouseMediaInfo;", "mediaInfos", "e", "(JLjava/util/List;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u implements d {
    public static final u a = new u();

    @Override // Es.d
    public Object a(C2730t c2730t, Continuation<? super C2730t> continuation) {
        throw new UnsupportedOperationException("DummyWarehouseShare does not support createChatRoom() method.");
    }

    @Override // Es.d
    public Object b(long j, long j2, List<String> list, boolean z, Continuation<? super List<Message>> continuation) {
        return CollectionsKt.emptyList();
    }

    @Override // Es.d
    public Object c(long j, long j2, long j3, List<String> list, String str, boolean z, List<Spoiler> list2, Continuation<? super List<Message>> continuation) {
        return CollectionsKt.emptyList();
    }

    @Override // Es.d
    public Object d(c cVar, C2730t c2730t, Continuation<? super Intent> continuation) {
        return null;
    }

    @Override // Es.d
    public Intent e(long originChatId, List<WarehouseMediaInfo> mediaInfos) {
        Intrinsics.j(mediaInfos, "mediaInfos");
        return new Intent();
    }

    @Override // Es.d
    public Object f(c cVar, Continuation<? super Boolean> continuation) {
        return Boxing.a(false);
    }
}
