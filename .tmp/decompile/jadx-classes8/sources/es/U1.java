package es;

import android.view.View;
import android.widget.FrameLayout;
import com.kakao.adfit.ads.talk.TalkMediaAdView;
import com.kakao.talk.widget.ad.BizBoardFrameLayout;
import com.kakao.talk.widget.ad.ChatRoomNestedScrollableHostForBizBoard;

/* JADX INFO: compiled from: ChatRoomListOpenChatAdChatBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U1 implements H5.a {
    public final FrameLayout a;
    public final BizBoardFrameLayout b;
    public final ChatRoomNestedScrollableHostForBizBoard c;
    public final TalkMediaAdView d;

    public U1(FrameLayout frameLayout, BizBoardFrameLayout bizBoardFrameLayout, ChatRoomNestedScrollableHostForBizBoard chatRoomNestedScrollableHostForBizBoard, TalkMediaAdView talkMediaAdView) {
        this.a = frameLayout;
        this.b = bizBoardFrameLayout;
        this.c = chatRoomNestedScrollableHostForBizBoard;
        this.d = talkMediaAdView;
    }

    public static U1 a(View view) {
        int i = 2131362947;
        BizBoardFrameLayout bizBoardFrameLayoutA = H5.b.a(view, 2131362947);
        if (bizBoardFrameLayoutA != null) {
            i = 2131366268;
            ChatRoomNestedScrollableHostForBizBoard chatRoomNestedScrollableHostForBizBoardA = H5.b.a(view, 2131366268);
            if (chatRoomNestedScrollableHostForBizBoardA != null) {
                i = 2131366939;
                TalkMediaAdView talkMediaAdViewA = H5.b.a(view, 2131366939);
                if (talkMediaAdViewA != null) {
                    return new U1((FrameLayout) view, bizBoardFrameLayoutA, chatRoomNestedScrollableHostForBizBoardA, talkMediaAdViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
