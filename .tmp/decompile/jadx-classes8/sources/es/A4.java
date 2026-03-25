package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: compiled from: FragmentMoreTabBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A4 implements H5.a {
    public final ThemeFrameLayout a;
    public final RecyclerView b;

    public A4(ThemeFrameLayout themeFrameLayout, RecyclerView recyclerView) {
        this.a = themeFrameLayout;
        this.b = recyclerView;
    }

    public static A4 a(View view) {
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            return new A4((ThemeFrameLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366152)));
    }

    public static A4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559493, viewGroup, false);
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
