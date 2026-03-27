package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.kakao.adfit.ads.talk.TalkMediaAdView;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.ad.BizBoardFrameLayout;

/* JADX INFO: renamed from: es.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsListAdChatBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2217j6 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final BizBoardFrameLayout c;
    public final ThemeView d;
    public final TalkMediaAdView e;

    public C2217j6(LinearLayout linearLayout, FrameLayout frameLayout, BizBoardFrameLayout bizBoardFrameLayout, ThemeView themeView, TalkMediaAdView talkMediaAdView) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = bizBoardFrameLayout;
        this.d = themeView;
        this.e = talkMediaAdView;
    }

    public static C2217j6 a(View view) {
        int i = 2131362245;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362245);
        if (frameLayout != null) {
            i = 2131362947;
            BizBoardFrameLayout bizBoardFrameLayoutA = H5.b.a(view, 2131362947);
            if (bizBoardFrameLayoutA != null) {
                i = 2131363264;
                ThemeView themeViewA = H5.b.a(view, 2131363264);
                if (themeViewA != null) {
                    i = 2131366939;
                    TalkMediaAdView talkMediaAdViewA = H5.b.a(view, 2131366939);
                    if (talkMediaAdViewA != null) {
                        return new C2217j6((LinearLayout) view, frameLayout, bizBoardFrameLayoutA, themeViewA, talkMediaAdViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
