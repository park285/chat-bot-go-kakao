package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeView;

/* JADX INFO: renamed from: es.o6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsListSectionHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2307o6 implements H5.a {
    public final ThemeRelativeLayout a;
    public final ThemeImageView b;
    public final ThemeImageView c;
    public final ThemeTextView d;
    public final ThemeView e;
    public final FrameLayout f;
    public final ThemeTextView g;
    public final ImageView h;
    public final ThemeTextView i;

    public C2307o6(ThemeRelativeLayout themeRelativeLayout, ThemeImageView themeImageView, ThemeImageView themeImageView2, ThemeTextView themeTextView, ThemeView themeView, FrameLayout frameLayout, ThemeTextView themeTextView2, ImageView imageView, ThemeTextView themeTextView3) {
        this.a = themeRelativeLayout;
        this.b = themeImageView;
        this.c = themeImageView2;
        this.d = themeTextView;
        this.e = themeView;
        this.f = frameLayout;
        this.g = themeTextView2;
        this.h = imageView;
        this.i = themeTextView3;
    }

    public static C2307o6 a(View view) {
        int i = 2131362198;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362198);
        if (themeImageViewA != null) {
            i = 2131362873;
            ThemeImageView themeImageViewA2 = H5.b.a(view, 2131362873);
            if (themeImageViewA2 != null) {
                i = 2131363024;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131363024);
                if (themeTextViewA != null) {
                    i = 2131363264;
                    ThemeView themeViewA = H5.b.a(view, 2131363264);
                    if (themeViewA != null) {
                        i = 2131364950;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364950);
                        if (frameLayout != null) {
                            i = 2131365338;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365338);
                            if (themeTextViewA2 != null) {
                                i = 2131365449;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131365449);
                                if (imageView != null) {
                                    i = 2131367154;
                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367154);
                                    if (themeTextViewA3 != null) {
                                        return new C2307o6((ThemeRelativeLayout) view, themeImageViewA, themeImageViewA2, themeTextViewA, themeViewA, frameLayout, themeTextViewA2, imageView, themeTextViewA3);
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

    public static C2307o6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559604, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
