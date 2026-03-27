package an;

import com.kakao.talk.activity.bot.model.supplement.QuickReplySupplementV2;
import com.kakao.talk.bubble.log.LogItem;
import com.kakao.talk.net.retrofit.service.TalkShareService;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1147l;
import ry0.C2730t;

/* JADX INFO: renamed from: an.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QuickReplyLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lan/f;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "clickUrl", "clickPos", "uid", "", "b", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "chatLogId", "Lcom/kakao/talk/activity/bot/model/supplement/QuickReplySupplementV2$QuickReplyInfo;", "info", "", "chatMessageType", "Lcom/kakao/talk/bubble/log/LogItem;", "a", "(JLcom/kakao/talk/activity/bot/model/supplement/QuickReplySupplementV2$QuickReplyInfo;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/bubble/log/LogItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1584f {
    public static final C1584f a = new C1584f();

    public final LogItem a(long chatLogId, QuickReplySupplementV2.QuickReplyInfo info, int chatMessageType, String clickUrl, String clickPos, String uid) {
        return new LogItem(info.c(), false, chatMessageType, "quickReply", info.b(), info.d(), (String) null, clickUrl, (String) null, clickPos, 0, uid, (String) null, System.currentTimeMillis(), String.valueOf(chatLogId), C1581c.a.a(5), (String) null, 0L, 0L, (String) null, (String) null, (String) null, 4134210, (DefaultConstructorMarker) null);
    }

    public final void b(C2730t chatRoom, com.kakao.talk.db.model.chatlog.c chatLog, String clickUrl, String clickPos, String uid) {
        QuickReplySupplementV2.QuickReplyInfo quickReplyInfoK;
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(clickPos, "clickPos");
        if (C1147l.c(Kp.b.a).b().t() && (quickReplyInfoK = gf.f.a.k(chatLog)) != null) {
            LogItem logItemA = a.a(chatLog.getId(), quickReplyInfoK, chatLog.getType(), clickUrl, clickPos, uid);
            Objects.toString(logItemA);
            ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("click", chatRoom, kotlin.collections.i.listOf(logItemA))).j0(FP.b.Companion.a());
        }
    }
}
