package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.plusfriend.cardsystem.recyclerview.indicator.TchCircleIndicator;

/* JADX INFO: renamed from: es.zg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchRecommendationNearbyPostsTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2514zg implements H5.a {
    public final ConstraintLayout a;
    public final TchCircleIndicator b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final RecyclerView e;
    public final TextView f;
    public final TextView g;
    public final ViewPager2 h;

    public C2514zg(ConstraintLayout constraintLayout, TchCircleIndicator tchCircleIndicator, ImageView imageView, ConstraintLayout constraintLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, ViewPager2 viewPager2) {
        this.a = constraintLayout;
        this.b = tchCircleIndicator;
        this.c = imageView;
        this.d = constraintLayout2;
        this.e = recyclerView;
        this.f = textView;
        this.g = textView2;
        this.h = viewPager2;
    }

    public static C2514zg a(View view) {
        int i = 2131364394;
        TchCircleIndicator tchCircleIndicatorA = H5.b.a(view, 2131364394);
        if (tchCircleIndicatorA != null) {
            i = 2131364542;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364542);
            if (imageView != null) {
                i = 2131364839;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364839);
                if (constraintLayoutA != null) {
                    i = 2131366289;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366289);
                    if (recyclerViewA != null) {
                        i = 2131367027;
                        TextView textView = (TextView) H5.b.a(view, 2131367027);
                        if (textView != null) {
                            i = 2131367077;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367077);
                            if (textView2 != null) {
                                i = 2131367773;
                                ViewPager2 viewPager2A = H5.b.a(view, 2131367773);
                                if (viewPager2A != null) {
                                    return new C2514zg((ConstraintLayout) view, tchCircleIndicatorA, imageView, constraintLayoutA, recyclerViewA, textView, textView2, viewPager2A);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2514zg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561599, viewGroup, false);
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
