package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.rf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactionAddViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2369rf implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ThemeTextView c;
    public final ImageView d;

    public C2369rf(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ThemeTextView themeTextView, ImageView imageView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = themeTextView;
        this.d = imageView;
    }

    public static C2369rf a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131366128;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131366128);
        if (themeTextViewA != null) {
            i = 2131366129;
            ImageView imageView = (ImageView) H5.b.a(view, 2131366129);
            if (imageView != null) {
                return new C2369rf(constraintLayout, constraintLayout, themeTextViewA, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2369rf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561010, viewGroup, false);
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
