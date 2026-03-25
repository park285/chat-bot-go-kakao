package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: ItemSettingDdayCategoryChipBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J7 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final TdChip c;

    public J7(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, TdChip tdChip) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = tdChip;
    }

    public static J7 a(View view) {
        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
        TdChip tdChip = (TdChip) H5.b.a(view, 2131362797);
        if (tdChip != null) {
            return new J7(themeConstraintLayout, themeConstraintLayout, tdChip);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362797)));
    }

    public static J7 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static J7 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560042, viewGroup, false);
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
