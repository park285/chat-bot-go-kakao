package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.bg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SuggestCardTextButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2084bg implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final ThemeImageButton c;
    public final ThemeImageButton d;
    public final ThemeImageView e;
    public final ThemeImageButton f;
    public final ThemeTextView g;

    public C2084bg(ConstraintLayout constraintLayout, FrameLayout frameLayout, ThemeImageButton themeImageButton, ThemeImageButton themeImageButton2, ThemeImageView themeImageView, ThemeImageButton themeImageButton3, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = themeImageButton;
        this.d = themeImageButton2;
        this.e = themeImageView;
        this.f = themeImageButton3;
        this.g = themeTextView;
    }

    public static C2084bg a(View view) {
        int i = 2131362956;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362956);
        if (frameLayout != null) {
            i = 2131363169;
            ThemeImageButton themeImageButtonA = H5.b.a(view, 2131363169);
            if (themeImageButtonA != null) {
                i = 2131363639;
                ThemeImageButton themeImageButtonA2 = H5.b.a(view, 2131363639);
                if (themeImageButtonA2 != null) {
                    i = 2131364141;
                    ThemeImageView themeImageViewA = H5.b.a(view, 2131364141);
                    if (themeImageViewA != null) {
                        i = 2131366518;
                        ThemeImageButton themeImageButtonA3 = H5.b.a(view, 2131366518);
                        if (themeImageButtonA3 != null) {
                            i = 2131366837;
                            ThemeTextView themeTextViewA = H5.b.a(view, 2131366837);
                            if (themeTextViewA != null) {
                                return new C2084bg((ConstraintLayout) view, frameLayout, themeImageButtonA, themeImageButtonA2, themeImageViewA, themeImageButtonA3, themeTextViewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2084bg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561569, viewGroup, false);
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
