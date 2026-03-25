package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: FragmentBottomSheetContentProfileReactionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X3 implements H5.a {
    public final ConstraintLayout a;
    public final RelativeLayout b;
    public final FrameLayout c;
    public final ViewPager2 d;
    public final RecyclerView e;
    public final TopShadow f;

    public X3(ConstraintLayout constraintLayout, RelativeLayout relativeLayout, FrameLayout frameLayout, ViewPager2 viewPager2, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = constraintLayout;
        this.b = relativeLayout;
        this.c = frameLayout;
        this.d = viewPager2;
        this.e = recyclerView;
        this.f = topShadow;
    }

    public static X3 a(View view) {
        int i = 2131362947;
        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131362947);
        if (relativeLayout != null) {
            i = 2131364122;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364122);
            if (frameLayout != null) {
                i = 2131365670;
                ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
                if (viewPager2A != null) {
                    i = 2131366119;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366119);
                    if (recyclerViewA != null) {
                        i = 2131367240;
                        TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                        if (topShadow != null) {
                            return new X3((ConstraintLayout) view, relativeLayout, frameLayout, viewPager2A, recyclerViewA, topShadow);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static X3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static X3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559460, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
