package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: renamed from: es.qa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionServiceShortcutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2347qa implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final RecyclerView c;

    public C2347qa(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, RecyclerView recyclerView) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = recyclerView;
    }

    public static C2347qa a(View view) {
        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            return new C2347qa(themeConstraintLayout, themeConstraintLayout, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366152)));
    }

    public static C2347qa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560461, viewGroup, false);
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
