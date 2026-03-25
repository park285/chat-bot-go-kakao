package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.widget.pager.AccessibilityViewPager2Indicator;

/* JADX INFO: compiled from: ItemSettingPagerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R7 implements H5.a {
    public final ConstraintLayout a;
    public final AccessibilityViewPager2Indicator b;
    public final ViewPager2 c;

    public R7(ConstraintLayout constraintLayout, AccessibilityViewPager2Indicator accessibilityViewPager2Indicator, ViewPager2 viewPager2) {
        this.a = constraintLayout;
        this.b = accessibilityViewPager2Indicator;
        this.c = viewPager2;
    }

    public static R7 a(View view) {
        int i = 2131364394;
        AccessibilityViewPager2Indicator accessibilityViewPager2IndicatorA = H5.b.a(view, 2131364394);
        if (accessibilityViewPager2IndicatorA != null) {
            i = 2131365670;
            ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
            if (viewPager2A != null) {
                return new R7((ConstraintLayout) view, accessibilityViewPager2IndicatorA, viewPager2A);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static R7 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static R7 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560058, viewGroup, false);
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
