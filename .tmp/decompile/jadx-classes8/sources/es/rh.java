package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: VoxPreviewCountItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class rh implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;

    public rh(ConstraintLayout constraintLayout, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = themeTextView;
    }

    public static rh a(View view) {
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363024);
        if (themeTextViewA != null) {
            return new rh((ConstraintLayout) view, themeTextViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363024)));
    }

    public static rh c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561680, viewGroup, false);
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
