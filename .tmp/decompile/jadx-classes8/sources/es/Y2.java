package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: DialogExpiringMediaSaveAllResultBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y2 implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final MaterialCardView c;
    public final View d;
    public final FrameLayout e;
    public final ImageView f;
    public final LinearLayout g;
    public final CardView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;

    public Y2(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, MaterialCardView materialCardView, View view, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, CardView cardView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = materialCardView;
        this.d = view;
        this.e = frameLayout;
        this.f = imageView;
        this.g = linearLayout;
        this.h = cardView;
        this.i = textView;
        this.j = textView2;
        this.k = textView3;
        this.l = textView4;
        this.m = textView5;
    }

    public static Y2 a(View view) {
        int i = 2131362440;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362440);
        if (tdSquareButton != null) {
            i = 2131363118;
            MaterialCardView materialCardViewA = H5.b.a(view, 2131363118);
            if (materialCardViewA != null) {
                i = 2131363183;
                View viewA = H5.b.a(view, 2131363183);
                if (viewA != null) {
                    i = 2131363897;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363897);
                    if (frameLayout != null) {
                        i = 2131364571;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131364571);
                        if (imageView != null) {
                            i = 2131365094;
                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365094);
                            if (linearLayout != null) {
                                i = 2131366220;
                                CardView cardViewA = H5.b.a(view, 2131366220);
                                if (cardViewA != null) {
                                    i = 2131367350;
                                    TextView textView = (TextView) H5.b.a(view, 2131367350);
                                    if (textView != null) {
                                        i = 2131367354;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131367354);
                                        if (textView2 != null) {
                                            i = 2131367460;
                                            TextView textView3 = (TextView) H5.b.a(view, 2131367460);
                                            if (textView3 != null) {
                                                i = 2131367461;
                                                TextView textView4 = (TextView) H5.b.a(view, 2131367461);
                                                if (textView4 != null) {
                                                    i = 2131367504;
                                                    TextView textView5 = (TextView) H5.b.a(view, 2131367504);
                                                    if (textView5 != null) {
                                                        return new Y2((ConstraintLayout) view, tdSquareButton, materialCardViewA, viewA, frameLayout, imageView, linearLayout, cardViewA, textView, textView2, textView3, textView4, textView5);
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

    public static Y2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559359, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
