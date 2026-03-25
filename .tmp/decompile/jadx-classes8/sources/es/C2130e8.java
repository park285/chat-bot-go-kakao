package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: renamed from: es.e8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemViewChatToolMediaImageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2130e8 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ShapeableImageView f;
    public final ConstraintLayout g;
    public final TextView h;
    public final View i;
    public final ShapeableImageView j;

    public C2130e8(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ShapeableImageView shapeableImageView, ConstraintLayout constraintLayout2, TextView textView, View view, ShapeableImageView shapeableImageView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = imageView4;
        this.f = shapeableImageView;
        this.g = constraintLayout2;
        this.h = textView;
        this.i = view;
        this.j = shapeableImageView2;
    }

    public static C2130e8 a(View view) {
        int i = 2131364520;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364520);
        if (imageView != null) {
            i = 2131364530;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364530);
            if (imageView2 != null) {
                i = 2131364534;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131364534);
                if (imageView3 != null) {
                    i = 2131364562;
                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131364562);
                    if (imageView4 != null) {
                        i = 2131364571;
                        ShapeableImageView shapeableImageViewA = H5.b.a(view, 2131364571);
                        if (shapeableImageViewA != null) {
                            i = 2131364920;
                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364920);
                            if (constraintLayoutA != null) {
                                i = 2131367464;
                                TextView textView = (TextView) H5.b.a(view, 2131367464);
                                if (textView != null) {
                                    i = 2131367662;
                                    View viewA = H5.b.a(view, 2131367662);
                                    if (viewA != null) {
                                        i = 2131367663;
                                        ShapeableImageView shapeableImageViewA2 = H5.b.a(view, 2131367663);
                                        if (shapeableImageViewA2 != null) {
                                            return new C2130e8((ConstraintLayout) view, imageView, imageView2, imageView3, imageView4, shapeableImageViewA, constraintLayoutA, textView, viewA, shapeableImageViewA2);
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

    public static C2130e8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560083, viewGroup, false);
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
