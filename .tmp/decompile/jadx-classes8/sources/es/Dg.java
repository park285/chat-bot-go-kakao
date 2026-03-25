package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: compiled from: TchSearchTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Dg implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;
    public final ShapeableImageView d;

    public Dg(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, ShapeableImageView shapeableImageView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
        this.d = shapeableImageView;
    }

    public static Dg a(View view) {
        int i = 2131364558;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364558);
        if (imageView != null) {
            i = 2131366387;
            TextView textView = (TextView) H5.b.a(view, 2131366387);
            if (textView != null) {
                i = 2131366515;
                ShapeableImageView shapeableImageViewA = H5.b.a(view, 2131366515);
                if (shapeableImageViewA != null) {
                    return new Dg((ConstraintLayout) view, imageView, textView, shapeableImageViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Dg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561603, viewGroup, false);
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
