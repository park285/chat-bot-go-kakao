package Cu;

import com.kakao.talk.drawer.model.chatlog.DrawerChatInfo;
import com.kakao.talk.drawer.model.chatlog.DrawerChatInfoMember;
import com.kakao.talk.drawer.model.chatlog.DrawerChatMeta;
import cq.ChatInfo;
import cq.ChatInfoMember;
import cq.ChatMeta;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawerChatInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfo;", "Lcq/b;", "a", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfo;)Lcq/b;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;", "Lcq/e;", "c", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;)Lcq/e;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;", "Lcq/c;", "b", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;)Lcq/c;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {
    public static final ChatInfo a(DrawerChatInfo drawerChatInfo) {
        List listEmptyList;
        List listEmptyList2;
        Intrinsics.j(drawerChatInfo, "<this>");
        long chatId = drawerChatInfo.getChatId();
        String type = drawerChatInfo.getType();
        int memberCnt = drawerChatInfo.getMemberCnt();
        int newMsgCnt = drawerChatInfo.getNewMsgCnt();
        long inviterId = drawerChatInfo.getInviterId();
        long lastSeenLogId = drawerChatInfo.getLastSeenLogId();
        List<DrawerChatInfoMember> listD = drawerChatInfo.d();
        if (listD != null) {
            List<DrawerChatInfoMember> list = listD;
            listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(b((DrawerChatInfoMember) it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Boolean pushAlert = drawerChatInfo.getPushAlert();
        boolean zBooleanValue = pushAlert != null ? pushAlert.booleanValue() : true;
        int joinedAtForNewMem = drawerChatInfo.getJoinedAtForNewMem();
        List<DrawerChatMeta> listC = drawerChatInfo.c();
        if (listC != null) {
            List<DrawerChatMeta> list2 = listC;
            listEmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(c((DrawerChatMeta) it2.next()));
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return new ChatInfo(chatId, type, memberCnt, newMsgCnt, inviterId, lastSeenLogId, null, listEmptyList, zBooleanValue, joinedAtForNewMem, listEmptyList2, -1L, -1, 0L, null);
    }

    public static final ChatInfoMember b(DrawerChatInfoMember drawerChatInfoMember) {
        Intrinsics.j(drawerChatInfoMember, "<this>");
        return new ChatInfoMember(drawerChatInfoMember.getUserId(), drawerChatInfoMember.getNickName(), drawerChatInfoMember.getProfileImageUrl());
    }

    public static final ChatMeta c(DrawerChatMeta drawerChatMeta) {
        Intrinsics.j(drawerChatMeta, "<this>");
        return new ChatMeta(drawerChatMeta.getType(), drawerChatMeta.getRevision(), drawerChatMeta.getAuthorId(), drawerChatMeta.getContent(), drawerChatMeta.getUpdatedAt(), Boolean.valueOf(drawerChatMeta.getNeverShowAgain()), Boolean.valueOf(drawerChatMeta.getIsIconMode()));
    }
}
