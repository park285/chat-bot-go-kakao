package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.kakao.talk.widget.RoundedFrameLayout;
import com.kakao.talk.widget.pager.WrapContentHeightViewPager;
import com.viewpagerindicator.CirclePageIndicator;

/* JADX INFO: renamed from: es.rc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFragmentWalkThroughGuideBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2366rc implements H5.a {
    public final RoundedFrameLayout a;
    public final RoundedFrameLayout b;
    public final Group c;
    public final CirclePageIndicator d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final WrapContentHeightViewPager h;

    public C2366rc(RoundedFrameLayout roundedFrameLayout, RoundedFrameLayout roundedFrameLayout2, Group group, CirclePageIndicator circlePageIndicator, TextView textView, TextView textView2, TextView textView3, WrapContentHeightViewPager wrapContentHeightViewPager) {
        this.a = roundedFrameLayout;
        this.b = roundedFrameLayout2;
        this.c = group;
        this.d = circlePageIndicator;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = wrapContentHeightViewPager;
    }

    public static C2366rc a(View view) {
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) view;
        int i = 2131364062;
        Group groupA = H5.b.a(view, 2131364062);
        if (groupA != null) {
            i = 2131365666;
            CirclePageIndicator circlePageIndicatorA = H5.b.a(view, 2131365666);
            if (circlePageIndicatorA != null) {
                i = 2131367337;
                TextView textView = (TextView) H5.b.a(view, 2131367337);
                if (textView != null) {
                    i = 2131367416;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367416);
                    if (textView2 != null) {
                        i = 2131367468;
                        TextView textView3 = (TextView) H5.b.a(view, 2131367468);
                        if (textView3 != null) {
                            i = 2131367774;
                            WrapContentHeightViewPager wrapContentHeightViewPagerA = H5.b.a(view, 2131367774);
                            if (wrapContentHeightViewPagerA != null) {
                                return new C2366rc(roundedFrameLayout, roundedFrameLayout, groupA, circlePageIndicatorA, textView, textView2, textView3, wrapContentHeightViewPagerA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2366rc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2366rc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560702, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedFrameLayout getRoot() {
        return this.a;
    }
}
