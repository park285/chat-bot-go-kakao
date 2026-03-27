package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: TdEmptyViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final ThemeImageButton c;
    public final TdSquareButton d;
    public final ImageView e;
    public final LinearLayout f;
    public final ThemeConstraintLayout g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ThemeTextView j;

    public C(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, ThemeImageButton themeImageButton, TdSquareButton tdSquareButton2, ImageView imageView, LinearLayout linearLayout, ThemeConstraintLayout themeConstraintLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = themeImageButton;
        this.d = tdSquareButton2;
        this.e = imageView;
        this.f = linearLayout;
        this.g = themeConstraintLayout;
        this.h = themeTextView;
        this.i = themeTextView2;
        this.j = themeTextView3;
    }

    public static C a(View view) {
        ThemeImageButton themeImageButtonA;
        ThemeConstraintLayout themeConstraintLayoutA;
        ThemeTextView themeTextViewA;
        ThemeTextView themeTextViewA2;
        ThemeTextView themeTextViewA3;
        int i = S2.m.n;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, i);
        if (tdSquareButton != null && (themeImageButtonA = H5.b.a(view, (i = S2.m.r))) != null) {
            i = S2.m.s;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, i);
            if (tdSquareButton2 != null) {
                i = S2.m.e0;
                ImageView imageView = (ImageView) H5.b.a(view, i);
                if (imageView != null) {
                    i = S2.m.g0;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
                    if (linearLayout != null && (themeConstraintLayoutA = H5.b.a(view, (i = S2.m.i0))) != null && (themeTextViewA = H5.b.a(view, (i = S2.m.r1))) != null && (themeTextViewA2 = H5.b.a(view, (i = S2.m.s1))) != null && (themeTextViewA3 = H5.b.a(view, (i = S2.m.u1))) != null) {
                        return new C((ConstraintLayout) view, tdSquareButton, themeImageButtonA, tdSquareButton2, imageView, linearLayout, themeConstraintLayoutA, themeTextViewA, themeTextViewA2, themeTextViewA3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.E, viewGroup, false);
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
