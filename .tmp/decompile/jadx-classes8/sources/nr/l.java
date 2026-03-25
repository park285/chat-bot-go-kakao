package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: ItemBottomSheetViewpager2Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class l implements H5.a {
    public final FrameLayout a;
    public final ViewPager2 b;

    public l(FrameLayout frameLayout, ViewPager2 viewPager2) {
        this.a = frameLayout;
        this.b = viewPager2;
    }

    public static l a(View view) {
        int i = S2.m.p0;
        ViewPager2 viewPager2A = H5.b.a(view, i);
        if (viewPager2A != null) {
            return new l((FrameLayout) view, viewPager2A);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static l c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.n, viewGroup, false);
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
