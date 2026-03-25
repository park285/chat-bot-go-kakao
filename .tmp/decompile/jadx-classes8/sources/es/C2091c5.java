package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.adfit.ads.talk.TalkMediaAdView;
import com.kakao.talk.friendv2.widget.FriendTabNestedBizboardScrollableHost;
import com.kakao.talk.widget.ad.BizBoardFrameLayout;

/* JADX INFO: renamed from: es.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipBizBoardAdViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2091c5 implements H5.a {
    public final FriendTabNestedBizboardScrollableHost a;
    public final FriendTabNestedBizboardScrollableHost b;
    public final BizBoardFrameLayout c;
    public final TalkMediaAdView d;

    public C2091c5(FriendTabNestedBizboardScrollableHost friendTabNestedBizboardScrollableHost, FriendTabNestedBizboardScrollableHost friendTabNestedBizboardScrollableHost2, BizBoardFrameLayout bizBoardFrameLayout, TalkMediaAdView talkMediaAdView) {
        this.a = friendTabNestedBizboardScrollableHost;
        this.b = friendTabNestedBizboardScrollableHost2;
        this.c = bizBoardFrameLayout;
        this.d = talkMediaAdView;
    }

    public static C2091c5 a(View view) {
        FriendTabNestedBizboardScrollableHost friendTabNestedBizboardScrollableHost = (FriendTabNestedBizboardScrollableHost) view;
        int i = 2131362947;
        BizBoardFrameLayout bizBoardFrameLayoutA = H5.b.a(view, 2131362947);
        if (bizBoardFrameLayoutA != null) {
            i = 2131366939;
            TalkMediaAdView talkMediaAdViewA = H5.b.a(view, 2131366939);
            if (talkMediaAdViewA != null) {
                return new C2091c5(friendTabNestedBizboardScrollableHost, friendTabNestedBizboardScrollableHost, bizBoardFrameLayoutA, talkMediaAdViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2091c5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559531, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FriendTabNestedBizboardScrollableHost getRoot() {
        return this.a;
    }
}
