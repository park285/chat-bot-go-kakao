package cs;

import as.ChatLogEntityWithDeleted;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: cs.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0002*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\t0\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u0011\u0010\u000b\u001a\u00020\u0002*\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "Lcs/c;", "Lcom/kakao/talk/db/model/chatlog/c;", "d", "(Ljava/util/List;)Ljava/util/List;", "b", "(Lcs/c;)Lcom/kakao/talk/db/model/chatlog/c;", "c", "(Lcom/kakao/talk/db/model/chatlog/c;)Lcs/c;", "Las/n;", "e", "a", "(Las/n;)Lcom/kakao/talk/db/model/chatlog/c;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1917d {
    public static final com.kakao.talk.db.model.chatlog.c a(ChatLogEntityWithDeleted chatLogEntityWithDeleted) {
        Intrinsics.j(chatLogEntityWithDeleted, "<this>");
        return com.kakao.talk.db.model.chatlog.c.INSTANCE.H(chatLogEntityWithDeleted);
    }

    public static final com.kakao.talk.db.model.chatlog.c b(C1916c c1916c) {
        Intrinsics.j(c1916c, "<this>");
        return com.kakao.talk.db.model.chatlog.c.INSTANCE.v(c1916c);
    }

    public static final C1916c c(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return C1916c.INSTANCE.a(cVar);
    }

    public static final List<com.kakao.talk.db.model.chatlog.c> d(List<C1916c> list) {
        Intrinsics.j(list, "<this>");
        List<C1916c> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((C1916c) it.next()));
        }
        return arrayList;
    }

    public static final List<com.kakao.talk.db.model.chatlog.c> e(List<ChatLogEntityWithDeleted> list) {
        Intrinsics.j(list, "<this>");
        List<ChatLogEntityWithDeleted> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(a((ChatLogEntityWithDeleted) it.next()));
        }
        return arrayList;
    }
}
