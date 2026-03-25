package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.cc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCouponAddFriendBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2098cc implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final C2152fc c;
    public final ImageView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView g;

    public C2098cc(LinearLayout linearLayout, LinearLayout linearLayout2, C2152fc c2152fc, ImageView imageView, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = c2152fc;
        this.d = imageView;
        this.e = linearLayout3;
        this.f = textView;
        this.g = textView2;
    }

    public static C2098cc a(View view) {
        int i = 2131362367;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362367);
        if (linearLayout != null) {
            i = 2131363039;
            View viewA = H5.b.a(view, 2131363039);
            if (viewA != null) {
                C2152fc c2152fcA = C2152fc.a(viewA);
                i = 2131364266;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364266);
                if (imageView != null) {
                    i = 2131364852;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364852);
                    if (linearLayout2 != null) {
                        i = 2131367527;
                        TextView textView = (TextView) H5.b.a(view, 2131367527);
                        if (textView != null) {
                            i = 2131367543;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367543);
                            if (textView2 != null) {
                                return new C2098cc((LinearLayout) view, linearLayout, c2152fcA, imageView, linearLayout2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2098cc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560681, viewGroup, false);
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
