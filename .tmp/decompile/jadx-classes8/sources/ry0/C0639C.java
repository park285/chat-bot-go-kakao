package ry0;

import android.content.Intent;
import com.kakao.talk.activity.chatroom.c;
import com.kakao.talk.manager.send.m;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ry0.C2603J0;

/* JADX INFO: renamed from: Fp.C, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsTextForSharingShortcut.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"LFp/C;", "LFp/A;", "LFp/j;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoom", "", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "Lorg/json/JSONObject;", "k", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "x", "(Lorg/json/JSONObject;)V", "forwardExtra", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0639C extends C0637A implements InterfaceC0670j {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0639C(Intent intent) {
        super(intent);
        Intrinsics.j(intent, "intent");
    }

    @Override // ry0.C0637A, ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0670j
    public void e(c chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        v(null, chatRoom.N3(), null, "CC", true);
    }

    @Override // ry0.InterfaceC0670j
    public void f(m listener, String reason, boolean fromFileChatLog) {
        v(listener, C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null), reason, "CM", false);
    }

    @Override // ry0.C0637A
    public void x(JSONObject jSONObject) {
        this.forwardExtra = jSONObject;
    }
}
