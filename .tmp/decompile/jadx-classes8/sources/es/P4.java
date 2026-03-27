package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: FragmentShakeTutorialBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P4 implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final LinearLayout c;
    public final ImageView d;
    public final TextView e;

    public P4(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = linearLayout;
        this.d = imageView;
        this.e = textView;
    }

    public static P4 a(View view) {
        int i = 2131362293;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362293);
        if (tdSquareButton != null) {
            i = 2131365032;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365032);
            if (linearLayout != null) {
                i = 2131367283;
                ImageView imageView = (ImageView) H5.b.a(view, 2131367283);
                if (imageView != null) {
                    i = 2131367284;
                    TextView textView = (TextView) H5.b.a(view, 2131367284);
                    if (textView != null) {
                        return new P4((ConstraintLayout) view, tdSquareButton, linearLayout, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static P4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static P4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559513, viewGroup, false);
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
