package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PlusYoutubeTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Od implements H5.a {
    public final ConstraintLayout a;
    public final RoundedImageView b;
    public final ImageView c;
    public final TchTextModuleView d;

    public Od(ConstraintLayout constraintLayout, RoundedImageView roundedImageView, ImageView imageView, TchTextModuleView tchTextModuleView) {
        this.a = constraintLayout;
        this.b = roundedImageView;
        this.c = imageView;
        this.d = tchTextModuleView;
    }

    public static Od a(View view) {
        int i = 2131364571;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131364571);
        if (roundedImageViewA != null) {
            i = 2131364580;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364580);
            if (imageView != null) {
                i = 2131367504;
                TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367504);
                if (tchTextModuleViewA != null) {
                    return new Od((ConstraintLayout) view, roundedImageViewA, imageView, tchTextModuleViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Od c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560802, viewGroup, false);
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
