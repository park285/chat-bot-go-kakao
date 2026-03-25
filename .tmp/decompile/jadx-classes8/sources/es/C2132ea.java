package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: renamed from: es.ea, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabPagerTabItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2132ea implements H5.a {
    public final ThemeConstraintLayout a;
    public final TdChip b;

    public C2132ea(ThemeConstraintLayout themeConstraintLayout, TdChip tdChip) {
        this.a = themeConstraintLayout;
        this.b = tdChip;
    }

    public static C2132ea a(View view) {
        TdChip tdChip = (TdChip) H5.b.a(view, 2131366875);
        if (tdChip != null) {
            return new C2132ea((ThemeConstraintLayout) view, tdChip);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366875)));
    }

    public static C2132ea c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2132ea d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560449, viewGroup, false);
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
