package ry0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.kakao.talk.activity.chatroom.c;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.model.kakaolink.KakaoLinkSpec;
import com.kakao.talk.model.kakaolink.b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.AbstractC0671k;
import ry0.C2603J0;

/* JADX INFO: renamed from: Fp.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionLink.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 22\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u001fB\u0011\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001b\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010 R*\u0010*\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0006@DX\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00101\u001a\u0004\u0018\u00010+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00063"}, d2 = {"LFp/r;", "LFp/k;", "LFp/i;", "LFp/c;", "LFp/j;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "", "q", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Landroid/content/Intent;", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoom", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "Lcom/kakao/talk/model/kakaolink/KakaoLinkSpec;", "value", "Lcom/kakao/talk/model/kakaolink/KakaoLinkSpec;", "p", "()Lcom/kakao/talk/model/kakaolink/KakaoLinkSpec;", "r", "(Lcom/kakao/talk/model/kakaolink/KakaoLinkSpec;)V", "kakaoLink", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0687r extends AbstractC0671k implements InterfaceC0669i, InterfaceC0663c, InterfaceC0670j {
    public static final int h = 8;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public KakaoLinkSpec kakaoLink;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.model.kakaolink.KakaoLinkSpec$KakaoLinkParseException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0687r(Intent intent) throws KakaoLinkSpec.KakaoLinkParseException {
        super(intent);
        Intrinsics.j(intent, "intent");
        o(AbstractC0671k.b.Link);
        q(intent);
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long userId) throws JSONException {
        p().a(listener, userId);
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        p().b(chatRoomId, (long[]) null, listener);
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0669i
    public void d(m listener, String reason) throws Exception {
        p().b(C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null).getId(), (long[]) null, listener);
    }

    @Override // ry0.InterfaceC0670j
    public void e(c chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        p().c(chatRoom.N3().getId());
    }

    @Override // ry0.InterfaceC0670j
    public void f(m listener, String reason, boolean fromFileChatLog) {
        p().b(C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null).getId(), (long[]) null, listener);
    }

    @Override // ry0.AbstractC0671k
    public Intent i(Context context) {
        Intrinsics.j(context, "context");
        return p().d(context, getIntent());
    }

    public final KakaoLinkSpec p() {
        KakaoLinkSpec kakaoLinkSpec = this.kakaoLink;
        if (kakaoLinkSpec != null) {
            return kakaoLinkSpec;
        }
        Intrinsics.B("kakaoLink");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.model.kakaolink.KakaoLinkSpec$KakaoLinkParseException */
    public final void q(Intent intent) throws KakaoLinkSpec.KakaoLinkParseException {
        KakaoLinkSpec kakaoLinkSpecB;
        Intrinsics.j(intent, "intent");
        if (Intrinsics.e(intent.getAction(), "com.kakao.talk.action.ACTION_SEND_LINK_MESSAGE")) {
            try {
                kakaoLinkSpecB = b.a.c(oM.c.a.e((String) null, true, new JSONObject(intent.getStringExtra("EXTRA_CHAT_ATTACHMENT"))));
            } catch (JSONException e) {
                throw new KakaoLinkSpec.KakaoLinkParseException(KakaoLinkSpec.KakaoLinkParseException.a.JSON_PARSING_ERROR, e);
            }
        } else {
            Uri uriK = k();
            if (uriK == null || (kakaoLinkSpecB = b.b(uriK.getEncodedQuery())) == null) {
                throw new KakaoLinkSpec.KakaoLinkParseException(KakaoLinkSpec.KakaoLinkParseException.a.JSON_PARSING_ERROR, new Exception("intent uri is null."));
            }
        }
        r(kakaoLinkSpecB);
        try {
            String string = p().e().toString();
            Intrinsics.i(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.b);
            Intrinsics.i(bytes, "getBytes(...)");
            int length = bytes.length;
            if (length < 10240) {
                return;
            }
            throw new KakaoLinkSpec.KakaoLinkParseException(KakaoLinkSpec.KakaoLinkParseException.a.MAXIMUM_MESSAGE_SIZE_EXCEEDED, length + "bytes");
        } catch (JSONException unused) {
            throw new KakaoLinkSpec.KakaoLinkParseException();
        }
    }

    public final void r(KakaoLinkSpec kakaoLinkSpec) {
        Intrinsics.j(kakaoLinkSpec, "<set-?>");
        this.kakaoLink = kakaoLinkSpec;
    }
}
