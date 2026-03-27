package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.m7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerContinuousReactionBoxBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2272m7 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final ImageView d;
    public final TextView e;

    public C2272m7(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, TextView textView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = imageView;
        this.d = imageView2;
        this.e = textView;
    }

    public static C2272m7 a(View view) {
        int i = 2131362995;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362995);
        if (constraintLayoutA != null) {
            i = 2131364353;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364353);
            if (imageView != null) {
                i = 2131366507;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131366507);
                if (imageView2 != null) {
                    i = 2131367544;
                    TextView textView = (TextView) H5.b.a(view, 2131367544);
                    if (textView != null) {
                        return new C2272m7((ConstraintLayout) view, constraintLayoutA, imageView, imageView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2272m7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560010, viewGroup, false);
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
