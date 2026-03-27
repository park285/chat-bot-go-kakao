package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.yg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchRecommendationNearbyPostsPageItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2496yg implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;

    public C2496yg(ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = frameLayout4;
    }

    public static C2496yg a(View view) {
        int i = 2131362969;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362969);
        if (frameLayout != null) {
            i = 2131362970;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131362970);
            if (frameLayout2 != null) {
                i = 2131362971;
                FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131362971);
                if (frameLayout3 != null) {
                    i = 2131362972;
                    FrameLayout frameLayout4 = (FrameLayout) H5.b.a(view, 2131362972);
                    if (frameLayout4 != null) {
                        return new C2496yg((ConstraintLayout) view, frameLayout, frameLayout2, frameLayout3, frameLayout4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2496yg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561598, viewGroup, false);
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
