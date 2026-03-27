package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.moretab.ui.MoreTabAdjustableThemeTextView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: MoreTabAllServiceHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z9 implements H5.a {
    public final ThemeConstraintLayout a;
    public final MoreTabAdjustableThemeTextView b;

    public Z9(ThemeConstraintLayout themeConstraintLayout, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView) {
        this.a = themeConstraintLayout;
        this.b = moreTabAdjustableThemeTextView;
    }

    public static Z9 a(View view) {
        MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA = H5.b.a(view, 2131367504);
        if (moreTabAdjustableThemeTextViewA != null) {
            return new Z9((ThemeConstraintLayout) view, moreTabAdjustableThemeTextViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367504)));
    }

    public static Z9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560444, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
