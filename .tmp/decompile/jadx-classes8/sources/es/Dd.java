package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.view.PlusChipView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PlusProductTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Dd implements H5.a {
    public final ConstraintLayout a;
    public final PlusChipView b;
    public final RoundedImageView c;
    public final TextView d;
    public final PlusChipView e;
    public final TextView f;

    public Dd(ConstraintLayout constraintLayout, PlusChipView plusChipView, RoundedImageView roundedImageView, TextView textView, PlusChipView plusChipView2, TextView textView2) {
        this.a = constraintLayout;
        this.b = plusChipView;
        this.c = roundedImageView;
        this.d = textView;
        this.e = plusChipView2;
        this.f = textView2;
    }

    public static Dd a(View view) {
        int i = 2131363117;
        PlusChipView plusChipViewA = H5.b.a(view, 2131363117);
        if (plusChipViewA != null) {
            i = 2131364230;
            RoundedImageView roundedImageViewA = H5.b.a(view, 2131364230);
            if (roundedImageViewA != null) {
                i = 2131367437;
                TextView textView = (TextView) H5.b.a(view, 2131367437);
                if (textView != null) {
                    i = 2131367451;
                    PlusChipView plusChipViewA2 = H5.b.a(view, 2131367451);
                    if (plusChipViewA2 != null) {
                        i = 2131367504;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367504);
                        if (textView2 != null) {
                            return new Dd((ConstraintLayout) view, plusChipViewA, roundedImageViewA, textView, plusChipViewA2, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Dd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560790, viewGroup, false);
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
