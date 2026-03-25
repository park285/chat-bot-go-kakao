package an;

import com.kakao.talk.bubble.log.LogItem;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.db.model.chatlog.v;
import com.kakao.talk.net.okhttp.model.Status;
import com.kakao.talk.net.retrofit.service.TalkShareService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import ry0.C1147l;
import ry0.C2730t;

/* JADX INFO: renamed from: an.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharpSearchLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"¨\u0006$"}, d2 = {"Lan/h;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/v;", "chatLog", "Ljava/lang/Runnable;", "success", "", "d", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/v;Ljava/lang/Runnable;)V", "", "clickUrl", "clickPos", "c", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/v;Ljava/lang/String;Ljava/lang/String;)V", "", "chatLogId", "did", "template", "", "isSender", "Lcom/kakao/talk/bubble/log/LogItem;", "a", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/kakao/talk/bubble/log/LogItem;", "Lorg/json/JSONObject;", "attachment", "b", "(JLorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Z)Lcom/kakao/talk/bubble/log/LogItem;", "e", "()Z", "", "I", "CT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1586h {
    public static final C1586h a = new C1586h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final int CT = Op.c.SharpSearch.getValue();

    public final LogItem a(long chatLogId, String did, String template, String clickUrl, String clickPos, boolean isSender) {
        LogItem logItem = new LogItem("sharp", isSender, CT, template, did, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, System.currentTimeMillis(), String.valueOf(chatLogId), C1581c.a.a(5), (String) null, 0L, 0L, (String) null, (String) null, (String) null, 4136928, (DefaultConstructorMarker) null);
        if (clickUrl != null && !StringsKt__StringsKt.z0(clickUrl)) {
            logItem.d(clickUrl);
        }
        if (clickPos != null && !StringsKt__StringsKt.z0(clickPos)) {
            logItem.c(clickPos);
        }
        return logItem;
    }

    public final LogItem b(long chatLogId, JSONObject attachment, String clickUrl, String clickPos, boolean isSender) {
        ShareMessageAttachment.Companion companion = ShareMessageAttachment.INSTANCE;
        String string = attachment.toString();
        Intrinsics.i(string, "toString(...)");
        ShareMessageAttachment shareMessageAttachmentB = companion.b(string);
        return a(chatLogId, shareMessageAttachmentB.getLink(), shareMessageAttachmentB.k().getLabel(), clickUrl, clickPos, isSender);
    }

    public final void c(C2730t chatRoom, v chatLog, String clickUrl, String clickPos) {
        JSONObject jSONObject;
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(clickUrl, "clickUrl");
        Intrinsics.j(clickPos, "clickPos");
        if (e() || (jSONObject = chatLog.get_attachmentJson()) == null) {
            return;
        }
        ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("click", chatRoom, kotlin.collections.i.listOf(b(chatLog.getId(), jSONObject, clickUrl, clickPos, chatLog.f())))).j0(FP.b.Companion.a());
    }

    public final void d(C2730t chatRoom, v chatLog, Runnable success) {
        JSONObject jSONObject;
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(success, "success");
        if (e() || (jSONObject = chatLog.get_attachmentJson()) == null) {
            return;
        }
        ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("vimp", chatRoom, kotlin.collections.i.listOf(b(chatLog.getId(), jSONObject, null, null, chatLog.f())))).j0(new a(success, FP.e.f.a().c()));
    }

    public final boolean e() {
        return !C1147l.c(Kp.b.a).b().t();
    }

    /* JADX INFO: renamed from: an.h$a */
    /* JADX INFO: compiled from: SharpSearchLog.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"an/h$a", "LFP/b;", "Ljava/lang/Void;", "Lcom/kakao/talk/net/okhttp/model/Status;", "status", "aVoid", "", "c", "(Lcom/kakao/talk/net/okhttp/model/Status;Ljava/lang/Void;)V", "onFailed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends FP.b<Void> {
        public final /* synthetic */ Runnable C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Runnable runnable, FP.e eVar) {
            super(eVar);
            this.C = runnable;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSucceed(Status status, Void aVoid) throws Throwable {
            Intrinsics.j(status, "status");
            this.C.run();
        }

        public void onFailed() {
        }
    }
}
