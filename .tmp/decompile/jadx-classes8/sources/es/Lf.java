package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: SettingsThemeSelectActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Lf implements H5.a {
    public final FrameLayout a;
    public final RecyclerView b;
    public final FrameLayout c;
    public final TopShadow d;

    public Lf(FrameLayout frameLayout, RecyclerView recyclerView, FrameLayout frameLayout2, TopShadow topShadow) {
        this.a = frameLayout;
        this.b = recyclerView;
        this.c = frameLayout2;
        this.d = topShadow;
    }

    public static Lf a(View view) {
        int i = 2131365077;
        RecyclerView recyclerViewA = H5.b.a(view, 2131365077);
        if (recyclerViewA != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
            if (topShadow != null) {
                return new Lf(frameLayout, recyclerViewA, frameLayout, topShadow);
            }
            i = 2131367240;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Lf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Lf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561528, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
