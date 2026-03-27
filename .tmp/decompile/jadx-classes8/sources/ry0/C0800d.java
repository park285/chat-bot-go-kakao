package ry0;

import IZ.C;
import Op.a;
import android.text.Editable;
import com.kakao.talk.activity.chatroom.inputbox.view.ChatRoomEditText;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.widget.chip.type.UserChip;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2730t;

/* JADX INFO: renamed from: Ko.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiChatBotManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"LKo/d;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "e", "(Lhp/t;)Z", "LOp/a;", "refererType", "", "chatBotProfileId", "f", "(Lhp/t;LOp/a;J)Z", "g", "d", "(Lhp/t;J)Z", "userId", "h", "(J)Z", "Landroid/text/Editable;", "editable", "", "b", "(Landroid/text/Editable;)Ljava/util/List;", "Lcom/kakao/talk/activity/chatroom/inputbox/view/ChatRoomEditText;", "editText", "c", "(Lhp/t;Lcom/kakao/talk/activity/chatroom/inputbox/view/ChatRoomEditText;)Z", "a", "(Lhp/t;Lcom/kakao/talk/activity/chatroom/inputbox/view/ChatRoomEditText;)Ljava/lang/Long;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0800d {
    public static final C0800d a = new C0800d();

    public final Long a(C2730t chatRoom, ChatRoomEditText editText) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(editText, "editText");
        Set setIntersect = CollectionsKt.intersect(chatRoom.V(), CollectionsKt.toSet(b(editText.getText())));
        if (setIntersect.size() == 1) {
            return (Long) CollectionsKt.first(setIntersect);
        }
        return null;
    }

    public final List<Long> b(Editable editable) {
        UserChip[] userChipArr;
        if (editable == null || (userChipArr = (UserChip[]) editable.getSpans(0, editable.length(), UserChip.class)) == null) {
            userChipArr = new UserChip[0];
        }
        ArrayList arrayList = new ArrayList(userChipArr.length);
        for (UserChip userChip : userChipArr) {
            arrayList.add(Long.valueOf(userChip.getUserId()));
        }
        return arrayList;
    }

    public final boolean c(C2730t chatRoom, ChatRoomEditText editText) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(editText, "editText");
        if (chatRoom.V().isEmpty()) {
            return false;
        }
        return !CollectionsKt.intersect(chatRoom.V(), CollectionsKt.toSet(b(editText.getText()))).isEmpty();
    }

    public final boolean d(C2730t chatRoom, long chatBotProfileId) {
        Intrinsics.j(chatRoom, "chatRoom");
        return chatRoom.V().contains(Long.valueOf(chatBotProfileId));
    }

    public final boolean e(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        return chatRoom.H2() || C2844b.n(chatRoom.y1());
    }

    public final boolean f(C2730t chatRoom, a refererType, long chatBotProfileId) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(refererType, "refererType");
        return e(chatRoom) && refererType == a.AI_CHAT_BOT && d(chatRoom, chatBotProfileId);
    }

    public final boolean g(C2730t chatRoom, a refererType, long chatBotProfileId) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(refererType, "refererType");
        return e(chatRoom) && refererType == a.AI_CHAT_BOT && !d(chatRoom, chatBotProfileId);
    }

    public final boolean h(long userId) {
        Friend friendP = C.a.p(userId);
        return friendP == null || !friendP.getType().getIsCompleted();
    }
}
