package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ProfileFeedEmptyItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class De implements H5.a {
    public final ConstraintLayout a;
    public final ThemeImageButton b;
    public final ThemeTextView c;

    public De(ConstraintLayout constraintLayout, ThemeImageButton themeImageButton, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = themeImageButton;
        this.c = themeTextView;
    }

    public static De a(View view) {
        int i = 2131362467;
        ThemeImageButton themeImageButtonA = H5.b.a(view, 2131362467);
        if (themeImageButtonA != null) {
            i = 2131367364;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367364);
            if (themeTextViewA != null) {
                return new De((ConstraintLayout) view, themeImageButtonA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static De c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560868, viewGroup, false);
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
