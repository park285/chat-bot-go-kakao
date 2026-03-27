package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.nex3z.flowlayout.FlowLayout;

/* JADX INFO: compiled from: SearchKeywordLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Af implements H5.a {
    public final ThemeConstraintLayout a;
    public final FrameLayout b;
    public final ThemeConstraintLayout c;
    public final FlowLayout d;
    public final ScrollView e;

    public Af(ThemeConstraintLayout themeConstraintLayout, FrameLayout frameLayout, ThemeConstraintLayout themeConstraintLayout2, FlowLayout flowLayout, ScrollView scrollView) {
        this.a = themeConstraintLayout;
        this.b = frameLayout;
        this.c = themeConstraintLayout2;
        this.d = flowLayout;
        this.e = scrollView;
    }

    public static Af a(View view) {
        int i = 2131362995;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362995);
        if (frameLayout != null) {
            ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
            i = 2131364669;
            FlowLayout flowLayoutA = H5.b.a(view, 2131364669);
            if (flowLayoutA != null) {
                i = 2131364673;
                ScrollView scrollView = (ScrollView) H5.b.a(view, 2131364673);
                if (scrollView != null) {
                    return new Af(themeConstraintLayout, frameLayout, themeConstraintLayout, flowLayoutA, scrollView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
