package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.view.PlusChipView;

/* JADX INFO: compiled from: PlusChatTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Eb implements H5.a {
    public final ConstraintLayout a;
    public final PlusChipView b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    public Eb(ConstraintLayout constraintLayout, PlusChipView plusChipView, ImageView imageView, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = plusChipView;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
    }

    public static Eb a(View view) {
        int i = 2131362798;
        PlusChipView plusChipViewA = H5.b.a(view, 2131362798);
        if (plusChipViewA != null) {
            i = 2131364279;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364279);
            if (imageView != null) {
                i = 2131367364;
                TextView textView = (TextView) H5.b.a(view, 2131367364);
                if (textView != null) {
                    i = 2131367504;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367504);
                    if (textView2 != null) {
                        return new Eb((ConstraintLayout) view, plusChipViewA, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Eb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560646, viewGroup, false);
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
