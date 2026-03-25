package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: LayoutMediaPickerHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M8 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final AppCompatImageView d;
    public final TextView e;
    public final TextView f;
    public final ConstraintLayout g;
    public final Guideline h;
    public final ImageButton i;
    public final TextView j;
    public final LinearLayout k;

    public M8(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, AppCompatImageView appCompatImageView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2, Guideline guideline, ImageButton imageButton, TextView textView4, LinearLayout linearLayout2) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = textView;
        this.d = appCompatImageView;
        this.e = textView2;
        this.f = textView3;
        this.g = constraintLayout2;
        this.h = guideline;
        this.i = imageButton;
        this.j = textView4;
        this.k = linearLayout2;
    }

    public static M8 a(View view) {
        int i = 2131362506;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362506);
        if (linearLayout != null) {
            i = 2131362507;
            TextView textView = (TextView) H5.b.a(view, 2131362507);
            if (textView != null) {
                i = 2131362508;
                AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131362508);
                if (appCompatImageViewA != null) {
                    i = 2131362509;
                    TextView textView2 = (TextView) H5.b.a(view, 2131362509);
                    if (textView2 != null) {
                        i = 2131362546;
                        TextView textView3 = (TextView) H5.b.a(view, 2131362546);
                        if (textView3 != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = 2131364094;
                            Guideline guidelineA = H5.b.a(view, 2131364094);
                            if (guidelineA != null) {
                                i = 2131365437;
                                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131365437);
                                if (imageButton != null) {
                                    i = 2131366413;
                                    TextView textView4 = (TextView) H5.b.a(view, 2131366413);
                                    if (textView4 != null) {
                                        i = 2131366448;
                                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366448);
                                        if (linearLayout2 != null) {
                                            return new M8(constraintLayout, linearLayout, textView, appCompatImageViewA, textView2, textView3, constraintLayout, guidelineA, imageButton, textView4, linearLayout2);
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

    public static M8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560286, viewGroup, false);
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
