package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.kakao.talk.imagekiller.RecyclingImageView;

/* JADX INFO: compiled from: ImagePluginUploadProgressItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L6 implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final RecyclingImageView c;
    public final ProgressBar d;
    public final TextView e;

    public L6(LinearLayout linearLayout, ImageView imageView, RecyclingImageView recyclingImageView, ProgressBar progressBar, TextView textView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = recyclingImageView;
        this.d = progressBar;
        this.e = textView;
    }

    public static L6 a(View view) {
        int i = 2131362570;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362570);
        if (imageView != null) {
            i = 2131364182;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131364182);
            if (recyclingImageViewA != null) {
                i = 2131367636;
                ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131367636);
                if (progressBar != null) {
                    i = 2131367638;
                    TextView textView = (TextView) H5.b.a(view, 2131367638);
                    if (textView != null) {
                        return new L6((LinearLayout) view, imageView, recyclingImageViewA, progressBar, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
