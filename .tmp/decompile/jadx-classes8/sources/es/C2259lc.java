package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeEditText;
import com.kakao.talk.theme.widget.ThemeFrameLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.lc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFragmentDialogCaptionInputBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2259lc implements H5.a {
    public final ConstraintLayout a;
    public final ThemeEditText b;
    public final ThemeImageView c;
    public final ThemeFrameLayout d;
    public final ThemeTextView e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final ThemeTextView h;

    public C2259lc(ConstraintLayout constraintLayout, ThemeEditText themeEditText, ThemeImageView themeImageView, ThemeFrameLayout themeFrameLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4) {
        this.a = constraintLayout;
        this.b = themeEditText;
        this.c = themeImageView;
        this.d = themeFrameLayout;
        this.e = themeTextView;
        this.f = themeTextView2;
        this.g = themeTextView3;
        this.h = themeTextView4;
    }

    public static C2259lc a(View view) {
        int i = 2131363367;
        ThemeEditText themeEditTextA = H5.b.a(view, 2131363367);
        if (themeEditTextA != null) {
            i = 2131364293;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364293);
            if (themeImageViewA != null) {
                i = 2131364294;
                ThemeFrameLayout themeFrameLayoutA = H5.b.a(view, 2131364294);
                if (themeFrameLayoutA != null) {
                    i = 2131367011;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367011);
                    if (themeTextViewA != null) {
                        i = 2131367012;
                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367012);
                        if (themeTextViewA2 != null) {
                            i = 2131367015;
                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367015);
                            if (themeTextViewA3 != null) {
                                i = 2131367088;
                                ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367088);
                                if (themeTextViewA4 != null) {
                                    return new C2259lc((ConstraintLayout) view, themeEditTextA, themeImageViewA, themeFrameLayoutA, themeTextViewA, themeTextViewA2, themeTextViewA3, themeTextViewA4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2259lc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2259lc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560694, viewGroup, false);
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
