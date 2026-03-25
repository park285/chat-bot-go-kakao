package Mo;

import Ro.i;
import Ro.l;
import com.kakao.talk.chatbot.model.ChatBotModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatBotListModelMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/chatbot/model/ChatBotModel;", "", "alreadyAdded", "LRo/l;", "b", "(Lcom/kakao/talk/chatbot/model/ChatBotModel;Z)LRo/l;", "LRo/i;", "a", "(Lcom/kakao/talk/chatbot/model/ChatBotModel;Z)LRo/i;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final i a(ChatBotModel chatBotModel, boolean z) {
        Intrinsics.j(chatBotModel, "<this>");
        return new i(b(chatBotModel, z));
    }

    public static final l b(ChatBotModel chatBotModel, boolean z) {
        Intrinsics.j(chatBotModel, "<this>");
        String id = chatBotModel.getId();
        long profileId = chatBotModel.getProfileId();
        String profileName = chatBotModel.getProfileName();
        String comment = chatBotModel.getComment();
        String profileImage = chatBotModel.getProfileImage();
        if (profileImage == null) {
            profileImage = "";
        }
        return new l(id, profileId, profileName, comment, profileImage, z);
    }
}
