package Es;

import android.content.Intent;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.drawer.warehouse.WarehouseMediaInfo;
import com.kakao.talk.drawer.warehouse.repository.api.data.Message;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ry0.C2730t;

/* JADX INFO: compiled from: IWarehouseShareManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\u000f\u0010\u0010Jb\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\f2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\tH¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H¦@¢\u0006\u0004\b\u001b\u0010\u001cJ$\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\tH&¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LEs/d;", "", "Lhp/t;", "chatRoom", "a", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "originChatId", "targetChatRoomId", "", "", "mediaIds", "", "bundled", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/Message;", "b", "(JJLjava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentLogId", "tokens", "longMessage", "hasMarkdown", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "c", "(JJJLjava/util/List;Ljava/lang/String;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "f", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Intent;", "d", "(Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/drawer/warehouse/WarehouseMediaInfo;", "mediaInfos", "e", "(JLjava/util/List;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {
    Object a(C2730t c2730t, Continuation<? super C2730t> continuation);

    Object b(long j, long j2, List<String> list, boolean z, Continuation<? super List<Message>> continuation);

    Object c(long j, long j2, long j3, List<String> list, String str, boolean z, List<Spoiler> list2, Continuation<? super List<Message>> continuation);

    Object d(com.kakao.talk.db.model.chatlog.c cVar, C2730t c2730t, Continuation<? super Intent> continuation);

    Intent e(long originChatId, List<WarehouseMediaInfo> mediaInfos);

    Object f(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super Boolean> continuation);
}
