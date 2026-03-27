package es;

import android.view.View;
import android.widget.FrameLayout;
import com.kakao.adfit.ads.talk.TalkBannerAdView;

/* JADX INFO: compiled from: ChatRoomListGlobalAdChatBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S1 implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final TalkBannerAdView c;

    public S1(FrameLayout frameLayout, FrameLayout frameLayout2, TalkBannerAdView talkBannerAdView) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = talkBannerAdView;
    }

    public static S1 a(View view) {
        int i = 2131362947;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362947);
        if (frameLayout != null) {
            i = 2131366935;
            TalkBannerAdView talkBannerAdViewA = H5.b.a(view, 2131366935);
            if (talkBannerAdViewA != null) {
                return new S1((FrameLayout) view, frameLayout, talkBannerAdViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
