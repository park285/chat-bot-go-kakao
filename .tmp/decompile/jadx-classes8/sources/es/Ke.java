package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: ProfileFeedMusicItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ke implements H5.a {
    public final ConstraintLayout a;
    public final RoundedImageView b;
    public final ImageView c;

    public Ke(ConstraintLayout constraintLayout, RoundedImageView roundedImageView, ImageView imageView) {
        this.a = constraintLayout;
        this.b = roundedImageView;
        this.c = imageView;
    }

    public static Ke a(View view) {
        int i = 2131362029;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131362029);
        if (roundedImageViewA != null) {
            i = 2131362257;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362257);
            if (imageView != null) {
                return new Ke((ConstraintLayout) view, roundedImageViewA, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ke c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560875, viewGroup, false);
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
