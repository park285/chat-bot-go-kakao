package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.plusfriend.view.PlusServiceNoticeWebLayout;

/* JADX INFO: compiled from: PlusServiceNoticeDialogLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Hd implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final View c;
    public final PlusServiceNoticeWebLayout d;
    public final TopShadow e;
    public final TextView f;

    public Hd(LinearLayout linearLayout, LinearLayout linearLayout2, View view, PlusServiceNoticeWebLayout plusServiceNoticeWebLayout, TopShadow topShadow, TextView textView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = view;
        this.d = plusServiceNoticeWebLayout;
        this.e = topShadow;
        this.f = textView;
    }

    public static Hd a(View view) {
        int i = 2131363008;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363008);
        if (linearLayout != null) {
            i = 2131364102;
            View viewA = H5.b.a(view, 2131364102);
            if (viewA != null) {
                i = 2131364796;
                PlusServiceNoticeWebLayout plusServiceNoticeWebLayoutA = H5.b.a(view, 2131364796);
                if (plusServiceNoticeWebLayoutA != null) {
                    i = 2131366507;
                    TopShadow topShadow = (TopShadow) H5.b.a(view, 2131366507);
                    if (topShadow != null) {
                        i = 2131367170;
                        TextView textView = (TextView) H5.b.a(view, 2131367170);
                        if (textView != null) {
                            return new Hd((LinearLayout) view, linearLayout, viewA, plusServiceNoticeWebLayoutA, topShadow, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Hd c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Hd d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560795, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
