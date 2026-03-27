package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: FolderChatRoomListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H3 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final RecyclerView c;
    public final TopShadow d;

    public H3(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = recyclerView;
        this.d = topShadow;
    }

    public static H3 a(View view) {
        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131367240;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
            if (topShadow != null) {
                return new H3(themeConstraintLayout, themeConstraintLayout, recyclerViewA, topShadow);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static H3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559438, viewGroup, false);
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
