package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.theme.widget.ThemeButton;

/* JADX INFO: compiled from: FragmentBookmarkBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W3 implements H5.a {
    public final CoordinatorLayout a;
    public final FrameLayout b;
    public final RecyclerView c;
    public final RelativeLayout d;
    public final ThemeButton e;
    public final FrameLayout f;

    public W3(CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, RecyclerView recyclerView, RelativeLayout relativeLayout, ThemeButton themeButton, FrameLayout frameLayout2) {
        this.a = coordinatorLayout;
        this.b = frameLayout;
        this.c = recyclerView;
        this.d = relativeLayout;
        this.e = themeButton;
        this.f = frameLayout2;
    }

    public static W3 a(View view) {
        int i = 2131362269;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362269);
        if (frameLayout != null) {
            i = 2131362271;
            RecyclerView recyclerViewA = H5.b.a(view, 2131362271);
            if (recyclerViewA != null) {
                i = 2131362325;
                RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131362325);
                if (relativeLayout != null) {
                    i = 2131366179;
                    ThemeButton themeButtonA = H5.b.a(view, 2131366179);
                    if (themeButtonA != null) {
                        i = 2131366180;
                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366180);
                        if (frameLayout2 != null) {
                            return new W3((CoordinatorLayout) view, frameLayout, recyclerViewA, relativeLayout, themeButtonA, frameLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static W3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static W3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559458, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.a;
    }
}
