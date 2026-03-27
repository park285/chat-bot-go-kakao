package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.widget.NougatCompatTextureView;

/* JADX INFO: compiled from: CommonVideoLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F2 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final RecyclingImageView c;
    public final NougatCompatTextureView d;

    public F2(ConstraintLayout constraintLayout, ImageView imageView, RecyclingImageView recyclingImageView, NougatCompatTextureView nougatCompatTextureView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = recyclingImageView;
        this.d = nougatCompatTextureView;
    }

    public static F2 a(View view) {
        int i = 2131363243;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363243);
        if (imageView != null) {
            i = 2131365113;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131365113);
            if (recyclingImageViewA != null) {
                i = 2131367707;
                NougatCompatTextureView nougatCompatTextureViewA = H5.b.a(view, 2131367707);
                if (nougatCompatTextureViewA != null) {
                    return new F2((ConstraintLayout) view, imageView, recyclingImageViewA, nougatCompatTextureViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static F2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559286, viewGroup, false);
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
