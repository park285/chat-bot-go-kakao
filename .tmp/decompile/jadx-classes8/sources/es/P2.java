package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.imagekiller.RecyclingImageView;

/* JADX INFO: compiled from: CustomProfileFontListItemViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P2 implements H5.a {
    public final FrameLayout a;
    public final TextView b;
    public final ImageView c;
    public final TdCircleProgressIndicator d;
    public final TdRadioButton e;
    public final RecyclingImageView f;

    public P2(FrameLayout frameLayout, TextView textView, ImageView imageView, TdCircleProgressIndicator tdCircleProgressIndicator, TdRadioButton tdRadioButton, RecyclingImageView recyclingImageView) {
        this.a = frameLayout;
        this.b = textView;
        this.c = imageView;
        this.d = tdCircleProgressIndicator;
        this.e = tdRadioButton;
        this.f = recyclingImageView;
    }

    public static P2 a(View view) {
        int i = 2131363164;
        TextView textView = (TextView) H5.b.a(view, 2131363164);
        if (textView != null) {
            i = 2131363304;
            ImageView imageView = (ImageView) H5.b.a(view, 2131363304);
            if (imageView != null) {
                i = 2131363306;
                TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131363306);
                if (tdCircleProgressIndicator != null) {
                    i = 2131366434;
                    TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131366434);
                    if (tdRadioButton != null) {
                        i = 2131367124;
                        RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131367124);
                        if (recyclingImageViewA != null) {
                            return new P2((FrameLayout) view, textView, imageView, tdCircleProgressIndicator, tdRadioButton, recyclingImageViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static P2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559319, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
