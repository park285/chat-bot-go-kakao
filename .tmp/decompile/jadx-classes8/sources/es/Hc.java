package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kakao.talk.plusfriend.view.LinkView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PlusFriendPostListItemLinkBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Hc implements H5.a {
    public final LinkView a;
    public final View b;
    public final FrameLayout c;
    public final View d;
    public final TextView e;
    public final RoundedImageView f;
    public final TextView g;
    public final TextView h;

    public Hc(LinkView linkView, View view, FrameLayout frameLayout, View view2, TextView textView, RoundedImageView roundedImageView, TextView textView2, TextView textView3) {
        this.a = linkView;
        this.b = view;
        this.c = frameLayout;
        this.d = view2;
        this.e = textView;
        this.f = roundedImageView;
        this.g = textView2;
        this.h = textView3;
    }

    public static Hc a(View view) {
        int i = 2131362282;
        View viewA = H5.b.a(view, 2131362282);
        if (viewA != null) {
            i = 2131363200;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363200);
            if (frameLayout != null) {
                i = 2131363264;
                View viewA2 = H5.b.a(view, 2131363264);
                if (viewA2 != null) {
                    i = 2131365035;
                    TextView textView = (TextView) H5.b.a(view, 2131365035);
                    if (textView != null) {
                        i = 2131365045;
                        RoundedImageView roundedImageViewA = H5.b.a(view, 2131365045);
                        if (roundedImageViewA != null) {
                            i = 2131365064;
                            TextView textView2 = (TextView) H5.b.a(view, 2131365064);
                            if (textView2 != null) {
                                i = 2131365067;
                                TextView textView3 = (TextView) H5.b.a(view, 2131365067);
                                if (textView3 != null) {
                                    return new Hc((LinkView) view, viewA, frameLayout, viewA2, textView, roundedImageViewA, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinkView getRoot() {
        return this.a;
    }
}
