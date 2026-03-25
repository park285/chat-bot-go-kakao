package uy0;

import Es.b;
import android.content.Intent;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.drawer.model.DrawerForwardData;
import com.kakao.talk.drawer.model.share.DrawerMediaInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: DummyDrawerShare.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015JV\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u00062\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\rH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020 2\u0006\u0010#\u001a\u00020\u001eH\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0&H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010 2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"LAs/i;", "LEs/b;", "<init>", "()V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "e", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhp/t;", "chatRoom", "a", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "mediaIds", "", "chatRoomId", "bundled", "Lcom/kakao/talk/drawer/model/DrawerForwardData;", "h", "(Ljava/util/List;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentLogId", "tokens", "longMessage", "markdown", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "c", "(JJLjava/util/List;Ljava/lang/String;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;", "mediaInfoList", "Landroid/content/Intent;", "d", "(Ljava/util/List;)Landroid/content/Intent;", "mediaInfo", "b", "(Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;)Landroid/content/Intent;", "", "g", "([Ljava/lang/String;)Z", "f", "(Lcom/kakao/talk/db/model/chatlog/c;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements b {
    public static final i a = new i();

    @Override // Es.b
    public Object a(C2730t c2730t, Continuation<? super C2730t> continuation) {
        throw new UnsupportedOperationException("DummyDrawerShare does not support createChatRoom() method.");
    }

    @Override // Es.b
    public Intent b(DrawerMediaInfo mediaInfo) {
        Intrinsics.j(mediaInfo, "mediaInfo");
        return new Intent();
    }

    @Override // Es.b
    public Object c(long j, long j2, List<String> list, String str, boolean z, List<Spoiler> list2, Continuation<? super List<DrawerForwardData>> continuation) {
        throw new UnsupportedOperationException("DummyDrawerShare does not support requestForwardForChatLog() method.");
    }

    @Override // Es.b
    public Intent d(List<DrawerMediaInfo> mediaInfoList) {
        Intrinsics.j(mediaInfoList, "mediaInfoList");
        return new Intent();
    }

    @Override // Es.b
    public Object e(c cVar, Continuation<? super Boolean> continuation) {
        return Boxing.a(false);
    }

    @Override // Es.b
    public Intent f(c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        return null;
    }

    @Override // Es.b
    public boolean g(String[] tokens) {
        Intrinsics.j(tokens, "tokens");
        return false;
    }

    @Override // Es.b
    public Object h(List<String> list, long j, boolean z, Continuation<? super List<DrawerForwardData>> continuation) {
        throw new UnsupportedOperationException("DummyDrawerShare does not support requestForwardForMediaIds() method.");
    }
}
