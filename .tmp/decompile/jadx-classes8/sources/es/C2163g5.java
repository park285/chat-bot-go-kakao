package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.adfit.ads.feed.TalkFriendFeedAdCollectionAdView;
import com.kakao.adfit.ads.feed.TalkFriendFeedAdLayout;
import com.kakao.adfit.ads.feed.TalkFriendFeedMediaAdLayout;
import com.kakao.talk.friendv2.widget.MaxWidthLinearLayout;

/* JADX INFO: renamed from: es.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipFeedAdViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2163g5 implements H5.a {
    public final TalkFriendFeedAdLayout a;
    public final TextView b;
    public final MaxWidthLinearLayout c;
    public final TalkFriendFeedAdCollectionAdView d;
    public final TextView e;
    public final TalkFriendFeedAdLayout f;
    public final TalkFriendFeedMediaAdLayout g;
    public final C5 h;
    public final D5 i;
    public final I5 j;

    public C2163g5(TalkFriendFeedAdLayout talkFriendFeedAdLayout, TextView textView, MaxWidthLinearLayout maxWidthLinearLayout, TalkFriendFeedAdCollectionAdView talkFriendFeedAdCollectionAdView, TextView textView2, TalkFriendFeedAdLayout talkFriendFeedAdLayout2, TalkFriendFeedMediaAdLayout talkFriendFeedMediaAdLayout, C5 c5, D5 d5, I5 i5) {
        this.a = talkFriendFeedAdLayout;
        this.b = textView;
        this.c = maxWidthLinearLayout;
        this.d = talkFriendFeedAdCollectionAdView;
        this.e = textView2;
        this.f = talkFriendFeedAdLayout2;
        this.g = talkFriendFeedMediaAdLayout;
        this.h = c5;
        this.i = d5;
        this.j = i5;
    }

    public static C2163g5 a(View view) {
        int i = 2131361969;
        TextView textView = (TextView) H5.b.a(view, 2131361969);
        if (textView != null) {
            i = 2131362261;
            MaxWidthLinearLayout maxWidthLinearLayoutA = H5.b.a(view, 2131362261);
            if (maxWidthLinearLayoutA != null) {
                i = 2131362879;
                TalkFriendFeedAdCollectionAdView talkFriendFeedAdCollectionAdViewA = H5.b.a(view, 2131362879);
                if (talkFriendFeedAdCollectionAdViewA != null) {
                    i = 2131363190;
                    TextView textView2 = (TextView) H5.b.a(view, 2131363190);
                    if (textView2 != null) {
                        TalkFriendFeedAdLayout talkFriendFeedAdLayout = (TalkFriendFeedAdLayout) view;
                        i = 2131363623;
                        TalkFriendFeedMediaAdLayout talkFriendFeedMediaAdLayoutA = H5.b.a(view, 2131363623);
                        if (talkFriendFeedMediaAdLayoutA != null) {
                            i = 2131363941;
                            View viewA = H5.b.a(view, 2131363941);
                            if (viewA != null) {
                                C5 c5A = C5.a(viewA);
                                i = 2131364112;
                                View viewA2 = H5.b.a(view, 2131364112);
                                if (viewA2 != null) {
                                    D5 d5A = D5.a(viewA2);
                                    i = 2131365017;
                                    View viewA3 = H5.b.a(view, 2131365017);
                                    if (viewA3 != null) {
                                        return new C2163g5(talkFriendFeedAdLayout, textView, maxWidthLinearLayoutA, talkFriendFeedAdCollectionAdViewA, textView2, talkFriendFeedAdLayout, talkFriendFeedMediaAdLayoutA, c5A, d5A, I5.a(viewA3));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2163g5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559535, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TalkFriendFeedAdLayout getRoot() {
        return this.a;
    }
}
