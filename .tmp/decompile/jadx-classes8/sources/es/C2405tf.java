package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.tf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactionInfoViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2405tf implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final ImageView c;
    public final ConstraintLayout d;

    public C2405tf(ConstraintLayout constraintLayout, ThemeTextView themeTextView, ImageView imageView, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = imageView;
        this.d = constraintLayout2;
    }

    public static C2405tf a(View view) {
        int i = 2131366128;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131366128);
        if (themeTextViewA != null) {
            i = 2131366129;
            ImageView imageView = (ImageView) H5.b.a(view, 2131366129);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new C2405tf(constraintLayout, themeTextViewA, imageView, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2405tf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561012, viewGroup, false);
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
