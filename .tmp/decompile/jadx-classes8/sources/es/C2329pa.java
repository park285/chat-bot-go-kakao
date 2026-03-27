package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.cardview.widget.CardView;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.widget.pager.AccessibilityViewPager2Indicator;

/* JADX INFO: renamed from: es.pa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionServiceGroupBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2329pa implements H5.a {
    public final ThemeLinearLayout a;
    public final ThemeLinearLayout b;
    public final AccessibilityViewPager2Indicator c;
    public final LinearLayout d;
    public final CardView e;
    public final Space f;
    public final ViewPager2 g;

    public C2329pa(ThemeLinearLayout themeLinearLayout, ThemeLinearLayout themeLinearLayout2, AccessibilityViewPager2Indicator accessibilityViewPager2Indicator, LinearLayout linearLayout, CardView cardView, Space space, ViewPager2 viewPager2) {
        this.a = themeLinearLayout;
        this.b = themeLinearLayout2;
        this.c = accessibilityViewPager2Indicator;
        this.d = linearLayout;
        this.e = cardView;
        this.f = space;
        this.g = viewPager2;
    }

    public static C2329pa a(View view) {
        ThemeLinearLayout themeLinearLayout = (ThemeLinearLayout) view;
        int i = 2131364394;
        AccessibilityViewPager2Indicator accessibilityViewPager2IndicatorA = H5.b.a(view, 2131364394);
        if (accessibilityViewPager2IndicatorA != null) {
            i = 2131365346;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365346);
            if (linearLayout != null) {
                i = 2131365347;
                CardView cardViewA = H5.b.a(view, 2131365347);
                if (cardViewA != null) {
                    i = 2131366817;
                    Space space = (Space) H5.b.a(view, 2131366817);
                    if (space != null) {
                        i = 2131367765;
                        ViewPager2 viewPager2A = H5.b.a(view, 2131367765);
                        if (viewPager2A != null) {
                            return new C2329pa(themeLinearLayout, themeLinearLayout, accessibilityViewPager2IndicatorA, linearLayout, cardViewA, space, viewPager2A);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2329pa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560460, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
