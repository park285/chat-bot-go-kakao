package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: SelectedThumbnailForMultiselectionLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ff implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final MaterialCardView c;

    public Ff(FrameLayout frameLayout, ImageView imageView, MaterialCardView materialCardView) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = materialCardView;
    }

    public static Ff a(View view) {
        int i = 2131367124;
        ImageView imageView = (ImageView) H5.b.a(view, 2131367124);
        if (imageView != null) {
            i = 2131367132;
            MaterialCardView materialCardViewA = H5.b.a(view, 2131367132);
            if (materialCardViewA != null) {
                return new Ff((FrameLayout) view, imageView, materialCardViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
