package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: FolderChatTabItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K3 implements H5.a {
    public final ThemeConstraintLayout a;
    public final TdChip b;
    public final ThemeConstraintLayout c;

    public K3(ThemeConstraintLayout themeConstraintLayout, TdChip tdChip, ThemeConstraintLayout themeConstraintLayout2) {
        this.a = themeConstraintLayout;
        this.b = tdChip;
        this.c = themeConstraintLayout2;
    }

    public static K3 a(View view) {
        TdChip tdChip = (TdChip) H5.b.a(view, 2131366875);
        if (tdChip == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366875)));
        }
        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
        return new K3(themeConstraintLayout, tdChip, themeConstraintLayout);
    }

    public static K3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static K3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559441, viewGroup, false);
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
