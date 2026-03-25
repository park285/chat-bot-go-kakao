package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: compiled from: MoreTabAllServiceActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y9 implements H5.a {
    public final ThemeFrameLayout a;
    public final RecyclerView b;
    public final TopShadow c;

    public Y9(ThemeFrameLayout themeFrameLayout, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = themeFrameLayout;
        this.b = recyclerView;
        this.c = topShadow;
    }

    public static Y9 a(View view) {
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131367240;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
            if (topShadow != null) {
                return new Y9((ThemeFrameLayout) view, recyclerViewA, topShadow);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Y9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Y9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560443, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeFrameLayout getRoot() {
        return this.a;
    }
}
