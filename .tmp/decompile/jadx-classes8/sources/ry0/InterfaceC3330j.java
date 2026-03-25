package ry0;

import android.content.Context;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.db.model.chatlog.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ry0.C2730t;

/* JADX INFO: renamed from: yn.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UniversalLinkProcessor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J>\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0004\b\f\u0010\rJF\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u000f\u0010\u0010J<\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lyn/j;", "", "Landroid/content/Context;", "context", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lhp/t;", "chatRoom", "", "url", "sid", "", "b", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth", "a", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "linkData", "Lyn/i;", "c", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC3330j {
    Object a(Context context, c cVar, C2730t c2730t, String str, String str2, boolean z, Continuation<? super Boolean> continuation);

    Object b(Context context, c cVar, C2730t c2730t, String str, String str2, Continuation<? super Boolean> continuation);

    Object c(Context context, c cVar, C2730t c2730t, UniversalLinkData universalLinkData, String str, Continuation<? super AbstractC3329i> continuation);
}
