package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.hc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCouponWinBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2188hc implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final Button c;
    public final Button d;
    public final C2152fc e;
    public final ImageView f;
    public final ImageView g;
    public final LinearLayout h;
    public final LinearLayout i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;

    public C2188hc(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Button button2, C2152fc c2152fc, ImageView imageView, ImageView imageView2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = button;
        this.d = button2;
        this.e = c2152fc;
        this.f = imageView;
        this.g = imageView2;
        this.h = linearLayout3;
        this.i = linearLayout4;
        this.j = textView;
        this.k = textView2;
        this.l = textView3;
        this.m = textView4;
    }

    public static C2188hc a(View view) {
        int i = 2131362396;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362396);
        if (linearLayout != null) {
            i = 2131362492;
            Button button = (Button) H5.b.a(view, 2131362492);
            if (button != null) {
                i = 2131362493;
                Button button2 = (Button) H5.b.a(view, 2131362493);
                if (button2 != null) {
                    i = 2131363039;
                    View viewA = H5.b.a(view, 2131363039);
                    if (viewA != null) {
                        C2152fc c2152fcA = C2152fc.a(viewA);
                        i = 2131364266;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131364266);
                        if (imageView != null) {
                            i = 2131364331;
                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364331);
                            if (imageView2 != null) {
                                i = 2131364896;
                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364896);
                                if (linearLayout2 != null) {
                                    i = 2131364897;
                                    LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131364897);
                                    if (linearLayout3 != null) {
                                        i = 2131367533;
                                        TextView textView = (TextView) H5.b.a(view, 2131367533);
                                        if (textView != null) {
                                            i = 2131367543;
                                            TextView textView2 = (TextView) H5.b.a(view, 2131367543);
                                            if (textView2 != null) {
                                                i = 2131367586;
                                                TextView textView3 = (TextView) H5.b.a(view, 2131367586);
                                                if (textView3 != null) {
                                                    i = 2131367597;
                                                    TextView textView4 = (TextView) H5.b.a(view, 2131367597);
                                                    if (textView4 != null) {
                                                        return new C2188hc((LinearLayout) view, linearLayout, button, button2, c2152fcA, imageView, imageView2, linearLayout2, linearLayout3, textView, textView2, textView3, textView4);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2188hc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560688, viewGroup, false);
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
