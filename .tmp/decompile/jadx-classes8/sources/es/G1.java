package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.kakao.talk.plusfriend.view.AspectRatioRecyclingImageView;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: compiled from: ChatRoomItemElementPlusLeverageCatalogItemCommerce02Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G1 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final FlexboxLayout c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final FlexboxLayout h;
    public final AspectRatioRecyclingImageView i;
    public final RoundedFrameLayout j;
    public final TextView k;

    public G1(LinearLayout linearLayout, TextView textView, FlexboxLayout flexboxLayout, TextView textView2, TextView textView3, TextView textView4, TextView textView5, FlexboxLayout flexboxLayout2, AspectRatioRecyclingImageView aspectRatioRecyclingImageView, RoundedFrameLayout roundedFrameLayout, TextView textView6) {
        this.a = linearLayout;
        this.b = textView;
        this.c = flexboxLayout;
        this.d = textView2;
        this.e = textView3;
        this.f = textView4;
        this.g = textView5;
        this.h = flexboxLayout2;
        this.i = aspectRatioRecyclingImageView;
        this.j = roundedFrameLayout;
        this.k = textView6;
    }

    public static G1 a(View view) {
        int i = 2131363190;
        TextView textView = (TextView) H5.b.a(view, 2131363190);
        if (textView != null) {
            i = 2131363255;
            FlexboxLayout flexboxLayoutA = H5.b.a(view, 2131363255);
            if (flexboxLayoutA != null) {
                i = 2131363256;
                TextView textView2 = (TextView) H5.b.a(view, 2131363256);
                if (textView2 != null) {
                    i = 2131363257;
                    TextView textView3 = (TextView) H5.b.a(view, 2131363257);
                    if (textView3 != null) {
                        i = 2131366679;
                        TextView textView4 = (TextView) H5.b.a(view, 2131366679);
                        if (textView4 != null) {
                            i = 2131366680;
                            TextView textView5 = (TextView) H5.b.a(view, 2131366680);
                            if (textView5 != null) {
                                i = 2131366681;
                                FlexboxLayout flexboxLayoutA2 = H5.b.a(view, 2131366681);
                                if (flexboxLayoutA2 != null) {
                                    i = 2131367124;
                                    AspectRatioRecyclingImageView aspectRatioRecyclingImageViewA = H5.b.a(view, 2131367124);
                                    if (aspectRatioRecyclingImageViewA != null) {
                                        i = 2131367139;
                                        RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131367139);
                                        if (roundedFrameLayoutA != null) {
                                            i = 2131367154;
                                            TextView textView6 = (TextView) H5.b.a(view, 2131367154);
                                            if (textView6 != null) {
                                                return new G1((LinearLayout) view, textView, flexboxLayoutA, textView2, textView3, textView4, textView5, flexboxLayoutA2, aspectRatioRecyclingImageViewA, roundedFrameLayoutA, textView6);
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

    public static G1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558919, viewGroup, false);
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
