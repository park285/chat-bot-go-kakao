package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: es.ab, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OlkProfileViewPagerFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2060ab implements H5.a {
    public final ConstraintLayout a;
    public final ViewPager2 b;

    public C2060ab(ConstraintLayout constraintLayout, ViewPager2 viewPager2) {
        this.a = constraintLayout;
        this.b = viewPager2;
    }

    public static C2060ab a(View view) {
        ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
        if (viewPager2A != null) {
            return new C2060ab((ConstraintLayout) view, viewPager2A);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365670)));
    }

    public static C2060ab c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560561, viewGroup, false);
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
