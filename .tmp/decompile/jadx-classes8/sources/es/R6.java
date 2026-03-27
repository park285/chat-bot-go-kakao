package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.imagekiller.RecyclingImageView;

/* JADX INFO: compiled from: ItemBackgroundSelectorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R6 implements H5.a {
    public final RelativeLayout a;
    public final TdCheckBox b;
    public final RecyclingImageView c;
    public final ImageView d;

    public R6(RelativeLayout relativeLayout, TdCheckBox tdCheckBox, RecyclingImageView recyclingImageView, ImageView imageView) {
        this.a = relativeLayout;
        this.b = tdCheckBox;
        this.c = recyclingImageView;
        this.d = imageView;
    }

    public static R6 a(View view) {
        int i = 2131362814;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362814);
        if (tdCheckBox != null) {
            i = 2131364230;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131364230);
            if (recyclingImageViewA != null) {
                i = 2131364375;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364375);
                if (imageView != null) {
                    return new R6((RelativeLayout) view, tdCheckBox, recyclingImageViewA, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static R6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static R6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559946, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
