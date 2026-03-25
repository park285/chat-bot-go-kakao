package Es;

import android.content.Intent;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.drawer.model.DrawerForwardData;
import com.kakao.talk.drawer.model.share.DrawerMediaInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ry0.C2730t;

/* JADX INFO: compiled from: IDrawerShareManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ4\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0012\u0010\u0013JZ\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u00042\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000bH¦@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000bH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001cH&¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0$H&¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"LEs/b;", "", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "e", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhp/t;", "chatRoom", "a", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "mediaIds", "", "chatRoomId", "bundled", "Lcom/kakao/talk/drawer/model/DrawerForwardData;", "h", "(Ljava/util/List;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentLogId", "tokens", "longMessage", "markdown", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "c", "(JJLjava/util/List;Ljava/lang/String;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;", "mediaInfoList", "Landroid/content/Intent;", "d", "(Ljava/util/List;)Landroid/content/Intent;", "mediaInfo", "b", "(Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;)Landroid/content/Intent;", "", "g", "([Ljava/lang/String;)Z", "f", "(Lcom/kakao/talk/db/model/chatlog/c;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {
    Object a(C2730t c2730t, Continuation<? super C2730t> continuation);

    Intent b(DrawerMediaInfo mediaInfo);

    Object c(long j, long j2, List<String> list, String str, boolean z, List<Spoiler> list2, Continuation<? super List<DrawerForwardData>> continuation);

    Intent d(List<DrawerMediaInfo> mediaInfoList);

    Object e(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super Boolean> continuation);

    Intent f(com.kakao.talk.db.model.chatlog.c chatLog);

    boolean g(String[] tokens);

    Object h(List<String> list, long j, boolean z, Continuation<? super List<DrawerForwardData>> continuation);
}
