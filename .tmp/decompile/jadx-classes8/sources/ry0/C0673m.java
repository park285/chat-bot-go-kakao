package ry0;

import HU.h;
import Op.c;
import an.C1580b;
import android.content.Intent;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import mf.Z3;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2603J0;
import ry0.C2730t;

/* JADX INFO: renamed from: Fp.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionChatMessage.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010!\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010\u001bR\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010.\u001a\u0004\u0018\u00010\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"LFp/m;", "LFp/k;", "LFp/j;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoom", "", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "toString", "()Ljava/lang/String;", "Lhp/t;", "p", "(Lhp/t;)V", "Ljava/lang/String;", "getMessage", "message", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "attachment", "LOp/c;", "g", "LOp/c;", "chatMessageType", "h", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C0673m extends AbstractC0671k implements InterfaceC0670j {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public JSONObject attachment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final c chatMessageType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0673m(Intent intent) {
        super(intent);
        Intrinsics.j(intent, "intent");
        this.message = intent.getStringExtra("EXTRA_CHAT_MESSAGE");
        String stringExtra = intent.getStringExtra("EXTRA_CHAT_ATTACHMENT");
        this.chatMessageType = c.INSTANCE.b(intent.getIntExtra("EXTRA_CHAT_MESSAGE_TYPE_VALUE", c.UNDEFINED.getValue()));
        if (stringExtra == null || StringsKt__StringsKt.z0(stringExtra)) {
            this.attachment = new JSONObject();
            return;
        }
        try {
            this.attachment = new JSONObject(stringExtra);
        } catch (JSONException unused) {
            this.attachment = new JSONObject();
        }
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long userId) {
        EnumC2843a enumC2843a = EnumC2843a.NormalDirect;
        if (userId == h.a.t()) {
            enumC2843a = EnumC2843a.Memo;
        }
        C2730t c2730tW0 = C2603J0.INSTANCE.j().W0(enumC2843a, new long[]{userId});
        ChatSendingLogRequest.f.u(c2730tW0, new ChatSendingLog.b(c2730tW0.getId(), this.chatMessageType, 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(this.attachment).j(this.message).l(C0673m.class, "B").b(), ChatSendingLogRequest.c.Connect, listener, true);
        p(c2730tW0);
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
        if (c2730tD0 != null) {
            ChatSendingLogRequest.f.u(c2730tD0, new ChatSendingLog.b(c2730tD0.getId(), this.chatMessageType, 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(this.attachment).j(this.message).l(C0673m.class, "B").b(), ChatSendingLogRequest.c.Connect, listener, true);
            p(c2730tD0);
        } else if (listener != null) {
            listener.onFailed(-1000, "chatRoom is not found");
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0670j
    public void e(com.kakao.talk.activity.chatroom.c chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        Z3 z3U9 = chatRoom.u9();
        c cVar = this.chatMessageType;
        String string = this.attachment.toString();
        Intrinsics.i(string, "toString(...)");
        z3U9.h(cVar, string, ChatSendingLogRequest.c.Connect, this.message, getIntent());
        p(chatRoom.u9().e());
    }

    @Override // ry0.InterfaceC0670j
    public void f(m listener, String reason, boolean fromFileChatLog) {
        C2730t c2730tV0 = C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null);
        ChatSendingLogRequest.c cVar = ChatSendingLogRequest.c.None;
        c cVar2 = this.chatMessageType;
        if (cVar2 == c.Profile) {
            cVar = ChatSendingLogRequest.c.Normal;
        } else if (cVar2 == c.SharpSearch) {
            cVar = ChatSendingLogRequest.c.Connect;
        }
        ChatSendingLogRequest.c cVar3 = cVar;
        ChatSendingLogRequest.f.u(c2730tV0, new ChatSendingLog.b(c2730tV0.getId(), this.chatMessageType, 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(this.attachment).j(this.message).l(C0673m.class, "C").b(), cVar3, listener, false);
        p(c2730tV0);
    }

    public final void p(C2730t chatRoom) {
        try {
            Result.Companion companion = Result.D;
            c cVar = this.chatMessageType;
            if (cVar != c.Leverage) {
                return;
            }
            C1580b c1580b = C1580b.a;
            int value = cVar.getValue();
            String string = this.attachment.toString();
            Intrinsics.i(string, "toString(...)");
            c1580b.g(chatRoom, value, string, getIntent().getIntExtra("cardPosition", 0), getIntent().getStringExtra("carouselType"));
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public String toString() {
        return "ConnectionChatMessage [message = " + this.message + ", attachment = " + this.attachment + ", chatMessageType = " + this.chatMessageType + "]";
    }
}
