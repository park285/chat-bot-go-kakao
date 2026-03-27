package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.friendv2.widget.FriendTabMultiSegmentIndicator;
import com.kakao.talk.friendv2.widget.FriendTabVideoView;
import com.kakao.talk.friendv2.widget.MaxWidthLinearLayout;

/* JADX INFO: renamed from: es.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipPungViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2306o5 implements H5.a {
    public final FrameLayout a;
    public final MaxWidthLinearLayout b;
    public final FrameLayout c;
    public final D5 d;
    public final FriendTabMultiSegmentIndicator e;
    public final FrameLayout f;
    public final FriendTabVideoView g;

    public C2306o5(FrameLayout frameLayout, MaxWidthLinearLayout maxWidthLinearLayout, FrameLayout frameLayout2, D5 d5, FriendTabMultiSegmentIndicator friendTabMultiSegmentIndicator, FrameLayout frameLayout3, FriendTabVideoView friendTabVideoView) {
        this.a = frameLayout;
        this.b = maxWidthLinearLayout;
        this.c = frameLayout2;
        this.d = d5;
        this.e = friendTabMultiSegmentIndicator;
        this.f = frameLayout3;
        this.g = friendTabVideoView;
    }

    public static C2306o5 a(View view) {
        int i = 2131362261;
        MaxWidthLinearLayout maxWidthLinearLayoutA = H5.b.a(view, 2131362261);
        if (maxWidthLinearLayoutA != null) {
            i = 2131363241;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363241);
            if (frameLayout != null) {
                i = 2131364112;
                View viewA = H5.b.a(view, 2131364112);
                if (viewA != null) {
                    D5 d5A = D5.a(viewA);
                    i = 2131365388;
                    FriendTabMultiSegmentIndicator friendTabMultiSegmentIndicatorA = H5.b.a(view, 2131365388);
                    if (friendTabMultiSegmentIndicatorA != null) {
                        i = 2131367697;
                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131367697);
                        if (frameLayout2 != null) {
                            i = 2131367710;
                            FriendTabVideoView friendTabVideoViewA = H5.b.a(view, 2131367710);
                            if (friendTabVideoViewA != null) {
                                return new C2306o5((FrameLayout) view, maxWidthLinearLayoutA, frameLayout, d5A, friendTabMultiSegmentIndicatorA, frameLayout2, friendTabVideoViewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2306o5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559543, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
