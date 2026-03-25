package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.widget.SquareFrameLayout;

/* JADX INFO: compiled from: PostEditImageItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ud implements H5.a {
    public final SquareFrameLayout a;
    public final ImageView b;
    public final RecyclingImageView c;
    public final ConstraintLayout d;

    public Ud(SquareFrameLayout squareFrameLayout, ImageView imageView, RecyclingImageView recyclingImageView, ConstraintLayout constraintLayout) {
        this.a = squareFrameLayout;
        this.b = imageView;
        this.c = recyclingImageView;
        this.d = constraintLayout;
    }

    public static Ud a(View view) {
        int i = 2131364026;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364026);
        if (imageView != null) {
            i = 2131364230;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131364230);
            if (recyclingImageViewA != null) {
                i = 2131364267;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364267);
                if (constraintLayoutA != null) {
                    return new Ud((SquareFrameLayout) view, imageView, recyclingImageViewA, constraintLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ud c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560811, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SquareFrameLayout getRoot() {
        return this.a;
    }
}
