package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.kakao.talk.plusfriend.view.AspectRatioRecyclingImageView;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: compiled from: ChatRoomItemElementPlusLeverageCatalogItemCommerce01Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F1 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final LinearLayout d;
    public final FlexboxLayout e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final AspectRatioRecyclingImageView i;
    public final RoundedFrameLayout j;
    public final TextView k;

    public F1(LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, FlexboxLayout flexboxLayout, TextView textView3, TextView textView4, TextView textView5, AspectRatioRecyclingImageView aspectRatioRecyclingImageView, RoundedFrameLayout roundedFrameLayout, TextView textView6) {
        this.a = linearLayout;
        this.b = textView;
        this.c = textView2;
        this.d = linearLayout2;
        this.e = flexboxLayout;
        this.f = textView3;
        this.g = textView4;
        this.h = textView5;
        this.i = aspectRatioRecyclingImageView;
        this.j = roundedFrameLayout;
        this.k = textView6;
    }

    public static F1 a(View view) {
        int i = 2131363190;
        TextView textView = (TextView) H5.b.a(view, 2131363190);
        if (textView != null) {
            i = 2131363253;
            TextView textView2 = (TextView) H5.b.a(view, 2131363253);
            if (textView2 != null) {
                i = 2131363254;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363254);
                if (linearLayout != null) {
                    i = 2131363255;
                    FlexboxLayout flexboxLayoutA = H5.b.a(view, 2131363255);
                    if (flexboxLayoutA != null) {
                        i = 2131363256;
                        TextView textView3 = (TextView) H5.b.a(view, 2131363256);
                        if (textView3 != null) {
                            i = 2131363258;
                            TextView textView4 = (TextView) H5.b.a(view, 2131363258);
                            if (textView4 != null) {
                                i = 2131366173;
                                TextView textView5 = (TextView) H5.b.a(view, 2131366173);
                                if (textView5 != null) {
                                    i = 2131367124;
                                    AspectRatioRecyclingImageView aspectRatioRecyclingImageViewA = H5.b.a(view, 2131367124);
                                    if (aspectRatioRecyclingImageViewA != null) {
                                        i = 2131367139;
                                        RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131367139);
                                        if (roundedFrameLayoutA != null) {
                                            i = 2131367154;
                                            TextView textView6 = (TextView) H5.b.a(view, 2131367154);
                                            if (textView6 != null) {
                                                return new F1((LinearLayout) view, textView, textView2, linearLayout, flexboxLayoutA, textView3, textView4, textView5, aspectRatioRecyclingImageViewA, roundedFrameLayoutA, textView6);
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

    public static F1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558918, viewGroup, false);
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
