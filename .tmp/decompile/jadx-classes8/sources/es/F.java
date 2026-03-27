package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeToolBar;
import com.kakao.talk.widget.ImageGalleryViewPager;

/* JADX INFO: compiled from: ActivityPostPhotoViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final FrameLayout c;
    public final ThemeTextView d;
    public final FrameLayout e;
    public final ImageGalleryViewPager f;
    public final ImageView g;
    public final ImageView h;
    public final ThemeToolBar i;

    public F(ConstraintLayout constraintLayout, LinearLayout linearLayout, FrameLayout frameLayout, ThemeTextView themeTextView, FrameLayout frameLayout2, ImageGalleryViewPager imageGalleryViewPager, ImageView imageView, ImageView imageView2, ThemeToolBar themeToolBar) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = frameLayout;
        this.d = themeTextView;
        this.e = frameLayout2;
        this.f = imageGalleryViewPager;
        this.g = imageView;
        this.h = imageView2;
        this.i = themeToolBar;
    }

    public static F a(View view) {
        int i = 2131362329;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362329);
        if (linearLayout != null) {
            i = 2131362330;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362330);
            if (frameLayout != null) {
                i = 2131363590;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131363590);
                if (themeTextViewA != null) {
                    i = 2131363591;
                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131363591);
                    if (frameLayout2 != null) {
                        i = 2131365670;
                        ImageGalleryViewPager imageGalleryViewPagerA = H5.b.a(view, 2131365670);
                        if (imageGalleryViewPagerA != null) {
                            i = 2131366310;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131366310);
                            if (imageView != null) {
                                i = 2131366518;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131366518);
                                if (imageView2 != null) {
                                    i = 2131367184;
                                    ThemeToolBar themeToolBarA = H5.b.a(view, 2131367184);
                                    if (themeToolBarA != null) {
                                        return new F((ConstraintLayout) view, linearLayout, frameLayout, themeTextViewA, frameLayout2, imageGalleryViewPagerA, imageView, imageView2, themeToolBarA);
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

    public static F c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static F d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558483, viewGroup, false);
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
