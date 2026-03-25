package Qm;

import kotlin.Metadata;
import ry0.C0984a;

/* JADX INFO: compiled from: ChatBubbleConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LQm/a;", "LRq/a;", "<init>", "()V", "", "agreement", "F", "()Z", "G", "(Z)V", "isAgreementViewMessageInSubDevice", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends C0984a {
    public static final a g = new a();

    public a() {
        super("KakaoTalk.bubble.perferences");
    }

    public final boolean F() {
        return r("key_agreement_view_alimtalk_message_subdevice", false);
    }

    public final void G(boolean z) {
        n("key_agreement_view_alimtalk_message_subdevice", z);
    }
}
