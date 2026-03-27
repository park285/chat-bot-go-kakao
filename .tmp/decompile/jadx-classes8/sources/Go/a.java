package Go;

import Op.c;
import com.kakao.talk.db.model.PostObject;
import com.kakao.talk.db.model.chatlog.A;
import com.kakao.talk.db.model.chatlog.r;
import com.kakao.talk.db.model.chatlog.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostChatLogs.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\b\"\u0015\u0010\r\u001a\u00020\n*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"", "LOp/c;", "a", "[LOp/c;", "POST_MESSAGE_TYPES", "Lcom/kakao/talk/db/model/chatlog/c;", "", "Lcom/kakao/talk/db/model/PostObject;", "(Lcom/kakao/talk/db/model/chatlog/c;)Ljava/util/List;", "postObjects", "", "b", "(LOp/c;)Z", "isPostChatLog", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
public final class a {
    public static final c[] a = {c.Schedule, c.Vote, c.ScheduleForOpenLink, c.VoteForOpenLink, c.Post, c.PostForOpenLink};

    public static final List<PostObject> a(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return cVar instanceof u ? ((u) cVar).z2() : cVar instanceof A ? ((A) cVar).x2() : cVar instanceof r ? ((r) cVar).v2() : CollectionsKt.emptyList();
    }

    public static final boolean b(c cVar) {
        Intrinsics.j(cVar, "<this>");
        return ArraysKt___ArraysKt.l0(a, cVar);
    }
}
