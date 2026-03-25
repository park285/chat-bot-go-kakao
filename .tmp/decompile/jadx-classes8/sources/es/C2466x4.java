package es;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.tab.SlidingTabLayout;

/* JADX INFO: renamed from: es.x4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMainBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2466x4 implements H5.a {
    public final ThemeConstraintLayout a;
    public final FragmentContainerView b;
    public final ImageView c;
    public final ViewStub d;
    public final SlidingTabLayout e;
    public final ThemeBGView f;
    public final LinearLayout g;
    public final ThemeView h;
    public final ViewPager2 i;

    public C2466x4(ThemeConstraintLayout themeConstraintLayout, FragmentContainerView fragmentContainerView, ImageView imageView, ViewStub viewStub, SlidingTabLayout slidingTabLayout, ThemeBGView themeBGView, LinearLayout linearLayout, ThemeView themeView, ViewPager2 viewPager2) {
        this.a = themeConstraintLayout;
        this.b = fragmentContainerView;
        this.c = imageView;
        this.d = viewStub;
        this.e = slidingTabLayout;
        this.f = themeBGView;
        this.g = linearLayout;
        this.h = themeView;
        this.i = viewPager2;
    }

    public static C2466x4 a(View view) {
        int i = 2131361990;
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131361990);
        if (fragmentContainerViewA != null) {
            i = 2131363518;
            ImageView imageView = (ImageView) H5.b.a(view, 2131363518);
            if (imageView != null) {
                i = 2131363519;
                ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363519);
                if (viewStub != null) {
                    i = 2131366614;
                    SlidingTabLayout slidingTabLayoutA = H5.b.a(view, 2131366614);
                    if (slidingTabLayoutA != null) {
                        i = 2131366615;
                        ThemeBGView themeBGViewA = H5.b.a(view, 2131366615);
                        if (themeBGViewA != null) {
                            i = 2131366874;
                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366874);
                            if (linearLayout != null) {
                                i = 2131366885;
                                ThemeView themeViewA = H5.b.a(view, 2131366885);
                                if (themeViewA != null) {
                                    i = 2131367765;
                                    ViewPager2 viewPager2A = H5.b.a(view, 2131367765);
                                    if (viewPager2A != null) {
                                        return new C2466x4((ThemeConstraintLayout) view, fragmentContainerViewA, imageView, viewStub, slidingTabLayoutA, themeBGViewA, linearLayout, themeViewA, viewPager2A);
                                    }
                                }
                            }
                        }
                    }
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
