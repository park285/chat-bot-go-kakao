package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: FolderChatTabSettingChipBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L3 implements H5.a {
    public final ThemeConstraintLayout a;
    public final View b;
    public final TdChip c;

    public L3(ThemeConstraintLayout themeConstraintLayout, View view, TdChip tdChip) {
        this.a = themeConstraintLayout;
        this.b = view;
        this.c = tdChip;
    }

    public static L3 a(View view) {
        int i = 2131365449;
        View viewA = H5.b.a(view, 2131365449);
        if (viewA != null) {
            i = 2131366875;
            TdChip tdChip = (TdChip) H5.b.a(view, 2131366875);
            if (tdChip != null) {
                return new L3((ThemeConstraintLayout) view, viewA, tdChip);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static L3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static L3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559442, viewGroup, false);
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
