package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventDecorationLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2357r3 implements H5.a {
    public final ThemeFrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ThemeTextView f;
    public final LinearLayout g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ThemeBGView j;
    public final ThemeTextView k;
    public final LinearLayout l;

    public C2357r3(ThemeFrameLayout themeFrameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ThemeTextView themeTextView, LinearLayout linearLayout, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeBGView themeBGView, ThemeTextView themeTextView4, LinearLayout linearLayout2) {
        this.a = themeFrameLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = imageView4;
        this.f = themeTextView;
        this.g = linearLayout;
        this.h = themeTextView2;
        this.i = themeTextView3;
        this.j = themeBGView;
        this.k = themeTextView4;
        this.l = linearLayout2;
    }

    public static C2357r3 a(View view) {
        int i = 2131362071;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362071);
        if (imageView != null) {
            i = 2131362100;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362100);
            if (imageView2 != null) {
                i = 2131362200;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131362200);
                if (imageView3 != null) {
                    i = 2131362852;
                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131362852);
                    if (imageView4 != null) {
                        i = 2131365277;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131365277);
                        if (themeTextViewA != null) {
                            i = 2131365281;
                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365281);
                            if (linearLayout != null) {
                                i = 2131365289;
                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365289);
                                if (themeTextViewA2 != null) {
                                    i = 2131365290;
                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131365290);
                                    if (themeTextViewA3 != null) {
                                        i = 2131366266;
                                        ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
                                        if (themeBGViewA != null) {
                                            i = 2131367154;
                                            ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367154);
                                            if (themeTextViewA4 != null) {
                                                i = 2131367861;
                                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131367861);
                                                if (linearLayout2 != null) {
                                                    return new C2357r3((ThemeFrameLayout) view, imageView, imageView2, imageView3, imageView4, themeTextViewA, linearLayout, themeTextViewA2, themeTextViewA3, themeBGViewA, themeTextViewA4, linearLayout2);
                                                }
                                            }
                                        }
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

    public static C2357r3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559401, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeFrameLayout getRoot() {
        return this.a;
    }
}
