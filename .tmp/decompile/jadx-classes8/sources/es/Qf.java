package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: SocialVideoEditorFilterItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Qf implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final RoundedImageView e;
    public final FrameLayout f;

    public Qf(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, RoundedImageView roundedImageView, FrameLayout frameLayout) {
        this.a = linearLayout;
        this.b = textView;
        this.c = textView2;
        this.d = imageView;
        this.e = roundedImageView;
        this.f = frameLayout;
    }

    public static Qf a(View view) {
        int i = 2131363646;
        TextView textView = (TextView) H5.b.a(view, 2131363646);
        if (textView != null) {
            i = 2131363648;
            TextView textView2 = (TextView) H5.b.a(view, 2131363648);
            if (textView2 != null) {
                i = 2131366425;
                ImageView imageView = (ImageView) H5.b.a(view, 2131366425);
                if (imageView != null) {
                    i = 2131367124;
                    RoundedImageView roundedImageViewA = H5.b.a(view, 2131367124);
                    if (roundedImageViewA != null) {
                        i = 2131367129;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367129);
                        if (frameLayout != null) {
                            return new Qf((LinearLayout) view, textView, textView2, imageView, roundedImageViewA, frameLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Qf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561551, viewGroup, false);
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
