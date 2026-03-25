package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: renamed from: es.ca, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabGlobalRecommendAppItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2096ca implements H5.a {
    public final LinearLayout a;
    public final ShapeableImageView b;
    public final FrameLayout c;
    public final TextView d;
    public final ImageView e;

    public C2096ca(LinearLayout linearLayout, ShapeableImageView shapeableImageView, FrameLayout frameLayout, TextView textView, ImageView imageView) {
        this.a = linearLayout;
        this.b = shapeableImageView;
        this.c = frameLayout;
        this.d = textView;
        this.e = imageView;
    }

    public static C2096ca a(View view) {
        int i = 2131362083;
        ShapeableImageView shapeableImageViewA = H5.b.a(view, 2131362083);
        if (shapeableImageViewA != null) {
            i = 2131362084;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362084);
            if (frameLayout != null) {
                i = 2131365411;
                TextView textView = (TextView) H5.b.a(view, 2131365411);
                if (textView != null) {
                    i = 2131365451;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131365451);
                    if (imageView != null) {
                        return new C2096ca((LinearLayout) view, shapeableImageViewA, frameLayout, textView, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2096ca c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560447, viewGroup, false);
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
