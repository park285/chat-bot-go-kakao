package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: compiled from: TchTagViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Kg implements H5.a {
    public final RoundedFrameLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final TextView d;
    public final TextView e;

    public Kg(RoundedFrameLayout roundedFrameLayout, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.a = roundedFrameLayout;
        this.b = imageView;
        this.c = constraintLayout;
        this.d = textView;
        this.e = textView2;
    }

    public static Kg a(View view) {
        int i = 2131364182;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
        if (imageView != null) {
            i = 2131364836;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364836);
            if (constraintLayoutA != null) {
                i = 2131366830;
                TextView textView = (TextView) H5.b.a(view, 2131366830);
                if (textView != null) {
                    i = 2131366972;
                    TextView textView2 = (TextView) H5.b.a(view, 2131366972);
                    if (textView2 != null) {
                        return new Kg((RoundedFrameLayout) view, imageView, constraintLayoutA, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Kg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561610, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedFrameLayout getRoot() {
        return this.a;
    }
}
