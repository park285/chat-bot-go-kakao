package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kakao.talk.moretab.ui.MoreTabAdjustableThemeTextView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: renamed from: es.aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabAllServiceItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2059aa implements H5.a {
    public final ThemeConstraintLayout a;
    public final ImageView b;
    public final MoreTabAdjustableThemeTextView c;

    public C2059aa(ThemeConstraintLayout themeConstraintLayout, ImageView imageView, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView) {
        this.a = themeConstraintLayout;
        this.b = imageView;
        this.c = moreTabAdjustableThemeTextView;
    }

    public static C2059aa a(View view) {
        int i = 2131364539;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364539);
        if (imageView != null) {
            i = 2131367415;
            MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA = H5.b.a(view, 2131367415);
            if (moreTabAdjustableThemeTextViewA != null) {
                return new C2059aa((ThemeConstraintLayout) view, imageView, moreTabAdjustableThemeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2059aa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560445, viewGroup, false);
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
