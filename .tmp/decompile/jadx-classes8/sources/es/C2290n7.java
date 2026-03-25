package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.n7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerContinuousReactionHorizontalBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2290n7 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final TextView e;

    public C2290n7(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ConstraintLayout constraintLayout3, TextView textView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = imageView;
        this.d = constraintLayout3;
        this.e = textView;
    }

    public static C2290n7 a(View view) {
        int i = 2131364262;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364262);
        if (constraintLayoutA != null) {
            i = 2131364353;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364353);
            if (imageView != null) {
                i = 2131367016;
                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131367016);
                if (constraintLayoutA2 != null) {
                    i = 2131367544;
                    TextView textView = (TextView) H5.b.a(view, 2131367544);
                    if (textView != null) {
                        return new C2290n7((ConstraintLayout) view, constraintLayoutA, imageView, constraintLayoutA2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2290n7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560011, viewGroup, false);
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
