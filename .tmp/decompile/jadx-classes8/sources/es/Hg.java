package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: TchShortformItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Hg implements H5.a {
    public final MaterialCardView a;
    public final View b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final ImageView e;
    public final ImageView f;
    public final TextView g;
    public final TextView h;

    public Hg(MaterialCardView materialCardView, View view, ImageView imageView, ConstraintLayout constraintLayout, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2) {
        this.a = materialCardView;
        this.b = view;
        this.c = imageView;
        this.d = constraintLayout;
        this.e = imageView2;
        this.f = imageView3;
        this.g = textView;
        this.h = textView2;
    }

    public static Hg a(View view) {
        int i = 2131362320;
        View viewA = H5.b.a(view, 2131362320);
        if (viewA != null) {
            i = 2131364297;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364297);
            if (imageView != null) {
                i = 2131364487;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364487);
                if (constraintLayoutA != null) {
                    i = 2131364548;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131364548);
                    if (imageView2 != null) {
                        i = 2131364549;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131364549);
                        if (imageView3 != null) {
                            i = 2131367321;
                            TextView textView = (TextView) H5.b.a(view, 2131367321);
                            if (textView != null) {
                                i = 2131367333;
                                TextView textView2 = (TextView) H5.b.a(view, 2131367333);
                                if (textView2 != null) {
                                    return new Hg((MaterialCardView) view, viewA, imageView, constraintLayoutA, imageView2, imageView3, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Hg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561607, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.a;
    }
}
