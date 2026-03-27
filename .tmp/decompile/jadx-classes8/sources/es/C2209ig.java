package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: renamed from: es.ig, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchChipTabItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2209ig implements H5.a {
    public final ThemeConstraintLayout a;
    public final TdChip b;

    public C2209ig(ThemeConstraintLayout themeConstraintLayout, TdChip tdChip) {
        this.a = themeConstraintLayout;
        this.b = tdChip;
    }

    public static C2209ig a(View view) {
        TdChip tdChip = (TdChip) H5.b.a(view, 2131366875);
        if (tdChip != null) {
            return new C2209ig((ThemeConstraintLayout) view, tdChip);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366875)));
    }

    public static C2209ig c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2209ig d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561579, viewGroup, false);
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
