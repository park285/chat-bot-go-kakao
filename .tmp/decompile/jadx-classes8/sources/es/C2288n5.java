package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.kakao.talk.friendv2.widget.FriendTabVideoView;

/* JADX INFO: renamed from: es.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipPostVideoViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2288n5 implements H5.a {
    public final FrameLayout a;
    public final LinearLayout b;
    public final ViewStub c;
    public final C5 d;
    public final D5 e;
    public final I5 f;
    public final E5 g;
    public final H5 h;
    public final G5 i;
    public final FrameLayout j;
    public final FriendTabVideoView k;

    public C2288n5(FrameLayout frameLayout, LinearLayout linearLayout, ViewStub viewStub, C5 c5, D5 d5, I5 i5, E5 e5, H5 h5, G5 g5, FrameLayout frameLayout2, FriendTabVideoView friendTabVideoView) {
        this.a = frameLayout;
        this.b = linearLayout;
        this.c = viewStub;
        this.d = c5;
        this.e = d5;
        this.f = i5;
        this.g = e5;
        this.h = h5;
        this.i = g5;
        this.j = frameLayout2;
        this.k = friendTabVideoView;
    }

    public static C2288n5 a(View view) {
        int i = 2131362261;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362261);
        if (linearLayout != null) {
            i = 2131363143;
            ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363143);
            if (viewStub != null) {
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
                            I5 i5A = I5.a(viewA3);
                            i = 2131365793;
                            View viewA4 = H5.b.a(view, 2131365793);
                            if (viewA4 != null) {
                                E5 e5A = E5.a(viewA4);
                                i = 2131366903;
                                View viewA5 = H5.b.a(view, 2131366903);
                                if (viewA5 != null) {
                                    H5 h5A = H5.a(viewA5);
                                    i = 2131367017;
                                    View viewA6 = H5.b.a(view, 2131367017);
                                    if (viewA6 != null) {
                                        G5 g5A = G5.a(viewA6);
                                        i = 2131367697;
                                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367697);
                                        if (frameLayout != null) {
                                            i = 2131367710;
                                            FriendTabVideoView friendTabVideoViewA = H5.b.a(view, 2131367710);
                                            if (friendTabVideoViewA != null) {
                                                return new C2288n5((FrameLayout) view, linearLayout, viewStub, c5A, d5A, i5A, e5A, h5A, g5A, frameLayout, friendTabVideoViewA);
                                            }
                                        }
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

    public static C2288n5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559542, viewGroup, false);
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
